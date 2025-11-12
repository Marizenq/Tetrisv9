package tetris.persistence;

import tetris.domain.Jogador;
import tetris.domain.Partida;

import java.io.*;
import java.sql.*;

public class PartidaDAO {

    // Criação da tabela Partida, se não existir
    public void criarTabelaSeNaoExistir() {
        String sql = """
            CREATE TABLE IF NOT EXISTS Partida (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                jogador_id INTEGER NOT NULL,
                dados BLOB NOT NULL,
                data_criacao DATETIME DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (jogador_id) REFERENCES Jogador(id)
            );
        """;

        try (Connection conn = ConexaoSQLite.getConexao();
             Statement st = conn.createStatement()) {
            st.execute(sql);
            System.out.println("Tabela Partida verificada/criada com sucesso.");
        } catch (SQLException e) {
            System.err.println("Erro ao criar tabela: " + e.getMessage());
        }
    }

    // Salvar uma partida
    public void salvar(Partida partida) {
        String sql = "INSERT INTO Partida (jogador_id, dados) VALUES (?, ?)";

        try (Connection conn = ConexaoSQLite.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Serializa o objeto Partida em bytes
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            try (ObjectOutputStream oos = new ObjectOutputStream(baos)) {
                oos.writeObject(partida);
            }

            ps.setInt(1, partida.getJogador().getId());
            ps.setBytes(2, baos.toByteArray());

            ps.executeUpdate();
            System.out.println("Partida salva com sucesso.");

        } catch (SQLException | IOException e) {
            System.err.println("Erro ao salvar partida: " + e.getMessage());
        }
    }

    // Carregar a última partida de um jogador
    public Partida carregarUltima(Jogador jogador) {
        String sql = """
            SELECT dados
            FROM Partida
            WHERE jogador_id = ?
            ORDER BY data_criacao DESC
            LIMIT 1
        """;

        try (Connection conn = ConexaoSQLite.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, jogador.getId());
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                byte[] blob = rs.getBytes("dados");

                try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(blob))) {
                    System.out.println("Partida carregada com sucesso para o jogador: " + jogador.getNome());
                    return (Partida) ois.readObject();
                }
            } else {
                System.out.println("Nenhuma partida encontrada para o jogador: " + jogador.getNome());
            }

        } catch (SQLException | IOException | ClassNotFoundException e) {
            System.err.println("Erro ao carregar partida: " + e.getMessage());
        }

        return null;
    }
}

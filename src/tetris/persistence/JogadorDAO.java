package tetris.persistence;

import java.sql.*;
import java.util.*;
import tetris.domain.Jogador;

public class JogadorDAO {

    // Cria a tabela se não existir
    public void criarTabelaSeNaoExistir() {
        String sql = """
            IF NOT EXISTS (
                SELECT * FROM sysobjects
                WHERE name='Jogador' and xtype='U'
            )
            CREATE TABLE Jogador (
                id UNIQUEIDENTIFIER PRIMARY KEY,
                nome NVARCHAR(100) NOT NULL
            );
            """;
        try (Connection conn = ConexaoSQL.getConexao();
             Statement st = conn.createStatement()) {
            st.execute(sql);
        } catch (SQLException e) {
            System.err.println("Erro ao criar tabela: " + e.getMessage());
        }
    }

    // Inserir jogador
    public void inserir(Jogador jogador) {
        String sql = "INSERT INTO Jogador (id, nome) VALUES (?, ?)";
        try (Connection conn = ConexaoSQL.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, jogador.getId()); // UUID
            ps.setString(2, jogador.getNome());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erro ao inserir: " + e.getMessage());
        }
    }

    // Listar todos os jogadores
    public List<Jogador> listarTodos() {
        List<Jogador> jogadores = new ArrayList<>();
        String sql = "SELECT id, nome FROM Jogador";
        try (Connection conn = ConexaoSQL.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                UUID id = (UUID) rs.getObject("id");
                String nome = rs.getString("nome");
                jogadores.add(new Jogador(nome, id));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar: " + e.getMessage());
        }
        return jogadores;
    }

    // Buscar jogador por ID
    public Jogador buscarPorId(UUID id) {
        String sql = "SELECT id, nome FROM Jogador WHERE id = ?";
        try (Connection conn = ConexaoSQL.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String nome = rs.getString("nome");
                    return new Jogador(nome, id);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar por ID: " + e.getMessage());
        }
        return null;
    }

    // Atualizar jogador
    public void atualizar(Jogador jogador) {
        String sql = "UPDATE Jogador SET nome = ? WHERE id = ?";
        try (Connection conn = ConexaoSQL.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, jogador.getNome());
            ps.setObject(2, jogador.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar: " + e.getMessage());
        }
    }
}

package tetris;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CriarTabelaPartida {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:meubanco.db";

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {

            String sql = """
                CREATE TABLE IF NOT EXISTS partida (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    jogador_id TEXT NOT NULL,
                    dados BLOB NOT NULL,
                    pontos INTEGER DEFAULT 0,
                    data_criacao DATETIME DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY (jogador_id) REFERENCES jogador(id)
                );
            """;

            stmt.execute(sql);
            System.out.println("Tabela 'partida' criada (ou já existia).");

        } catch (Exception e) {
            System.out.println("Erro ao criar tabela partida: " + e.getMessage());
        }
    }
}

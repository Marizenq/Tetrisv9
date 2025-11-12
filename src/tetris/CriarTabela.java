package tetris;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CriarTabela {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:meubanco.db";

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {

            String sql = """
                CREATE TABLE IF NOT EXISTS jogador (
                    id TEXT PRIMARY KEY,
                    nome TEXT NOT NULL
                );
            """;

            stmt.execute(sql);
            System.out.println("Tabela 'jogador' criada (ou já existia).");

        } catch (Exception e) {
            System.out.println("Erro ao criar tabela: " + e.getMessage());
        }
    }
}

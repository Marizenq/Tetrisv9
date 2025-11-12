package tetris;

import java.sql.Connection;
import java.sql.DriverManager;

public class TesteConexao {
    public static void main(String[] args) {
        Connection conn = null;
        try {
            // Força o carregamento da classe do driver SQLite
            Class.forName("org.sqlite.JDBC");

            String url = "jdbc:sqlite:meubanco.db";
            conn = DriverManager.getConnection(url);
            System.out.println("Conexão com SQLite estabelecida com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
        } finally {
            try {
                if (conn != null)
                    conn.close();
            } catch (Exception e) {
                System.out.println("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }
}

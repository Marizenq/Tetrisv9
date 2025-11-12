package tetris;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.Statement;
import org.sqlite.SQLiteDataSource;

public class ListarTabelas {
    public static void main(String[] args) {
        try {
            SQLiteDataSource ds = new SQLiteDataSource();
            ds.setUrl("jdbc:sqlite:meubanco.db");

            try (Connection conn = ds.getConnection()) {
                System.out.println("Conexão estabelecida. Tabelas existentes:");

                DatabaseMetaData meta = conn.getMetaData();
                ResultSet rs = meta.getTables(null, null, "%", new String[]{"TABLE"});
                while (rs.next()) {
                    System.out.println("- " + rs.getString("TABLE_NAME"));
                }

                rs.close();
            }

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}

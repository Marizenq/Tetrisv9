package tetris.persistence;

public class PersistenceProvider {
    private static Persistence instance;

    public static synchronized Persistence get() {
        if (instance == null) {
            // Tenta usar SQLite se o driver estiver presente
            try {
                Class.forName("org.sqlite.JDBC");
                instance = new SQLitePersistence("jdbc:sqlite:tetris.db");
            } catch (Throwable ignore) {
                // Fallback para arquivos texto
                instance = new FilePersistence();
            }
        }
        return instance;
    }
}


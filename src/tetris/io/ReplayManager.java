package tetris.io;
import java.io.*;
import java.util.*;
public class ReplayManager {
    private static final String REPLAY_FILE = "replay_tetris.dat";
    public static void salvarReplay(List historico) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(REPLAY_FILE))) {
            oos.writeObject(historico);
            System.out.println("[REPLAY] Salvo: " + historico.size() + " frames");
        } catch (IOException e) { System.err.println("[REPLAY] Erro ao salvar: " + e.getMessage()); }
    }
    @SuppressWarnings("unchecked")
    public static List carregarReplay() {
        File file = new File(REPLAY_FILE);
        if (!file.exists()) { System.out.println("[REPLAY] Nenhum replay encontrado"); return new ArrayList<>(); }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List) ois.readObject();
        } catch (Exception e) { System.err.println("Erro: " + e.getMessage()); return new ArrayList<>(); }
    }
}

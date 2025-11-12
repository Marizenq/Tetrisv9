package tetris.persistence;

import tetris.domain.Jogador;
import tetris.domain.Partida;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SQLitePersistence implements Persistence {
    private final String url;

    public SQLitePersistence(String url) {
        this.url = url;
        init();
    }

    private void init() {
        try (Connection c = DriverManager.getConnection(url)) {
            try (Statement st = c.createStatement()) {
                st.executeUpdate("CREATE TABLE IF NOT EXISTS jogadores (id TEXT PRIMARY KEY, nome TEXT UNIQUE NOT NULL)");
                st.executeUpdate("CREATE TABLE IF NOT EXISTS partidas (id INTEGER PRIMARY KEY AUTOINCREMENT, jogador_id TEXT NOT NULL, pontos INTEGER NOT NULL, nivel INTEGER NOT NULL, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, FOREIGN KEY(jogador_id) REFERENCES jogadores(id))");
            }
        } catch (SQLException ignored) { }
    }

    @Override
    public void salvarJogador(Jogador jogador) {
        String upsert = "INSERT OR IGNORE INTO jogadores (id, nome) VALUES (?, ?)";
        try (Connection c = DriverManager.getConnection(url); PreparedStatement ps = c.prepareStatement(upsert)) {
            ps.setString(1, jogador.getId().toString());
            ps.setString(2, jogador.getNome());
            ps.executeUpdate();
        } catch (SQLException ignored) { }
    }

    @Override
    public List<Jogador> listarJogadores() {
        List<Jogador> out = new ArrayList<>();
        String sql = "SELECT id, nome FROM jogadores ORDER BY nome";
        try (Connection c = DriverManager.getConnection(url); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String id = rs.getString("id");
                String nome = rs.getString("nome");
                out.add(new Jogador(nome)); // mantém simples; ID não é usado fora da persistência
            }
        } catch (SQLException ignored) { }
        return out;
    }

    @Override
    public void salvarPartida(Partida partida) {
        String ensureJog = "INSERT OR IGNORE INTO jogadores (id, nome) VALUES (?, ?)";
        String insert = "INSERT INTO partidas (jogador_id, pontos, nivel) VALUES (?, ?, ?)";
        try (Connection c = DriverManager.getConnection(url)) {
            try (PreparedStatement ps = c.prepareStatement(ensureJog)) {
                ps.setString(1, partida.getJogador().getId().toString());
                ps.setString(2, partida.getJogador().getNome());
                ps.executeUpdate();
            }
            try (PreparedStatement ps = c.prepareStatement(insert)) {
                ps.setString(1, partida.getJogador().getId().toString());
                ps.setInt(2, partida.getSistemaPontuacao().getPontos());
                ps.setInt(3, partida.getSistemaPontuacao().getNivel());
                ps.executeUpdate();
            }
        } catch (SQLException ignored) { }
    }

    @Override
    public List<ScoreEntry> rankingPorPontos(int limite) {
        List<ScoreEntry> out = new ArrayList<>();
        String sql = "SELECT j.nome, MAX(p.pontos) AS pontos FROM partidas p JOIN jogadores j ON j.id = p.jogador_id GROUP BY j.nome ORDER BY pontos DESC LIMIT ?";
        try (Connection c = DriverManager.getConnection(url); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, Math.max(1, limite));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    out.add(new ScoreEntry(rs.getString(1), rs.getInt(2)));
                }
            }
        } catch (SQLException ignored) { }
        return out;
    }
}


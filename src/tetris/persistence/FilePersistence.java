package tetris.persistence;

import tetris.domain.Jogador;
import tetris.domain.Partida;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

public class FilePersistence implements Persistence {
    private static final Path JOGADORES = Paths.get("src/tetris/data/jogadores.txt");
    private static final Path PARTIDAS = Paths.get("src/tetris/data/partidas.csv");

    public FilePersistence() {
        try {
            Files.createDirectories(JOGADORES.getParent());
            if (!Files.exists(JOGADORES)) Files.createFile(JOGADORES);
            if (!Files.exists(PARTIDAS)) Files.createFile(PARTIDAS);
        } catch (IOException ignored) {}
    }

    @Override
    public void salvarJogador(Jogador jogador) {
        // Garante que não vamos duplicar linhas iguais de nome
        try {
            List<String> nomes = listarJogadores().stream().map(Jogador::getNome).collect(Collectors.toList());
            if (!nomes.contains(jogador.getNome())) {
                Files.writeString(JOGADORES, jogador.getNome() + System.lineSeparator(), StandardCharsets.UTF_8, StandardOpenOption.APPEND);
            }
        } catch (IOException ignored) {}
    }

    @Override
    public List<Jogador> listarJogadores() {
        List<Jogador> out = new ArrayList<>();
        if (!Files.exists(JOGADORES)) return out;
        try (BufferedReader br = Files.newBufferedReader(JOGADORES, StandardCharsets.UTF_8)) {
            String line;
            while ((line = br.readLine()) != null) {
                String nome = line.trim();
                if (!nome.isEmpty()) out.add(new Jogador(nome));
            }
        } catch (IOException ignored) {}
        return out;
    }

    @Override
    public void salvarPartida(Partida partida) {
        String nome = partida.getJogador().getNome();
        int pontos = partida.getSistemaPontuacao().getPontos();
        int nivel = partida.getSistemaPontuacao().getNivel();
        String row = String.format(Locale.ROOT, "%s;%d;%d;%d%s", nome, pontos, nivel, System.currentTimeMillis(), System.lineSeparator());
        try {
            Files.writeString(PARTIDAS, row, StandardCharsets.UTF_8, StandardOpenOption.APPEND);
        } catch (IOException ignored) {}
    }

    @Override
    public List<ScoreEntry> rankingPorPontos(int limite) {
        Map<String, Integer> best = new HashMap<>();
        if (!Files.exists(PARTIDAS)) return new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(PARTIDAS, StandardCharsets.UTF_8)) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(";");
                if (p.length >= 3) {
                    String nome = p[0];
                    int pontos;
                    try { pontos = Integer.parseInt(p[1]); } catch (Exception e) { continue; }
                    best.merge(nome, pontos, Math::max);
                }
            }
        } catch (IOException ignored) {}
        return best.entrySet().stream()
                .sorted((a,b) -> Integer.compare(b.getValue(), a.getValue()))
                .limit(limite)
                .map(e -> new ScoreEntry(e.getKey(), e.getValue()))
                .collect(Collectors.toList());
    }
}


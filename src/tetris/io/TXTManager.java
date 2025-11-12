package tetris.io;

import tetris.domain.Jogador;
import tetris.domain.Partida;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TXTManager {

    private static final String CAMINHO_JOGADORES = "src/tetris/data/jogadores.txt";
    private static final String CAMINHO_PARTIDAS = "src/tetris/data/partidas.txt";

    // 🔹 Garantir que os arquivos existam
    static {
        try {
            File arquivoJogadores = new File(CAMINHO_JOGADORES);
            if (!arquivoJogadores.exists()) arquivoJogadores.createNewFile();

            File arquivoPartidas = new File(CAMINHO_PARTIDAS);
            if (!arquivoPartidas.exists()) arquivoPartidas.createNewFile();
        } catch (IOException e) {
            System.err.println("Erro ao criar arquivos de dados: " + e.getMessage());
        }
    }

    // 🔹 Jogadores
    public static void salvarJogador(Jogador jogador) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CAMINHO_JOGADORES, true))) {
            bw.write(jogador.getId() + ";" + jogador.getNome());
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Erro ao salvar jogador: " + e.getMessage());
        }
    }

    public static List<Jogador> carregarJogadores() {
        List<Jogador> jogadores = new ArrayList<>();
        File arquivo = new File(CAMINHO_JOGADORES);
        if (!arquivo.exists()) return jogadores;

        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] partes = linha.split(";");
                if (partes.length == 2) {
                    int id = Integer.parseInt(partes[0]);
                    String nome = partes[1];
                    jogadores.add(new Jogador(id, nome));
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao carregar jogadores: " + e.getMessage());
        }
        return jogadores;
    }

    // 🔹 Partidas
    public static void salvarPartida(Partida partida) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CAMINHO_PARTIDAS, true))) {
            bw.write(partida.getJogador().getId() + ";" +
                     partida.getSistemaPontuacao().getPontos() + ";" +
                     partida.getSistemaPontuacao().getNivel());
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Erro ao salvar partida: " + e.getMessage());
        }
    }

    public static List<Partida> carregarPartidas(List<Jogador> jogadores) {
        List<Partida> partidas = new ArrayList<>();
        File arquivo = new File(CAMINHO_PARTIDAS);
        if (!arquivo.exists()) return partidas;

        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] partes = linha.split(";");
                if (partes.length == 3) {
                    int jogadorId = Integer.parseInt(partes[0]);
                    int pontos = Integer.parseInt(partes[1]);
                    int nivel = Integer.parseInt(partes[2]);

                    // Encontra o jogador correspondente
                    Jogador jogador = jogadores.stream()
                            .filter(j -> j.getId() == jogadorId)
                            .findFirst()
                            .orElse(null);

                    if (jogador != null) {
                        Partida partida = new Partida(jogador);
                        partida.getSistemaPontuacao().setPontos(pontos);
                        partida.getSistemaPontuacao().setNivel(nivel);
                        partidas.add(partida);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao carregar partidas: " + e.getMessage());
        }
        return partidas;
    }
}

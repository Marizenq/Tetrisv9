package tetris.persistence;

import tetris.domain.Jogador;
import tetris.domain.Partida;

import java.util.List;

public interface Persistence {
    void salvarJogador(Jogador jogador);
    List<Jogador> listarJogadores();
    void salvarPartida(Partida partida);
    List<ScoreEntry> rankingPorPontos(int limite);

    class ScoreEntry {
        public final String nome;
        public final int pontos;
        public ScoreEntry(String nome, int pontos) { this.nome = nome; this.pontos = pontos; }
        @Override public String toString() { return nome + " - " + pontos; }
    }
}


package tetris;

import tetris.domain.Jogador;
import tetris.domain.Partida;
import tetris.persistence.PartidaDAO;

public class TestePartidaDAO {
    public static void main(String[] args) {
        try {
            System.out.println("Iniciando teste de PartidaDAO...");

            // Cria um jogador fictício
            Jogador jogador = new Jogador(1, "MarinaTeste");

            // Cria uma partida fictícia
            Partida partida = new Partida();
            partida.setJogador(jogador);
            partida.setPontuacao(150);
            partida.setNivel(2);

            // Salva no banco
            PartidaDAO dao = new PartidaDAO();
            dao.salvar(partida);

            // Tenta carregar a última partida
            Partida recuperada = dao.carregarUltima(jogador);
            if (recuperada != null) {
                System.out.println("Partida recuperada: Pontuação = " + recuperada.getPontuacao() + ", Nível = " + recuperada.getNivel());
            } else {
                System.out.println("Nenhuma partida encontrada.");
            }

        } catch (Exception e) {
            System.err.println("Erro no teste: " + e.getMessage());
        }
    }
}

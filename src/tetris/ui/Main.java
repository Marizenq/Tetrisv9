package tetris.ui;

import tetris.domain.Jogador;
import tetris.domain.Partida;

public class Main {
    public static void main(String[] args) {
        // ⚡ Mostra a janela de cadastro antes do jogo
        CadastroJogadorDialog dialog = new CadastroJogadorDialog(null);
        dialog.setVisible(true);

        // Pega o jogador cadastrado (ou usa um padrão)
        Jogador jogador = dialog.getJogador();
        if (jogador == null) {
            jogador = new Jogador("Jogador 1"); // fallback
        }

        // Cria partida e inicia a TelaPrincipal
        Partida partida = new Partida(jogador);
        TelaPrincipal tela = new TelaPrincipal(partida);
        tela.iniciar();
    }
}

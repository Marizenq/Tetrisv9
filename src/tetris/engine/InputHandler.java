package tetris.engine;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import tetris.domain.Partida;

public class InputHandler implements KeyListener {

    private final Partida partida;

    public InputHandler(Partida partida) {
        this.partida = partida;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (partida.isGameOver()) return;

        // ✅ Ignora entrada se o jogo estiver pausado
        if (partida.isPausado()) return;

        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT -> {
                partida.moverEsquerda();
                System.out.println("[INPUT] Mover para a esquerda");
            }
            case KeyEvent.VK_RIGHT -> {
                partida.moverDireita();
                System.out.println("[INPUT] Mover para a direita");
            }
            case KeyEvent.VK_DOWN -> {
                partida.moverBaixoManual();
                System.out.println("[INPUT] Mover para baixo");
            }
            case KeyEvent.VK_UP -> {
                partida.rotacionarPeca();
                System.out.println("[INPUT] Rotacionar");
            }
            case KeyEvent.VK_SPACE -> {
                System.out.println("[INPUT] Pausar / Retomar via espaço");
                // aqui, se quiser, pode até replicar o botão de pausa:
                // partida.setPausado(!partida.isPausado());
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}

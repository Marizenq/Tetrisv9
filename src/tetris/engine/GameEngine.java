package tetris.engine;

import tetris.domain.Partida;
import tetris.io.SaveManager;

public class GameEngine implements Runnable {
    private final Partida partida;
    private boolean rodando = false;
    private ThreadLoop threadLoop;

    public GameEngine(Partida partida) {
        this.partida = partida;
    }

    public void iniciar() {
        if (!rodando) {
            rodando = true;
            threadLoop = new ThreadLoop(this);
            threadLoop.start();
            System.out.println("[ENGINE] Loop iniciado");
        }
    }

    @Override
    public void run() {
        while (rodando) {
            try {
                // Verifica se o jogo terminou
                if (partida.isGameOver()) {
                    rodando = false;
                    System.out.println("[ENGINE] Game Over!");
                    break;
                }

                // Se estiver pausado, só dorme e continua verificando
                if (partida.isPausado()) {
                    Thread.sleep(100); // verifica a cada 100ms se foi despausado
                    continue;
                }

                // Executa o tick normalmente
                partida.tick();

                // Tempo de atualização do jogo (velocidade das peças)
                Thread.sleep(300); 

            } catch (InterruptedException e) {
                System.err.println("[ENGINE] Thread interrompida: " + e.getMessage());
                Thread.currentThread().interrupt();
            }
        }

        // Finaliza o loop e salva a partida
        parar();
    }

    public void parar() {
        rodando = false;
        if (threadLoop != null) threadLoop.parar();
        SaveManager.salvar(partida);
        System.out.println("[ENGINE] Loop encerrado e partida salva");
    }

    public boolean isRodando() {
        return rodando;
    }
}

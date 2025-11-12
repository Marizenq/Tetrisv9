package tetris.domain;

import java.io.Serializable;

public class Partida implements Serializable {

    private final Jogador jogador;
    private final Tabuleiro tabuleiro;
    private final SistemaPontuacao sistemaPontuacao;
    private Tetromino pecaAtual;
    private boolean gameOver = false;

    // NOVO: flag de pausa
    private boolean pausado = false;

    public Partida(Jogador jogador) {
        this.jogador = jogador;
        this.tabuleiro = new Tabuleiro();
        this.sistemaPontuacao = new SistemaPontuacao();
        this.pecaAtual = Tetromino.gerarAleatorio();
        this.pecaAtual.setPosicao(new Posicao(4, 0)); // início visível
    }

    public void tick() {
        if (gameOver || pausado) return; // não atualiza se pausado

        Tetromino temp = pecaAtual.cloneComNovaPosicao(
                pecaAtual.getPosicao().moverParaBaixo()
        );

        if (tabuleiro.posicaoValida(temp)) {
            pecaAtual = temp;
        } else {
            tabuleiro.fixarPeca(pecaAtual);
            int linhas = tabuleiro.eliminarLinhasCompletas();
            sistemaPontuacao.adicionarLinhas(linhas);
            pecaAtual = Tetromino.gerarAleatorio();
            pecaAtual.setPosicao(new Posicao(4, 0));
            if (!tabuleiro.posicaoValida(pecaAtual)) gameOver = true;
        }
    }

    // Movimento lateral
    public void moverEsquerda() {
        if (pausado) return;
        Tetromino temp = pecaAtual.cloneComNovaPosicao(
                new Posicao(pecaAtual.getPosicao().getX() - 1, pecaAtual.getPosicao().getY())
        );
        if (tabuleiro.posicaoValida(temp)) pecaAtual = temp;
    }

    public void moverDireita() {
        if (pausado) return;
        Tetromino temp = pecaAtual.cloneComNovaPosicao(
                new Posicao(pecaAtual.getPosicao().getX() + 1, pecaAtual.getPosicao().getY())
        );
        if (tabuleiro.posicaoValida(temp)) pecaAtual = temp;
    }

    public void moverBaixoManual() {
        if (pausado) return;
        Tetromino temp = pecaAtual.cloneComNovaPosicao(
                pecaAtual.getPosicao().moverParaBaixo()
        );
        if (tabuleiro.posicaoValida(temp)) {
            pecaAtual = temp;
        } else {
            tabuleiro.fixarPeca(pecaAtual);
            int linhas = tabuleiro.eliminarLinhasCompletas();
            sistemaPontuacao.adicionarLinhas(linhas);
            pecaAtual = Tetromino.gerarAleatorio();
            pecaAtual.setPosicao(new Posicao(4, 0));
            if (!tabuleiro.posicaoValida(pecaAtual)) gameOver = true;
        }
    }

    public void rotacionarPeca() {
        if (pausado) return;
        Tetromino temp = pecaAtual.cloneRotacionado();
        if (tabuleiro.posicaoValida(temp)) pecaAtual = temp;
    }

    // Getters
    public boolean isGameOver() { return gameOver; }
    public Jogador getJogador() { return jogador; }
    public Tabuleiro getTabuleiro() { return tabuleiro; }
    public SistemaPontuacao getSistemaPontuacao() { return sistemaPontuacao; }
    public Tetromino getPecaAtual() { return pecaAtual; }

    // NOVOS métodos para pausar
    public boolean isPausado() { return pausado; }
    public void setPausado(boolean pausado) { this.pausado = pausado; }
}

package tetris.domain;

import java.awt.Color;
import java.util.Random;

public class Tetromino {

    // 🔹 Forma representada por matriz 2D de 4x4
    protected boolean[][] forma;  // ← alterado de private para protected
    protected Color cor;          // ← alterado de private para protected
    protected Posicao posicao;    // ← alterado de private para protected

    public Tetromino() {
        // Construtor padrão vazio necessário para clone
    }

    public Tetromino(boolean[][] forma, Color cor, Posicao posicao) {
        this.forma = forma;
        this.cor = cor;
        this.posicao = posicao;
    }

    // 🔹 Getter e Setter
    public boolean[][] getForma() {
        return forma;
    }

    public void setForma(boolean[][] forma) {
        this.forma = forma;
    }

    public Color getCor() {
        return cor;
    }

    public void setCor(Color cor) {
        this.cor = cor;
    }

    public Posicao getPosicao() {
        return posicao;
    }

    public void setPosicao(Posicao posicao) {
        this.posicao = posicao;
    }

    // 🔹 Cria uma cópia do Tetromino em nova posição
    public Tetromino cloneComNovaPosicao(Posicao novaPosicao) {
        Tetromino copia = new Tetromino();
        boolean[][] novaForma = new boolean[4][4];
        for (int i = 0; i < 4; i++)
            System.arraycopy(this.forma[i], 0, novaForma[i], 0, 4);

        copia.setForma(novaForma);
        copia.setCor(this.cor);
        copia.setPosicao(novaPosicao);
        return copia;
    }

    // 🔹 Geração aleatória de Tetromino
    public static Tetromino gerarAleatorio() {
        Random rand = new Random();
        int tipo = rand.nextInt(7); // 7 tipos clássicos

        boolean[][] forma = new boolean[4][4];
        Color cor;

        switch (tipo) {
            case 0 -> { // I
                forma[1][0] = forma[1][1] = forma[1][2] = forma[1][3] = true;
                cor = Color.CYAN;
            }
            case 1 -> { // O
                forma[1][1] = forma[1][2] = forma[2][1] = forma[2][2] = true;
                cor = Color.YELLOW;
            }
            case 2 -> { // T
                forma[1][0] = forma[1][1] = forma[1][2] = forma[2][1] = true;
                cor = Color.MAGENTA;
            }
            case 3 -> { // S
                forma[1][1] = forma[1][2] = forma[2][0] = forma[2][1] = true;
                cor = Color.GREEN;
            }
            case 4 -> { // Z
                forma[1][0] = forma[1][1] = forma[2][1] = forma[2][2] = true;
                cor = Color.RED;
            }
            case 5 -> { // J
                forma[1][0] = forma[2][0] = forma[2][1] = forma[2][2] = true;
                cor = Color.BLUE;
            }
            default -> { // L
                forma[1][2] = forma[2][0] = forma[2][1] = forma[2][2] = true;
                cor = Color.ORANGE;
            }
        }

        return new Tetromino(forma, cor, new Posicao(4, 0));
    }

    // 🔹 Rotação 90° no sentido horário
    public void rotacionar() {
        boolean[][] novaForma = new boolean[4][4];
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 4; j++)
                novaForma[j][3 - i] = forma[i][j];
        forma = novaForma;
    }

    // 🔹 Cria uma cópia do Tetromino e aplica rotação
    public Tetromino cloneRotacionado() {
        Tetromino copia = cloneComNovaPosicao(new Posicao(posicao.getX(), posicao.getY()));
        copia.rotacionar();
        return copia;
    }
}

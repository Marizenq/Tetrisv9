package tetris.domain;

import java.util.Arrays;
import java.awt.Color;

public class Tabuleiro {
    public static final int LARGURA = 10;
    public static final int ALTURA = 20;

    private final Color[][] grid = new Color[ALTURA][LARGURA];

    public Tabuleiro() {
        for (Color[] row : grid) {
            Arrays.fill(row, null);
        }
    }

    public boolean posicaoValida(Tetromino t) {
        boolean[][] forma = t.getForma();
        Posicao p = t.getPosicao();

        for (int i = 0; i < forma.length; i++) {
            for (int j = 0; j < forma[i].length; j++) {
                if (forma[i][j]) {
                    int x = p.getX() + j;
                    int y = p.getY() + i;

                    if (x < 0 || x >= LARGURA) return false;
                    if (y >= ALTURA) return false;
                    if (y >= 0 && grid[y][x] != null) return false;
                }
            }
        }

        return true;
    }

    public void fixarPeca(Tetromino t) {
        boolean[][] forma = t.getForma();
        Posicao p = t.getPosicao();

        for (int i = 0; i < forma.length; i++) {
            for (int j = 0; j < forma[i].length; j++) {
                if (forma[i][j]) {
                    int x = p.getX() + j;
                    int y = p.getY() + i;

                    if (x >= 0 && x < LARGURA && y >= 0 && y < ALTURA) {
                        grid[y][x] = t.getCor();
                    }
                }
            }
        }
    }

    private boolean linhaCompleta(int y) {
        for (Color c : grid[y]) {
            if (c == null) return false;
        }
        return true;
    }

    private void eliminarLinha(int y) {
        for (int i = y; i > 0; i--) {
            System.arraycopy(grid[i - 1], 0, grid[i], 0, LARGURA);
        }
        Arrays.fill(grid[0], null);
    }

    public int eliminarLinhasCompletas() {
        int eliminadas = 0;

        for (int y = ALTURA - 1; y >= 0; y--) {
            if (linhaCompleta(y)) {
                eliminarLinha(y);
                eliminadas++;
                y++;
            }
        }

        return eliminadas;
    }

    public Color[][] getGrid() {
        return grid;
    }
}


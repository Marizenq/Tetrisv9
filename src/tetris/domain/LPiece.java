package tetris.domain;
import java.awt.Color;
import java.io.Serializable;

public class LPiece extends Tetromino implements Serializable {
    private static final long serialVersionUID = 1L;

    public LPiece() {
        cor = Color.ORANGE;
        forma = new boolean[][] {
            {false, false, true},
            {true, true, true}
        };
        posicao = new Posicao(4, 0);
    }

    @Override
    public void rotacionar() {
        int n = forma.length;
        int m = forma[0].length;
        boolean[][] nova = new boolean[m][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                nova[j][n - 1 - i] = forma[i][j];
        forma = nova;
    }
}

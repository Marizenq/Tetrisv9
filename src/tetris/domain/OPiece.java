package tetris.domain;
import java.awt.Color;
import java.io.Serializable;

public class OPiece extends Tetromino implements Serializable {
    private static final long serialVersionUID = 1L;

    public OPiece() {
        cor = Color.YELLOW;
        forma = new boolean[][] {
            {true, true},
            {true, true}
        };
        posicao = new Posicao(4, 0);
    }

    @Override
    public void rotacionar() {
        // O não rotaciona (forma 2x2)
    }
}

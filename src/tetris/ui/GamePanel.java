package tetris.ui;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;
import tetris.domain.*;
public class GamePanel extends JPanel {
    private static final int TAM_CELULA = 30;
    private static final int INSET = 2; // margem interna para blocos com "grelha"
    private Tabuleiro tabuleiro;
    private Tetromino pecaAtual;
    public GamePanel(Tabuleiro tabuleiro, Tetromino pecaAtual) {
        this.tabuleiro = tabuleiro;
        this.pecaAtual = pecaAtual;
        setPreferredSize(new Dimension(Tabuleiro.LARGURA * TAM_CELULA, Tabuleiro.ALTURA * TAM_CELULA));
        setBackground(Color.BLACK);
        setDoubleBuffered(true);
    }
    public void atualizar(Tabuleiro tabuleiro, Tetromino pecaAtual) {
        this.tabuleiro = tabuleiro;
        this.pecaAtual = pecaAtual;
        repaint();
    }
    @Override protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth();
        int h = getHeight();

        // Fundo com leve gradiente para dinamismo
        GradientPaint bg = new GradientPaint(0, 0, new Color(10, 10, 14), 0, h, new Color(20, 20, 26));
        g2.setPaint(bg);
        g2.fillRect(0, 0, w, h);

        // Desenha blocos fixos com efeito "bevel"
        Color[][] grid = tabuleiro.getGrid();
        for (int y = 0; y < Tabuleiro.ALTURA; y++) {
            for (int x = 0; x < Tabuleiro.LARGURA; x++) {
                Color c = grid[y][x];
                if (c != null) drawBlock(g2, x, y, c, 1.0f);
            }
        }

        // Desenha "ghost" da peça atual (onde ela cairá) com transparência
        if (pecaAtual != null) {
            Tetromino ghost = pecaAtual.cloneComNovaPosicao(new Posicao(
                    pecaAtual.getPosicao().getX(), pecaAtual.getPosicao().getY()));
            while (tabuleiro.posicaoValida(ghost)) {
                ghost = ghost.cloneComNovaPosicao(ghost.getPosicao().moverParaBaixo());
            }
            ghost = ghost.cloneComNovaPosicao(new Posicao(ghost.getPosicao().getX(), ghost.getPosicao().getY() - 1));

            boolean[][] formaG = ghost.getForma();
            Color ghostColor = new Color(pecaAtual.getCor().getRed(), pecaAtual.getCor().getGreen(), pecaAtual.getCor().getBlue(), 80);
            for (int i = 0; i < formaG.length; i++) {
                for (int j = 0; j < formaG[i].length; j++) {
                    if (formaG[i][j]) {
                        int gx = ghost.getPosicao().getX() + j;
                        int gy = ghost.getPosicao().getY() + i;
                        drawBlock(g2, gx, gy, ghostColor, 0.5f);
                    }
                }
            }
        }

        // Desenha peça atual com efeito
        if (pecaAtual != null) {
            boolean[][] forma = pecaAtual.getForma();
            for (int i = 0; i < forma.length; i++) {
                for (int j = 0; j < forma[i].length; j++) {
                    if (forma[i][j]) {
                        int px = (pecaAtual.getPosicao().getX() + j);
                        int py = (pecaAtual.getPosicao().getY() + i);
                        // leve sombra
                        drawShadow(g2, px, py);
                        drawBlock(g2, px, py, pecaAtual.getCor(), 1.0f);
                    }
                }
            }
        }

        // Grelha sutil
        g2.setColor(new Color(255, 255, 255, 28));
        for (int x = 0; x <= Tabuleiro.LARGURA; x++) g2.drawLine(x * TAM_CELULA, 0, x * TAM_CELULA, Tabuleiro.ALTURA * TAM_CELULA);
        for (int y = 0; y <= Tabuleiro.ALTURA; y++) g2.drawLine(0, y * TAM_CELULA, Tabuleiro.LARGURA * TAM_CELULA, y * TAM_CELULA);

        g2.dispose();
    }

    private void drawBlock(Graphics2D g2, int cx, int cy, Color base, float alpha) {
        int x = cx * TAM_CELULA + INSET;
        int y = cy * TAM_CELULA + INSET;
        int size = TAM_CELULA - INSET * 2;

        Color brighter = base.brighter();
        Color darker = base.darker();

        Composite old = g2.getComposite();
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));

        // corpo com leve gradiente
        GradientPaint gp = new GradientPaint(x, y, brighter, x + size, y + size, base);
        g2.setPaint(gp);
        g2.fillRoundRect(x, y, size, size, 8, 8);

        // borda
        g2.setPaint(darker);
        g2.setStroke(new BasicStroke(1.2f));
        g2.drawRoundRect(x, y, size, size, 8, 8);

        // brilho superior/esquerdo
        g2.setPaint(new Color(brighter.getRed(), brighter.getGreen(), brighter.getBlue(), 180));
        g2.drawLine(x + 2, y + 2, x + size - 2, y + 2);
        g2.drawLine(x + 2, y + 2, x + 2, y + size - 2);

        g2.setComposite(old);
    }

    private void drawShadow(Graphics2D g2, int cx, int cy) {
        int x = cx * TAM_CELULA + INSET + 2;
        int y = cy * TAM_CELULA + INSET + 2;
        int size = TAM_CELULA - INSET * 2;
        Composite old = g2.getComposite();
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.18f));
        g2.setColor(Color.black);
        g2.fillRoundRect(x, y, size, size, 8, 8);
        g2.setComposite(old);
    }
}

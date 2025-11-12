package tetris.ui;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import tetris.domain.SistemaPontuacao;
public class ScorePanel extends JPanel {
    private final JLabel lblPontuacao = new JLabel("Pontuacao: 0");
    private final JLabel lblNivel = new JLabel("Nivel: 1");
    public ScorePanel() {
        setLayout(new GridLayout(2,1,0,8));
        setPreferredSize(new Dimension(200,80));
        setOpaque(false);
        setBorder(new EmptyBorder(12, 12, 12, 12));
        lblPontuacao.setForeground(Color.WHITE); lblNivel.setForeground(Color.WHITE);
        lblPontuacao.setHorizontalAlignment(SwingConstants.CENTER);
        lblNivel.setHorizontalAlignment(SwingConstants.CENTER);
        lblPontuacao.setFont(new Font("Consolas", Font.BOLD, 18));
        lblNivel.setFont(new Font("Consolas", Font.BOLD, 18));
        add(lblPontuacao); add(lblNivel);
    }
    @Override protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth();
        int h = getHeight();
        GradientPaint gp = new GradientPaint(0, 0, new Color(35, 35, 45), 0, h, new Color(25, 25, 35));
        g2.setPaint(gp);
        g2.fillRoundRect(6, 6, w - 12, h - 12, 16, 16);
        g2.setColor(new Color(255,255,255,40));
        g2.setStroke(new BasicStroke(1.2f));
        g2.drawRoundRect(6, 6, w - 12, h - 12, 16, 16);
        g2.dispose();
        super.paintComponent(g);
    }
    public void atualizar(SistemaPontuacao sistema) {
        lblPontuacao.setText("Pontuacao: " + sistema.getPontos());
        lblNivel.setText("Nivel: " + sistema.getNivel());
    }
}


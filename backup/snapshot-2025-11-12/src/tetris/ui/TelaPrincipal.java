package tetris.ui;

import java.awt.*;
import javax.swing.*;
import tetris.domain.Partida;
import tetris.engine.*;

public class TelaPrincipal extends JFrame {

    private final Partida partida;
    private final GamePanel gamePanel;
    private final ScorePanel scorePanel;
    private final GameEngine engine;
    private Timer timerUI;

    public TelaPrincipal(Partida partida) {
        super("Tetris - Projeto AcadǦmico");
        this.partida = partida;

        engine = new GameEngine(partida);
        gamePanel = new GamePanel(partida.getTabuleiro(), partida.getPecaAtual());
        scorePanel = new ScorePanel();

        JButton btnPausar = new JButton("Pausar / Retomar");
        btnPausar.setFont(new Font("Consolas", Font.PLAIN, 12));
        btnPausar.setFocusPainted(false);
        btnPausar.setBackground(Color.LIGHT_GRAY);

        btnPausar.addActionListener(e -> {
            partida.setPausado(!partida.isPausado());
            this.requestFocusInWindow();
        });

        JPanel painelInferior = new JPanel();
        painelInferior.setLayout(new FlowLayout(FlowLayout.CENTER));
        painelInferior.add(btnPausar);

        setLayout(new BorderLayout());
        add(gamePanel, BorderLayout.CENTER);
        add(scorePanel, BorderLayout.EAST);
        add(painelInferior, BorderLayout.SOUTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setResizable(false);
        setLocationRelativeTo(null);

        addKeyListener(new InputHandler(partida));

        timerUI = new Timer(50, e -> atualizarTela());
    }

    public void iniciar() {
        engine.iniciar();
        timerUI.start();
        setVisible(true);
        this.requestFocusInWindow();
    }

    private void atualizarTela() {
        if (!partida.isPausado()) {
            gamePanel.atualizar(partida.getTabuleiro(), partida.getPecaAtual());
            scorepanelUpdate();
        }

        if (partida.isGameOver()) {
            timerUI.stop();
            JOptionPane.showMessageDialog(this,
                    "Game Over!\nPontua��ǜo final: " + partida.getSistemaPontuacao().getPontos());
            dispose();
        }
    }

    private void scorepanelUpdate() {
        scorePanel.atualizar(partida.getSistemaPontuacao());
    }
}


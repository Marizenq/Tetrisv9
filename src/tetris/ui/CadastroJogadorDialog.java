package tetris.ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.text.*;
import tetris.domain.Jogador;
import tetris.persistence.PersistenceProvider;

public class CadastroJogadorDialog extends JDialog {

    private static final int MAX_LEN = 10;

    private JTextField txtNome;
    private JLabel lblHint;
    private JLabel lblCount;
    private boolean confirmado = false;
    private Jogador jogador;

    public CadastroJogadorDialog(JFrame parent) {
        super(parent, "Cadastro de Jogador", true);
        setLayout(new BorderLayout());
        setResizable(false);

        // Cabeçalho estilizado
        JLabel titulo = new JLabel("Nickname de Tetriszeiro", SwingConstants.CENTER);
        titulo.setFont(new Font("Consolas", Font.BOLD, 18));
        titulo.setForeground(new Color(240, 240, 255));
        JPanel header = new JPanel(new BorderLayout());
        header.setBorder(new EmptyBorder(12,12,8,12));
        header.setBackground(new Color(30,30,40));
        header.add(titulo, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        // Centro com campo + dica
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBorder(new EmptyBorder(12,12,12,12));

        txtNome = new JTextField();
        txtNome.setFont(new Font("Consolas", Font.PLAIN, 16));
        txtNome.setColumns(16);
        ((PlainDocument) txtNome.getDocument()).setDocumentFilter(new NicknameFilter());

        lblHint = new JLabel("Use letras e números, sem espaços. Máx: 10.");
        lblHint.setForeground(new Color(180, 180, 200));
        lblHint.setFont(new Font("Consolas", Font.PLAIN, 12));

        lblCount = new JLabel("0/" + MAX_LEN);
        lblCount.setForeground(new Color(180, 180, 200));
        lblCount.setFont(new Font("Consolas", Font.PLAIN, 12));
        lblCount.setAlignmentX(Component.RIGHT_ALIGNMENT);

        txtNome.getDocument().addDocumentListener(new SimpleDocListener(() -> {
            String t = txtNome.getText();
            lblCount.setText(t.length() + "/" + MAX_LEN);
        }));

        center.add(txtNome);
        center.add(Box.createVerticalStrut(6));
        center.add(lblHint);
        center.add(Box.createVerticalStrut(4));
        center.add(lblCount);
        add(center, BorderLayout.CENTER);

        // Botões
        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnRanking = new JButton("Ranking de jogadores");
        JButton btnOk = new JButton("OK");
        JButton btnCancelar = new JButton("Cancelar");
        btnOk.setEnabled(false);

        // Habilita OK somente se houver algo (filtro já garante validade)
        txtNome.getDocument().addDocumentListener(new SimpleDocListener(() -> {
            btnOk.setEnabled(!txtNome.getText().isEmpty());
        }));

        btnOk.addActionListener(e -> {
            String nome = txtNome.getText().trim();
            if (!nome.isEmpty()) {
                jogador = new Jogador(nome);
                // salvar via provider (SQLite se disponível, senão arquivo)
                PersistenceProvider.get().salvarJogador(jogador);
                confirmado = true;
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Digite um nome válido!");
            }
        });

        btnCancelar.addActionListener(e -> dispose());

        btnRanking.addActionListener(e -> {
            RankingDialog dlg = new RankingDialog(this);
            dlg.setVisible(true);
        });

        botoes.add(btnRanking);
        botoes.add(btnOk);
        botoes.add(btnCancelar);
        add(botoes, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(parent);
    }

    // salvamento agora é feito pelo PersistenceProvider

    public boolean isConfirmado() { return confirmado; }
    public Jogador getJogador() { return jogador; }

    // Filtro que permite apenas [A-Za-z0-9], até 10 chars
    private class NicknameFilter extends DocumentFilter {
        private boolean isValid(String s) {
            return s.length() <= MAX_LEN && s.matches("[A-Za-z0-9]*");
        }
        @Override public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
            if (string == null) return;
            Document doc = fb.getDocument();
            StringBuilder sb = new StringBuilder(doc.getText(0, doc.getLength()));
            sb.insert(offset, string);
            if (isValid(sb.toString())) super.insertString(fb, offset, string, attr);
            else Toolkit.getDefaultToolkit().beep();
        }
        @Override public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
            Document doc = fb.getDocument();
            StringBuilder sb = new StringBuilder(doc.getText(0, doc.getLength()));
            sb.replace(offset, offset + length, text == null ? "" : text);
            if (isValid(sb.toString())) super.replace(fb, offset, length, text, attrs);
            else Toolkit.getDefaultToolkit().beep();
        }
        @Override public void remove(FilterBypass fb, int offset, int length) throws BadLocationException {
            super.remove(fb, offset, length);
        }
    }

    // Listener simples para reações ao digitar
    private static class SimpleDocListener implements javax.swing.event.DocumentListener {
        private final Runnable cb;
        SimpleDocListener(Runnable cb) { this.cb = cb; }
        @Override public void insertUpdate(javax.swing.event.DocumentEvent e) { cb.run(); }
        @Override public void removeUpdate(javax.swing.event.DocumentEvent e) { cb.run(); }
        @Override public void changedUpdate(javax.swing.event.DocumentEvent e) { cb.run(); }
    }
}

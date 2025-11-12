package tetris.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import tetris.persistence.Persistence;
import tetris.persistence.PersistenceProvider;

public class RankingDialog extends JDialog {
    public RankingDialog(Dialog parent) {
        super(parent, "Ranking de Jogadores", true);
        montarUI();
        setSize(320, 420);
        setLocationRelativeTo(parent);
        setResizable(false);
    }

    private void montarUI() {
        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("Ranking de Jogadores", SwingConstants.CENTER);
        titulo.setBorder(new EmptyBorder(12, 12, 8, 12));
        titulo.setFont(new Font("Consolas", Font.BOLD, 18));
        add(titulo, BorderLayout.NORTH);

        DefaultListModel<String> model = new DefaultListModel<>();
        Persistence p = PersistenceProvider.get();
        List<Persistence.ScoreEntry> top = p.rankingPorPontos(50);
        if (top.isEmpty()) {
            // fallback: apenas lista de jogadores, se ainda não houver partidas salvas
            p.listarJogadores().forEach(j -> model.addElement(j.getNome()));
        } else {
            int pos = 1;
            for (Persistence.ScoreEntry e : top) {
                model.addElement(String.format("%02d) %s — %d", pos++, e.nome, e.pontos));
            }
        }
        JList<String> list = new JList<>(model);
        list.setFont(new Font("Consolas", Font.PLAIN, 14));
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scroll = new JScrollPane(list);
        scroll.setBorder(new EmptyBorder(8, 12, 8, 12));
        add(scroll, BorderLayout.CENTER);

        JButton fechar = new JButton("Fechar");
        fechar.addActionListener(e -> dispose());
        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.add(fechar);
        add(south, BorderLayout.SOUTH);
    }

    // Carregamento passa a ser via PersistenceProvider
}

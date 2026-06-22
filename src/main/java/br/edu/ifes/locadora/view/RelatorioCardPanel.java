package br.edu.ifes.locadora.view;

import br.edu.ifes.locadora.model.RelatorioTipo;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;

public class RelatorioCardPanel extends JPanel {

    public RelatorioCardPanel(RelatorioTipo tipo, Runnable acaoGerar) {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(248, 250, 252));
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 232)),
                BorderFactory.createEmptyBorder(16, 16, 16, 16)
        ));

        JLabel tituloLabel = new JLabel(tipo.getTitulo());
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 17));
        tituloLabel.setForeground(new Color(30, 45, 65));

        JLabel descricaoLabel = new JLabel("<html><body style='width: 330px'>" + tipo.getDescricao() + "</body></html>");
        descricaoLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        descricaoLabel.setForeground(new Color(80, 90, 105));

        JButton gerarButton = new JButton("Gerar Relatorio");
        gerarButton.setFont(new Font("Arial", Font.BOLD, 13));
        gerarButton.setFocusPainted(false);
        gerarButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        gerarButton.addActionListener(e -> acaoGerar.run());

        add(tituloLabel, BorderLayout.NORTH);
        add(descricaoLabel, BorderLayout.CENTER);
        add(gerarButton, BorderLayout.SOUTH);
    }
}

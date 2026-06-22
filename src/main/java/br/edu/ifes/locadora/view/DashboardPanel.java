package br.edu.ifes.locadora.view;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

public class DashboardPanel extends JPanel {

    public DashboardPanel() {
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(28, 32, 28, 32));
        setBackground(Color.WHITE);

        JLabel titulo = new JLabel("Dashboard");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        add(titulo, BorderLayout.NORTH);

        JPanel cards = new JPanel(new GridLayout(2, 2, 16, 16));
        cards.setBackground(Color.WHITE);
        cards.add(criarCard("Relatorios disponiveis", "4"));
        cards.add(criarCard("Banco de dados", "loc004"));
        cards.add(criarCard("JasperReports", "Integrado"));
        cards.add(criarCard("Status", "Pronto para gerar relatorios"));

        add(cards, BorderLayout.CENTER);
    }

    private JPanel criarCard(String titulo, String valor) {
        JPanel card = new JPanel(new BorderLayout(8, 8));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 232)),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)
        ));
        card.setBackground(new Color(248, 250, 252));

        JLabel tituloLabel = new JLabel(titulo);
        tituloLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        tituloLabel.setForeground(new Color(80, 90, 105));

        JLabel valorLabel = new JLabel(valor);
        valorLabel.setFont(new Font("Arial", Font.BOLD, 22));
        valorLabel.setForeground(new Color(30, 45, 65));

        card.add(tituloLabel, BorderLayout.NORTH);
        card.add(valorLabel, BorderLayout.CENTER);
        return card;
    }
}

package br.edu.ifes.locadora.view;

import br.edu.ifes.locadora.config.AppConfig;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

public class MainFrame extends JFrame {

    private final CardLayout cardLayout;
    private final JPanel conteudoPanel;
    private final StatusBarPanel statusBarPanel;

    public MainFrame() {
        AppConfig appConfig = AppConfig.getInstance();
        setTitle(appConfig.getNomeAplicacao());
        setSize(1000, 650);
        setMinimumSize(new Dimension(900, 560));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        cardLayout = new CardLayout();
        conteudoPanel = new JPanel(cardLayout);
        statusBarPanel = new StatusBarPanel();

        conteudoPanel.add(new DashboardPanel(), "dashboard");
        conteudoPanel.add(new RelatoriosPanel(), "relatorios");

        add(criarCabecalho(), BorderLayout.NORTH);
        add(criarMenuLateral(), BorderLayout.WEST);
        add(conteudoPanel, BorderLayout.CENTER);
        add(statusBarPanel, BorderLayout.SOUTH);
    }

    private JPanel criarCabecalho() {
        JPanel cabecalho = new JPanel(new GridLayout(3, 1, 0, 2));
        cabecalho.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));
        cabecalho.setBackground(new Color(30, 45, 65));

        cabecalho.add(criarCabecalhoLabel("Instituto Federal do Espirito Santo", Font.BOLD, 17));
        cabecalho.add(criarCabecalhoLabel("Banco de Dados I", Font.PLAIN, 14));
        cabecalho.add(criarCabecalhoLabel("2o Trabalho - Relatorios Jaspersoft Studio", Font.PLAIN, 14));
        return cabecalho;
    }

    private JLabel criarCabecalhoLabel(String texto, int estilo, int tamanho) {
        JLabel label = new JLabel(texto);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", estilo, tamanho));
        return label;
    }

    private JPanel criarMenuLateral() {
        JPanel menu = new JPanel(new GridLayout(0, 1, 0, 8));
        menu.setBorder(BorderFactory.createEmptyBorder(20, 12, 20, 12));
        menu.setPreferredSize(new Dimension(170, 0));
        menu.setBackground(new Color(240, 243, 247));

        JButton dashboardButton = criarBotao("Dashboard");
        JButton relatoriosButton = criarBotao("Relatorios");
        JButton sairButton = criarBotao("Sair");

        dashboardButton.addActionListener(e -> mostrarTela("dashboard", "Dashboard"));
        relatoriosButton.addActionListener(e -> mostrarTela("relatorios", "Relatorios disponiveis"));
        sairButton.addActionListener(e -> dispose());

        menu.add(dashboardButton);
        menu.add(relatoriosButton);
        menu.add(sairButton);

        return menu;
    }

    private JButton criarBotao(String texto) {
        JButton button = new JButton(texto);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(145, 44));
        return button;
    }

    private void mostrarTela(String nomeTela, String status) {
        cardLayout.show(conteudoPanel, nomeTela);
        statusBarPanel.setStatus(status);
    }
}

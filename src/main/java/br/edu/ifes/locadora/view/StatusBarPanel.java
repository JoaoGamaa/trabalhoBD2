package br.edu.ifes.locadora.view;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class StatusBarPanel extends JPanel {

    private final JLabel labelStatus;

    public StatusBarPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
        labelStatus = new JLabel("Aplicacao pronta para gerar relatorios");
        add(labelStatus, BorderLayout.WEST);
    }

    public void setStatus(String status) {
        labelStatus.setText(status);
    }
}

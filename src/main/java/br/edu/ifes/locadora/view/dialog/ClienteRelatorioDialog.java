package br.edu.ifes.locadora.view.dialog;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;

public class ClienteRelatorioDialog extends JDialog {

    private final JTextField codigoClienteField;
    private boolean confirmado;

    public ClienteRelatorioDialog(JFrame owner) {
        super(owner, "Cliente do relatorio", true);
        setSize(360, 150);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(10, 10));

        codigoClienteField = new JTextField(12);

        JPanel formulario = new JPanel(new FlowLayout(FlowLayout.LEFT));
        formulario.setBorder(BorderFactory.createEmptyBorder(18, 16, 8, 16));
        formulario.add(new JLabel("Codigo do cliente:"));
        formulario.add(codigoClienteField);

        add(formulario, BorderLayout.CENTER);
        add(criarBotoes(), BorderLayout.SOUTH);
    }

    public boolean isConfirmado() {
        return confirmado;
    }

    public String getCodigoCliente() {
        return codigoClienteField.getText();
    }

    private JPanel criarBotoes() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cancelarButton = new JButton("Cancelar");
        JButton confirmarButton = new JButton("Confirmar");

        cancelarButton.addActionListener(e -> {
            confirmado = false;
            dispose();
        });
        confirmarButton.addActionListener(e -> {
            confirmado = true;
            dispose();
        });

        panel.add(cancelarButton);
        panel.add(confirmarButton);
        return panel;
    }
}

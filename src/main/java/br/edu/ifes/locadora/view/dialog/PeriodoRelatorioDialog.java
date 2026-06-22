package br.edu.ifes.locadora.view.dialog;

import br.edu.ifes.locadora.model.PeriodoRelatorio;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

public class PeriodoRelatorioDialog extends JDialog {

    private final JTextField mesInicialField;
    private final JTextField anoInicialField;
    private final JTextField mesFinalField;
    private final JTextField anoFinalField;
    private boolean confirmado;

    public PeriodoRelatorioDialog(JFrame owner) {
        super(owner, "Periodo do relatorio", true);
        setSize(380, 260);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(10, 10));

        mesInicialField = new JTextField(8);
        anoInicialField = new JTextField(8);
        mesFinalField = new JTextField(8);
        anoFinalField = new JTextField(8);

        add(criarFormulario(), BorderLayout.CENTER);
        add(criarBotoes(), BorderLayout.SOUTH);
    }

    public boolean isConfirmado() {
        return confirmado;
    }

    public PeriodoRelatorio getPeriodoRelatorio() {
        return new PeriodoRelatorio(
                parseInteger(mesInicialField.getText(), "Mes inicial"),
                parseInteger(anoInicialField.getText(), "Ano inicial"),
                parseInteger(mesFinalField.getText(), "Mes final"),
                parseInteger(anoFinalField.getText(), "Ano final")
        );
    }

    private JPanel criarFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 8, 16));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        adicionarCampo(panel, gbc, 0, "Mes inicial:", mesInicialField);
        adicionarCampo(panel, gbc, 1, "Ano inicial:", anoInicialField);
        adicionarCampo(panel, gbc, 2, "Mes final:", mesFinalField);
        adicionarCampo(panel, gbc, 3, "Ano final:", anoFinalField);
        return panel;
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

    private void adicionarCampo(JPanel panel, GridBagConstraints gbc, int linha, String label, JTextField field) {
        gbc.gridx = 0;
        gbc.gridy = linha;
        gbc.weightx = 0;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        panel.add(field, gbc);
    }

    private Integer parseInteger(String texto, String campo) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (Exception e) {
            throw new IllegalArgumentException(campo + " deve ser numerico.");
        }
    }
}

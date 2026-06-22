package br.edu.ifes.locadora;

import br.edu.ifes.locadora.view.MainFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Se o tema do sistema falhar, o Swing usa o tema padrao.
            }

            new MainFrame().setVisible(true);
        });
    }
}

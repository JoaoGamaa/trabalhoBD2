package br.edu.ifes.locadora.util;

import javax.swing.JOptionPane;
import java.awt.Component;

public final class MensagemUtil {

    private MensagemUtil() {
    }

    public static void sucesso(Component parent, String mensagem) {
        JOptionPane.showMessageDialog(parent, mensagem, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void informacao(Component parent, String titulo, String mensagem) {
        JOptionPane.showMessageDialog(parent, mensagem, titulo, JOptionPane.INFORMATION_MESSAGE);
    }

    public static void erro(Component parent, String mensagem) {
        JOptionPane.showMessageDialog(parent, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    public static boolean confirmar(Component parent, String mensagem) {
        int opcao = JOptionPane.showConfirmDialog(parent, mensagem, "Confirmar", JOptionPane.YES_NO_OPTION);
        return opcao == JOptionPane.YES_OPTION;
    }
}

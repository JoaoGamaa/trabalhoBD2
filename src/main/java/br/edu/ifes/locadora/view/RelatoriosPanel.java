package br.edu.ifes.locadora.view;

import br.edu.ifes.locadora.model.PeriodoRelatorio;
import br.edu.ifes.locadora.model.RelatorioExecucao;
import br.edu.ifes.locadora.model.RelatorioTipo;
import br.edu.ifes.locadora.service.JasperRelatorioService;
import br.edu.ifes.locadora.service.RelatorioService;
import br.edu.ifes.locadora.service.ValidacaoRelatorioService;
import br.edu.ifes.locadora.util.MensagemUtil;
import br.edu.ifes.locadora.view.dialog.ClienteRelatorioDialog;
import br.edu.ifes.locadora.view.dialog.PeriodoRelatorioDialog;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

public class RelatoriosPanel extends JPanel {

    private final RelatorioService relatorioService;
    private final ValidacaoRelatorioService validacaoRelatorioService;

    public RelatoriosPanel() {
        /*
         * A view chama apenas a service.
         * A futura integracao Jasper ficara escondida atras de RelatorioService.
         */
        this.relatorioService = new JasperRelatorioService();
        this.validacaoRelatorioService = new ValidacaoRelatorioService();

        setLayout(new BorderLayout(16, 16));
        setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));
        setBackground(Color.WHITE);

        JLabel titulo = new JLabel("Relatorios");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(new Color(30, 45, 65));

        JPanel cards = new JPanel(new GridLayout(2, 2, 16, 16));
        cards.setBackground(Color.WHITE);
        cards.add(new RelatorioCardPanel(RelatorioTipo.FITAS_NAO_DEVOLVIDAS, this::gerarFitasNaoDevolvidas));
        cards.add(new RelatorioCardPanel(RelatorioTipo.VALOR_A_RECEBER, this::gerarValorAReceber));
        cards.add(new RelatorioCardPanel(RelatorioTipo.VALOR_ARRECADADO_PERIODO, this::gerarValorArrecadadoPeriodo));
        cards.add(new RelatorioCardPanel(RelatorioTipo.VALOR_ARRECADADO_CLIENTE, this::gerarValorArrecadadoCliente));

        add(titulo, BorderLayout.NORTH);
        add(cards, BorderLayout.CENTER);
    }

    private void gerarFitasNaoDevolvidas() {
        try {
            mostrarExecucao(relatorioService.gerarFitasNaoDevolvidas());
        } catch (Exception e) {
            MensagemUtil.erro(this, e.getMessage());
        }
    }

    private void gerarValorAReceber() {
        try {
            mostrarExecucao(relatorioService.gerarValorAReceber());
        } catch (Exception e) {
            MensagemUtil.erro(this, e.getMessage());
        }
    }

    private void gerarValorArrecadadoPeriodo() {
        PeriodoRelatorioDialog dialog = new PeriodoRelatorioDialog(null);
        dialog.setVisible(true);
        if (!dialog.isConfirmado()) {
            return;
        }

        try {
            PeriodoRelatorio periodo = dialog.getPeriodoRelatorio();
            mostrarExecucao(relatorioService.gerarValorArrecadadoPorPeriodo(periodo));
        } catch (Exception e) {
            MensagemUtil.erro(this, e.getMessage());
        }
    }

    private void gerarValorArrecadadoCliente() {
        ClienteRelatorioDialog dialog = new ClienteRelatorioDialog(null);
        dialog.setVisible(true);
        if (!dialog.isConfirmado()) {
            return;
        }

        try {
            Integer codCliente = validacaoRelatorioService.validarCodigoCliente(dialog.getCodigoCliente());
            mostrarExecucao(relatorioService.gerarValorArrecadadoPorCliente(codCliente));
        } catch (Exception e) {
            MensagemUtil.erro(this, e.getMessage());
        }
    }

    private void mostrarExecucao(RelatorioExecucao execucao) {
        String mensagem = execucao.getMensagem()
                + "\n\nRelatorio: " + execucao.getTipo().getTitulo()
                + "\nArquivo: " + execucao.getTipo().getNomeArquivoJasper()
                + "\nParametros: " + execucao.getParametrosResumo();
        MensagemUtil.informacao(this, "Relatorio", mensagem);
    }
}

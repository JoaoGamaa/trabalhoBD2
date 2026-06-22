package br.edu.ifes.locadora.service;

import br.edu.ifes.locadora.database.ConnectionFactory;
import br.edu.ifes.locadora.model.PeriodoRelatorio;
import br.edu.ifes.locadora.model.RelatorioExecucao;
import br.edu.ifes.locadora.model.RelatorioTipo;
import br.edu.ifes.locadora.util.DataUtil;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class JasperRelatorioService implements RelatorioService {

    private static final String PASTA_RELATORIOS = "/relatorios/";

    private final ValidacaoRelatorioService validacaoRelatorioService;

    public JasperRelatorioService() {
        /*
         * Service: camada chamada pela interface.
         * Aqui ficam validacoes e a chamada ao JasperReports.
         */
        this.validacaoRelatorioService = new ValidacaoRelatorioService();
    }

    @Override
    public RelatorioExecucao gerarFitasNaoDevolvidas() {
        /*
         * Integracao Jasper:
         * 1. Carrega o JRXML da pasta resources/relatorios.
         * 2. Compila o desenho do relatorio.
         * 3. Preenche com a conexao JDBC do banco loc004.
         * 4. Abre o JasperViewer.
         */
        return gerarRelatorio(RelatorioTipo.FITAS_NAO_DEVOLVIDAS, new HashMap<>(), "Sem parametros");
    }

    @Override
    public RelatorioExecucao gerarValorAReceber() {
        /*
         * Observacao:
         * Confirmar com o professor a regra de valor a receber, pois o DER enviado
         *    possui locacao.val_locacao e locacao.dat_devolucao, mas nao possui campo
         *    explicito de pagamento.
         */
        return gerarRelatorio(RelatorioTipo.VALOR_A_RECEBER, new HashMap<>(), "Sem parametros");
    }

    @Override
    public RelatorioExecucao gerarValorArrecadadoPorPeriodo(PeriodoRelatorio periodo) {
        validacaoRelatorioService.validarPeriodo(periodo);
        /*
         * O JRXML deste relatorio usa os parametros data_inicio e data_fim.
         */
        Map<String, Object> parametros = new HashMap<>();
        parametros.put("data_inicio", DataUtil.inicioDoPeriodo(periodo));
        parametros.put("data_fim", DataUtil.fimDoPeriodo(periodo));

        return gerarRelatorio(
                RelatorioTipo.VALOR_ARRECADADO_PERIODO,
                parametros,
                DataUtil.formatarPeriodo(periodo)
        );
    }

    @Override
    public RelatorioExecucao gerarValorArrecadadoPorCliente(Integer codCliente) {
        if (codCliente == null || codCliente <= 0) {
            throw new IllegalArgumentException("Codigo do cliente deve ser um numero inteiro positivo.");
        }
        /*
         * O JRXML deste relatorio usa o parametro cod_cliente.
         */
        Map<String, Object> parametros = new HashMap<>();
        parametros.put("cod_cliente", codCliente);

        return gerarRelatorio(
                RelatorioTipo.VALOR_ARRECADADO_CLIENTE,
                parametros,
                "Codigo do cliente: " + codCliente
        );
    }

    private RelatorioExecucao gerarRelatorio(RelatorioTipo tipo, Map<String, Object> parametros, String parametrosResumo) {
        String caminho = PASTA_RELATORIOS + tipo.getNomeArquivoJasper();

        try (InputStream arquivo = getClass().getResourceAsStream(caminho)) {
            if (arquivo == null) {
                throw new IllegalStateException("Arquivo de relatorio nao encontrado: " + caminho);
            }

            try (Connection connection = ConnectionFactory.getInstance().getConnection()) {
                JasperReport relatorio = JasperCompileManager.compileReport(arquivo);
                JasperPrint impressao = JasperFillManager.fillReport(relatorio, parametros, connection);
                JasperViewer.viewReport(impressao, false);
            }

            return criarExecucao(tipo, parametrosResumo, "Relatorio aberto no JasperViewer.");
        } catch (SQLException e) {
            throw new IllegalStateException(e.getMessage(), e);
        } catch (Exception e) {
            throw new IllegalStateException("Erro ao gerar relatorio: " + e.getMessage(), e);
        }
    }

    private RelatorioExecucao criarExecucao(RelatorioTipo tipo, String parametrosResumo, String mensagem) {
        return new RelatorioExecucao(
                tipo,
                LocalDateTime.now(),
                parametrosResumo,
                mensagem
        );
    }
}

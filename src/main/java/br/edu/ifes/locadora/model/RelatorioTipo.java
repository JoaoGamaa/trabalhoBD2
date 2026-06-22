package br.edu.ifes.locadora.model;

public enum RelatorioTipo {

    FITAS_NAO_DEVOLVIDAS(
            "Fitas locadas e nao devolvidas",
            "Lista fitas ainda nao devolvidas por cliente, com total por cliente e total geral.",
            "relatorio_fitas_nao_devolvidas.jrxml"
    ),
    VALOR_A_RECEBER(
            "Valor a receber",
            "Exibe valores ainda nao recebidos agrupados por ano/mes e cliente.",
            "relatorio_valor_a_receber.jrxml"
    ),
    VALOR_ARRECADADO_PERIODO(
            "Valor arrecadado por periodo",
            "Exibe o valor arrecadado por mes conforme periodo informado.",
            "relatorio_valor_arrecadado_periodo.jrxml"
    ),
    VALOR_ARRECADADO_CLIENTE(
            "Valor arrecadado por cliente",
            "Exibe o valor gasto por cliente e dependentes, incluindo valores nao pagos.",
            "relatorio_valor_arrecadado_cliente.jrxml"
    );

    private final String titulo;
    private final String descricao;
    private final String nomeArquivoJasper;

    RelatorioTipo(String titulo, String descricao, String nomeArquivoJasper) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.nomeArquivoJasper = nomeArquivoJasper;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getNomeArquivoJasper() {
        return nomeArquivoJasper;
    }
}

package br.edu.ifes.locadora.service;

import br.edu.ifes.locadora.model.PeriodoRelatorio;
import br.edu.ifes.locadora.model.RelatorioExecucao;

public interface RelatorioService {

    RelatorioExecucao gerarFitasNaoDevolvidas();

    RelatorioExecucao gerarValorAReceber();

    RelatorioExecucao gerarValorArrecadadoPorPeriodo(PeriodoRelatorio periodo);

    RelatorioExecucao gerarValorArrecadadoPorCliente(Integer codCliente);
}

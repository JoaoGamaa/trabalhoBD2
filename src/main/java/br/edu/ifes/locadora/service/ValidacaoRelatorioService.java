package br.edu.ifes.locadora.service;

import br.edu.ifes.locadora.model.PeriodoRelatorio;

public class ValidacaoRelatorioService {

    public void validarPeriodo(PeriodoRelatorio periodo) {
        if (periodo == null) {
            throw new IllegalArgumentException("Periodo deve ser informado.");
        }

        validarMes(periodo.getMesInicial(), "Mes inicial");
        validarMes(periodo.getMesFinal(), "Mes final");
        validarAno(periodo.getAnoInicial(), "Ano inicial");
        validarAno(periodo.getAnoFinal(), "Ano final");

        int inicio = periodo.getAnoInicial() * 100 + periodo.getMesInicial();
        int fim = periodo.getAnoFinal() * 100 + periodo.getMesFinal();
        if (fim < inicio) {
            throw new IllegalArgumentException("Periodo final nao pode ser anterior ao periodo inicial.");
        }
    }

    public Integer validarCodigoCliente(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("Codigo do cliente deve ser informado.");
        }

        try {
            int valor = Integer.parseInt(codigo.trim());
            if (valor <= 0) {
                throw new IllegalArgumentException("Codigo do cliente deve ser maior que zero.");
            }
            return valor;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Codigo do cliente deve ser um numero inteiro.");
        }
    }

    private void validarMes(Integer mes, String campo) {
        if (mes == null || mes < 1 || mes > 12) {
            throw new IllegalArgumentException(campo + " deve estar entre 1 e 12.");
        }
    }

    private void validarAno(Integer ano, String campo) {
        if (ano == null || ano <= 1900) {
            throw new IllegalArgumentException(campo + " deve ser maior que 1900.");
        }
    }
}

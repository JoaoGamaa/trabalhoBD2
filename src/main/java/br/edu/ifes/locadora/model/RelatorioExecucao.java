package br.edu.ifes.locadora.model;

import java.time.LocalDateTime;

public class RelatorioExecucao {

    private RelatorioTipo tipo;
    private LocalDateTime dataHora;
    private String parametrosResumo;
    private String mensagem;

    public RelatorioExecucao() {
    }

    public RelatorioExecucao(RelatorioTipo tipo, LocalDateTime dataHora, String parametrosResumo, String mensagem) {
        this.tipo = tipo;
        this.dataHora = dataHora;
        this.parametrosResumo = parametrosResumo;
        this.mensagem = mensagem;
    }

    public RelatorioTipo getTipo() {
        return tipo;
    }

    public void setTipo(RelatorioTipo tipo) {
        this.tipo = tipo;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getParametrosResumo() {
        return parametrosResumo;
    }

    public void setParametrosResumo(String parametrosResumo) {
        this.parametrosResumo = parametrosResumo;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
}

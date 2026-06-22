package br.edu.ifes.locadora.model;

public class PeriodoRelatorio {

    private Integer mesInicial;
    private Integer anoInicial;
    private Integer mesFinal;
    private Integer anoFinal;

    public PeriodoRelatorio() {
    }

    public PeriodoRelatorio(Integer mesInicial, Integer anoInicial, Integer mesFinal, Integer anoFinal) {
        this.mesInicial = mesInicial;
        this.anoInicial = anoInicial;
        this.mesFinal = mesFinal;
        this.anoFinal = anoFinal;
    }

    public Integer getMesInicial() {
        return mesInicial;
    }

    public void setMesInicial(Integer mesInicial) {
        this.mesInicial = mesInicial;
    }

    public Integer getAnoInicial() {
        return anoInicial;
    }

    public void setAnoInicial(Integer anoInicial) {
        this.anoInicial = anoInicial;
    }

    public Integer getMesFinal() {
        return mesFinal;
    }

    public void setMesFinal(Integer mesFinal) {
        this.mesFinal = mesFinal;
    }

    public Integer getAnoFinal() {
        return anoFinal;
    }

    public void setAnoFinal(Integer anoFinal) {
        this.anoFinal = anoFinal;
    }
}

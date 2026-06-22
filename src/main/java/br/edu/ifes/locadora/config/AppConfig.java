package br.edu.ifes.locadora.config;

public class AppConfig {

    private static AppConfig instance;

    private final String nomeAplicacao;
    private final String versao;
    private final String instituicao;

    private AppConfig() {
        // Singleton: centraliza configuracoes gerais da aplicacao.
        this.nomeAplicacao = "Sistema de Relatorios - Locadora";
        this.versao = "1.0.0";
        this.instituicao = "Instituto Federal do Espirito Santo";
    }

    public static synchronized AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    public String getNomeAplicacao() {
        return nomeAplicacao;
    }

    public String getVersao() {
        return versao;
    }

    public String getInstituicao() {
        return instituicao;
    }
}

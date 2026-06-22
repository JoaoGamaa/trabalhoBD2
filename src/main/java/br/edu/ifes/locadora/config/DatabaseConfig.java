package br.edu.ifes.locadora.config;

public final class DatabaseConfig {

    public static final String HOST = lerConfiguracao("LOCADORA_DB_HOST", "localhost");
    public static final int PORTA = Integer.parseInt(lerConfiguracao("LOCADORA_DB_PORTA", "5432"));
    public static final String DATABASE = lerConfiguracao("LOCADORA_DB_NOME", "loc004");
    public static final String USUARIO = lerConfiguracao("LOCADORA_DB_USUARIO", "postgres");
    public static final String SENHA = lerConfiguracao("LOCADORA_DB_SENHA", "1911");

    private DatabaseConfig() {
    }

    public static String getJdbcUrl() {
        return "jdbc:postgresql://" + HOST + ":" + PORTA + "/" + DATABASE;
    }

    private static String lerConfiguracao(String nome, String valorPadrao) {
        String valor = System.getenv(nome);
        if (valor == null || valor.trim().isEmpty()) {
            return valorPadrao;
        }
        return valor.trim();
    }
}

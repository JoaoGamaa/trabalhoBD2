package br.edu.ifes.locadora.database;

import br.edu.ifes.locadora.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    private static ConnectionFactory instance;

    private ConnectionFactory() {
        // Singleton: futuramente evita espalhar criacao de conexao JDBC pelo sistema.
    }

    public static synchronized ConnectionFactory getInstance() {
        if (instance == null) {
            instance = new ConnectionFactory();
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(
                    DatabaseConfig.getJdbcUrl(),
                    DatabaseConfig.USUARIO,
                    DatabaseConfig.SENHA
            );
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver PostgreSQL nao encontrado. Verifique a dependencia no pom.xml.", e);
        } catch (SQLException e) {
            throw new SQLException("Erro ao conectar ao banco loc004. Verifique se o PostgreSQL esta ativo, usuario e senha.", e);
        }
    }
}

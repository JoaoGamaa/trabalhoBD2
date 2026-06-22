# Sistema de Relatorios - Locadora

Aplicacao Java Swing para o 2o Trabalho de Banco de Dados I, integrada com PostgreSQL/JDBC e JasperReports.

A aplicacao abre uma tela Swing com quatro relatorios. Ao clicar em "Gerar Relatorio", ela carrega o arquivo `.jrxml`, compila pelo JasperReports, preenche com dados do banco `loc004` e exibe no `JasperViewer`.

## Como executar

Dentro da pasta do projeto:

```bash
cd C:\Users\joaoh\Documents\Faculdade\locadora-swing
mvn clean compile exec:java
```

No Windows, tambem pode usar:

```bat
executar-limpo.bat
```

## Relatorios integrados

- Fitas locadas e nao devolvidas.
- Valor a receber.
- Valor arrecadado por periodo.
- Valor arrecadado por cliente.

Os arquivos `.jrxml` exportados do Jaspersoft Studio ficam em:

```text
src/main/resources/relatorios/
  relatorio_fitas_nao_devolvidas.jrxml
  relatorio_valor_a_receber.jrxml
  relatorio_valor_arrecadado_periodo.jrxml
  relatorio_valor_arrecadado_cliente.jrxml
```

O sistema esta carregando os arquivos `.jrxml` diretamente. Se preferir, depois voce pode compilar no Jaspersoft Studio e trocar para arquivos `.jasper`.

## Estrutura de camadas

- `view`: telas Swing e dialogs. A interface chama a camada `service`.
- `service`: validacoes e execucao dos relatorios via JasperReports.
- `model`: enum e objetos simples usados pelos relatorios.
- `database`: `ConnectionFactory` Singleton, responsavel por abrir conexao JDBC.
- `config`: configuracoes gerais e dados de conexao com o banco.
- `util`: mensagens e formatacao simples.

## Onde mexer no JasperReports

Arquivo principal:

`src/main/java/br/edu/ifes/locadora/service/JasperRelatorioService.java`

Esse service faz:

- carrega o arquivo `.jrxml` em `src/main/resources/relatorios`
- monta os parametros dos relatorios
- compila o relatorio com `JasperCompileManager.compileReport(...)`
- preenche com `JasperFillManager.fillReport(...)`
- exibe com `JasperViewer.viewReport(...)`

Parametros usados nos relatorios:

- `relatorio_valor_arrecadado_periodo.jrxml`: `data_inicio`, `data_fim`
- `relatorio_valor_arrecadado_cliente.jrxml`: `cod_cliente`

As dependencias do JasperReports ja estao no `pom.xml`. A versao configurada e `7.0.6`, alinhada aos arquivos gerados pelo seu Jaspersoft Studio. Tambem foi incluida a dependencia `jasperreports-jdt`, usada para compilar expressoes Java dos `.jrxml` em tempo de execucao.

## Onde mexer no JDBC

Arquivo:

`src/main/java/br/edu/ifes/locadora/database/ConnectionFactory.java`

O metodo `getConnection()` usa:

```java
DriverManager.getConnection(DatabaseConfig.getJdbcUrl(), DatabaseConfig.USUARIO, DatabaseConfig.SENHA)
```

As configuracoes ficam em:

`src/main/java/br/edu/ifes/locadora/config/DatabaseConfig.java`

Valores atuais:

- host: `localhost`
- porta: `5432`
- database: `loc004`
- usuario: `postgres`
- senha: `1911`

Voce tambem pode sobrescrever esses valores por variaveis de ambiente:

- `LOCADORA_DB_HOST`
- `LOCADORA_DB_PORTA`
- `LOCADORA_DB_NOME`
- `LOCADORA_DB_USUARIO`
- `LOCADORA_DB_SENHA`

Se der erro de conexao, confira se o PostgreSQL esta aberto, se o banco `loc004` existe e se a senha do `DatabaseConfig.java` esta igual a senha do seu PostgreSQL.

## Nomes reais considerados do banco loc004

Antes da alteracao, foram analisados o projeto, o DER enviado e os relatorios `.jrxml`. Os nomes reais usados sao:

- `cliente.cod_cliente`
- `cliente.nom_cliente`
- `cliente.cod_cliente_titular`
- `fita.cod_fita`
- `fita.cod_filme`
- `fita.sit_fita`
- `fita.dat_aquisicao`
- `filme.cod_filme`
- `filme.nom_filme`
- `locacao.cod_locacao`
- `locacao.cod_cliente`
- `locacao.cod_fita`
- `locacao.dat_locacao`
- `locacao.dat_prevista_devolucao`
- `locacao.dat_devolucao`
- `locacao.val_locacao`

Caso o banco real entregue pelo professor tenha alguma diferenca, ajuste as queries dentro dos arquivos `.jrxml` no Jaspersoft Studio.

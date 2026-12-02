# Aplicação — Sistema do Zoológico (BAN)

Aplicação em Java (console) que acessa o banco PostgreSQL usando **JDBC puro** (sem frameworks).

## Estrutura

```
aplicacao/
├── sql/
│   ├── criar_tabelas.sql   -> cria as 5 tabelas usadas pelo software
│   └── dados_exemplo.sql   -> dados de exemplo para testar
├── lib/
│   └── postgresql-42.6.0.jar  -> driver JDBC do PostgreSQL
└── src/
    ├── Principal.java          -> menu principal
    ├── Conexao.java            -> conexão com o banco (alterar usuário/senha aqui)
    ├── Entrada.java            -> leitura de dados do teclado
    ├── ConsultasController.java -> consulta com junção e consulta com subconsulta
    └── <Tabela>Bean / <Tabela>Model / <Tabela>Controller  (um trio para cada tabela)
```

Para cada tabela existe:
- **Bean**: guarda os dados de uma linha da tabela;
- **Model**: executa os comandos SQL (INSERT, DELETE e SELECT);
- **Controller**: lê os dados do usuário e chama o Model.

Tabelas usadas (5, todas relacionadas):
- `recinto`
- `funcionario`
- `responsabilidade_recinto` -> liga funcionário e recinto (N:N)
- `especie`
- `animal` -> referencia `especie` e `recinto`

## Funcionalidades (menu)

1. Inserir (em qualquer uma das 5 tabelas)
2. Remover (em qualquer uma das 5 tabelas)
3. Listar todos (de qualquer uma das 5 tabelas)
4. Consulta com **junção**: animais e suas espécies (`animal JOIN especie`)
5. Consulta com **subconsulta + agregação**: funcionários com salário acima da média
   (`WHERE salario > (SELECT AVG(salario) FROM funcionario)`)

## Como executar

1. Criar o banco no PostgreSQL (pelo pgAdmin ou psql):
   ```sql
   CREATE DATABASE zoologico;
   ```
2. Dentro do banco `zoologico`, executar `sql/criar_tabelas.sql` e depois `sql/dados_exemplo.sql`.
3. Conferir usuário e senha do PostgreSQL em `src/Conexao.java`.
4. Compilar e executar (dentro da pasta `aplicacao`):

   **Windows**
   ```
   javac -encoding UTF-8 -cp lib\postgresql-42.6.0.jar -d bin src\*.java
   java -cp "bin;lib\postgresql-42.6.0.jar" Principal
   ```
   **Linux / Mac**
   ```
   javac -encoding UTF-8 -cp lib/postgresql-42.6.0.jar -d bin src/*.java
   java -cp "bin:lib/postgresql-42.6.0.jar" Principal
   ```

   Se os acentos aparecerem errados no terminal do Windows, rode `chcp 65001` antes.

   Também dá para abrir no NetBeans: criar um projeto Java, copiar os arquivos de `src`
   para o pacote padrão e adicionar o `.jar` da pasta `lib` em *Libraries*.

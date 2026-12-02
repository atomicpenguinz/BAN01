import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe responsável por abrir e fechar a conexão com o PostgreSQL.
 * Baseada no exemplo da professora.
 * >>> Altere usuário, senha e nome do banco conforme a sua máquina. <<<
 */
public class Conexao {
    private Connection con;

    public Conexao() {
        String driver = "org.postgresql.Driver";
        String user = "postgres";
        String senha = "udesc";
        String url = "jdbc:postgresql://localhost:5432/zoologico";

        try {
            Class.forName(driver);
            this.con = DriverManager.getConnection(url, user, senha);
        } catch (ClassNotFoundException ex) {
            System.out.println("Driver do PostgreSQL não encontrado: " + ex.getMessage());
            System.exit(1);
        } catch (SQLException ex) {
            System.out.println("Erro ao conectar no banco: " + ex.getMessage());
            System.exit(1);
        }
    }

    public Connection getConnection() {
        return con;
    }

    public void closeConnection() {
        try {
            this.con.close();
        } catch (SQLException ex) {
            System.out.println("Erro ao fechar a conexão: " + ex.getMessage());
        }
    }
}

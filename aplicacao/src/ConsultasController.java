import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Consultas especiais pedidas no enunciado.
 */
public class ConsultasController {

    /**
     * Consulta com JUNÇÃO entre duas tabelas (animal e especie):
     * mostra cada animal junto com o nome popular e científico da sua espécie.
     */
    public void animaisComEspecie(Connection con) throws SQLException {
        String sql = "SELECT a.id_animal, a.nomeProprio, e.nomePopular, e.nomeCientifico, a.id_recinto "
                   + "FROM animal a "
                   + "JOIN especie e ON a.id_especie = e.id_especie "
                   + "ORDER BY a.id_animal";

        Statement st = con.createStatement();
        ResultSet result = st.executeQuery(sql);
        System.out.println("--- Animais e suas espécies ---");
        while (result.next()) {
            String nome = result.getString("nomeProprio");
            if (nome == null) {
                nome = "(sem nome)";
            }
            System.out.println("Animal " + result.getInt("id_animal") + ": " + nome
                    + " | espécie: " + result.getString("nomePopular")
                    + " (" + result.getString("nomeCientifico") + ")"
                    + " | recinto: " + result.getInt("id_recinto"));
        }
        st.close();
    }

    /**
     * Consulta com SUBCONSULTA e FUNÇÃO DE AGREGAÇÃO (AVG):
     * mostra os funcionários que ganham mais do que a média salarial do zoológico.
     */
    public void funcionariosAcimaDaMedia(Connection con) throws SQLException {
        Statement st = con.createStatement();

        // Só para mostrar ao usuário qual é a média
        ResultSet media = st.executeQuery("SELECT AVG(salario) FROM funcionario");
        if (media.next()) {
            System.out.printf("Média salarial: R$ %.2f%n", media.getDouble(1));
        }

        String sql = "SELECT nome, funcao, salario "
                   + "FROM funcionario "
                   + "WHERE salario > (SELECT AVG(salario) FROM funcionario) "
                   + "ORDER BY salario DESC";

        ResultSet result = st.executeQuery(sql);
        System.out.println("--- Funcionários com salário acima da média ---");
        while (result.next()) {
            System.out.printf("%s (%s) - R$ %.2f%n", result.getString("nome"),
                    result.getString("funcao"), result.getDouble("salario"));
        }
        st.close();
    }
}

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 * Comandos SQL da tabela funcionario.
 */
public class FuncionarioModel {

    public static void create(FuncionarioBean f, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement(
                "INSERT INTO funcionario (id_funcionario, cpf, nome, funcao, salario, telefone) VALUES (?,?,?,?,?,?)");
        st.setInt(1, f.getIdFuncionario());
        st.setString(2, f.getCpf());
        st.setString(3, f.getNome());
        st.setString(4, f.getFuncao());
        st.setDouble(5, f.getSalario());
        st.setString(6, f.getTelefone());
        st.execute();
        st.close();
    }

    public static int remove(int idFuncionario, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement("DELETE FROM funcionario WHERE id_funcionario = ?");
        st.setInt(1, idFuncionario);
        int linhas = st.executeUpdate();
        st.close();
        return linhas;
    }

    public static ArrayList<FuncionarioBean> listAll(Connection con) throws SQLException {
        ArrayList<FuncionarioBean> lista = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet result = st.executeQuery(
                "SELECT id_funcionario, cpf, nome, funcao, salario, telefone FROM funcionario ORDER BY id_funcionario");
        while (result.next()) {
            lista.add(new FuncionarioBean(result.getInt(1), result.getString(2), result.getString(3),
                    result.getString(4), result.getDouble(5), result.getString(6)));
        }
        st.close();
        return lista;
    }
}

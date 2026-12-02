import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 * Comandos SQL da tabela responsabilidade_recinto.
 * A chave primária é composta (id_pessoa, id_recinto).
 */
public class ResponsabilidadeRecintoModel {

    public static void create(ResponsabilidadeRecintoBean r, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement(
                "INSERT INTO responsabilidade_recinto (id_pessoa, id_recinto) VALUES (?,?)");
        st.setInt(1, r.getIdPessoa());
        st.setInt(2, r.getIdRecinto());
        st.execute();
        st.close();
    }

    public static int remove(int idPessoa, int idRecinto, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement(
                "DELETE FROM responsabilidade_recinto WHERE id_pessoa = ? AND id_recinto = ?");
        st.setInt(1, idPessoa);
        st.setInt(2, idRecinto);
        int linhas = st.executeUpdate();
        st.close();
        return linhas;
    }

    public static ArrayList<ResponsabilidadeRecintoBean> listAll(Connection con) throws SQLException {
        ArrayList<ResponsabilidadeRecintoBean> lista = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet result = st.executeQuery(
                "SELECT id_pessoa, id_recinto FROM responsabilidade_recinto ORDER BY id_pessoa, id_recinto");
        while (result.next()) {
            lista.add(new ResponsabilidadeRecintoBean(result.getInt(1), result.getInt(2)));
        }
        st.close();
        return lista;
    }
}

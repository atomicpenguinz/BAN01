import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 * Comandos SQL da tabela especie.
 */
public class EspecieModel {

    public static void create(EspecieBean e, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement(
                "INSERT INTO especie (id_especie, nomeCientifico, expectativaVida, habitatNatural, nomePopular) VALUES (?,?,?,?,?)");
        st.setInt(1, e.getIdEspecie());
        st.setString(2, e.getNomeCientifico());
        st.setInt(3, e.getExpectativaVida());
        st.setString(4, e.getHabitatNatural());
        st.setString(5, e.getNomePopular());
        st.execute();
        st.close();
    }

    public static int remove(int idEspecie, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement("DELETE FROM especie WHERE id_especie = ?");
        st.setInt(1, idEspecie);
        int linhas = st.executeUpdate();
        st.close();
        return linhas;
    }

    public static ArrayList<EspecieBean> listAll(Connection con) throws SQLException {
        ArrayList<EspecieBean> lista = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet result = st.executeQuery(
                "SELECT id_especie, nomeCientifico, expectativaVida, habitatNatural, nomePopular FROM especie ORDER BY id_especie");
        while (result.next()) {
            lista.add(new EspecieBean(result.getInt(1), result.getString(2), result.getInt(3),
                    result.getString(4), result.getString(5)));
        }
        st.close();
        return lista;
    }
}

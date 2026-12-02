import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 * Comandos SQL da tabela recinto.
 */
public class RecintoModel {

    public static void create(RecintoBean r, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement(
                "INSERT INTO recinto (id_recinto, localizacao, capacidade) VALUES (?,?,?)");
        st.setInt(1, r.getIdRecinto());
        st.setString(2, r.getLocalizacao());
        st.setInt(3, r.getCapacidade());
        st.execute();
        st.close();
    }

    // Retorna quantas linhas foram removidas (0 = não encontrou)
    public static int remove(int idRecinto, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement("DELETE FROM recinto WHERE id_recinto = ?");
        st.setInt(1, idRecinto);
        int linhas = st.executeUpdate();
        st.close();
        return linhas;
    }

    public static ArrayList<RecintoBean> listAll(Connection con) throws SQLException {
        ArrayList<RecintoBean> lista = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet result = st.executeQuery(
                "SELECT id_recinto, localizacao, capacidade FROM recinto ORDER BY id_recinto");
        while (result.next()) {
            lista.add(new RecintoBean(result.getInt(1), result.getString(2), result.getInt(3)));
        }
        st.close();
        return lista;
    }
}

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 * Comandos SQL da tabela animal.
 */
public class AnimalModel {

    public static void create(AnimalBean a, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement(
                "INSERT INTO animal (id_animal, dataNascimento, nomeProprio, id_especie, dataEntradaRecinto, id_recinto) "
                + "VALUES (?,?,?,?,?,?)");
        st.setInt(1, a.getIdAnimal());
        st.setDate(2, a.getDataNascimento());
        st.setString(3, a.getNomeProprio()); // se for null, grava NULL no banco
        st.setInt(4, a.getIdEspecie());
        st.setDate(5, a.getDataEntradaRecinto());
        st.setInt(6, a.getIdRecinto());
        st.execute();
        st.close();
    }

    public static int remove(int idAnimal, Connection con) throws SQLException {
        PreparedStatement st = con.prepareStatement("DELETE FROM animal WHERE id_animal = ?");
        st.setInt(1, idAnimal);
        int linhas = st.executeUpdate();
        st.close();
        return linhas;
    }

    public static ArrayList<AnimalBean> listAll(Connection con) throws SQLException {
        ArrayList<AnimalBean> lista = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet result = st.executeQuery(
                "SELECT id_animal, dataNascimento, nomeProprio, id_especie, dataEntradaRecinto, id_recinto "
                + "FROM animal ORDER BY id_animal");
        while (result.next()) {
            lista.add(new AnimalBean(result.getInt(1), result.getDate(2), result.getString(3),
                    result.getInt(4), result.getDate(5), result.getInt(6)));
        }
        st.close();
        return lista;
    }
}

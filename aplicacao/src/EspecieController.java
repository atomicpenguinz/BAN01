import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

public class EspecieController {

    public void createEspecie(Connection con) throws SQLException {
        System.out.println("Insira os dados da nova Espécie:");
        int id = Entrada.lerInt("id_especie: ");
        String nomeCientifico = Entrada.lerTexto("nome científico: ");
        int expectativa = Entrada.lerInt("expectativa de vida (anos): ");
        String habitat = Entrada.lerTexto("habitat natural: ");
        String nomePopular = Entrada.lerTexto("nome popular: ");

        EspecieBean e = new EspecieBean(id, nomeCientifico, expectativa, habitat, nomePopular);
        EspecieModel.create(e, con);
        System.out.println("Espécie inserida com sucesso!");
    }

    public void removerEspecie(Connection con) throws SQLException {
        int id = Entrada.lerInt("id_especie a remover: ");
        if (EspecieModel.remove(id, con) > 0) {
            System.out.println("Espécie removida com sucesso!");
        } else {
            System.out.println("Nenhuma espécie com esse id.");
        }
    }

    public void listarEspecies(Connection con) throws SQLException {
        ArrayList<EspecieBean> lista = EspecieModel.listAll(con);
        for (EspecieBean e : lista) {
            System.out.println(e);
        }
        System.out.println(lista.size() + " registro(s).");
    }
}

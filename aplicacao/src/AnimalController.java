import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;

public class AnimalController {

    public void createAnimal(Connection con) throws SQLException {
        System.out.println("Insira os dados do novo Animal:");
        int id = Entrada.lerInt("id_animal: ");
        Date nascimento = Entrada.lerData("data de nascimento (AAAA-MM-DD): ");
        String nome = Entrada.lerTextoOpcional("nome próprio (Enter para deixar sem nome): ");
        int idEspecie = Entrada.lerInt("id_especie: ");
        Date entrada = Entrada.lerData("data de entrada no recinto (AAAA-MM-DD): ");
        int idRecinto = Entrada.lerInt("id_recinto: ");

        AnimalBean a = new AnimalBean(id, nascimento, nome, idEspecie, entrada, idRecinto);
        AnimalModel.create(a, con);
        System.out.println("Animal inserido com sucesso!");
    }

    public void removerAnimal(Connection con) throws SQLException {
        int id = Entrada.lerInt("id_animal a remover: ");
        if (AnimalModel.remove(id, con) > 0) {
            System.out.println("Animal removido com sucesso!");
        } else {
            System.out.println("Nenhum animal com esse id.");
        }
    }

    public void listarAnimais(Connection con) throws SQLException {
        ArrayList<AnimalBean> lista = AnimalModel.listAll(con);
        for (AnimalBean a : lista) {
            System.out.println(a);
        }
        System.out.println(lista.size() + " registro(s).");
    }
}

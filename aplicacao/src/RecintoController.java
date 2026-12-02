import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Faz a "conversa" com o usuário (lê os dados e mostra as mensagens)
 * e chama o Model para executar no banco.
 */
public class RecintoController {

    public void createRecinto(Connection con) throws SQLException {
        System.out.println("Insira os dados do novo Recinto:");
        int id = Entrada.lerInt("id_recinto: ");
        String localizacao = Entrada.lerTexto("localização: ");
        int capacidade = Entrada.lerInt("capacidade: ");

        RecintoBean r = new RecintoBean(id, localizacao, capacidade);
        RecintoModel.create(r, con);
        System.out.println("Recinto inserido com sucesso!");
    }

    public void removerRecinto(Connection con) throws SQLException {
        int id = Entrada.lerInt("id_recinto a remover: ");
        if (RecintoModel.remove(id, con) > 0) {
            System.out.println("Recinto removido com sucesso!");
        } else {
            System.out.println("Nenhum recinto com esse id.");
        }
    }

    public void listarRecintos(Connection con) throws SQLException {
        ArrayList<RecintoBean> lista = RecintoModel.listAll(con);
        for (RecintoBean r : lista) {
            System.out.println(r);
        }
        System.out.println(lista.size() + " registro(s).");
    }
}

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

public class ResponsabilidadeRecintoController {

    public void createResponsabilidade(Connection con) throws SQLException {
        System.out.println("Informe qual funcionário será responsável por qual recinto:");
        int idPessoa = Entrada.lerInt("id_pessoa (id do funcionário): ");
        int idRecinto = Entrada.lerInt("id_recinto: ");

        ResponsabilidadeRecintoBean r = new ResponsabilidadeRecintoBean(idPessoa, idRecinto);
        ResponsabilidadeRecintoModel.create(r, con);
        System.out.println("Responsabilidade inserida com sucesso!");
    }

    public void removerResponsabilidade(Connection con) throws SQLException {
        int idPessoa = Entrada.lerInt("id_pessoa (id do funcionário): ");
        int idRecinto = Entrada.lerInt("id_recinto: ");
        if (ResponsabilidadeRecintoModel.remove(idPessoa, idRecinto, con) > 0) {
            System.out.println("Responsabilidade removida com sucesso!");
        } else {
            System.out.println("Esse funcionário não é responsável por esse recinto.");
        }
    }

    public void listarResponsabilidades(Connection con) throws SQLException {
        ArrayList<ResponsabilidadeRecintoBean> lista = ResponsabilidadeRecintoModel.listAll(con);
        for (ResponsabilidadeRecintoBean r : lista) {
            System.out.println(r);
        }
        System.out.println(lista.size() + " registro(s).");
    }
}

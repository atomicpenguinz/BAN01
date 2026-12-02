import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

public class FuncionarioController {

    public void createFuncionario(Connection con) throws SQLException {
        System.out.println("Insira os dados do novo Funcionário:");
        int id = Entrada.lerInt("id_funcionario: ");
        String cpf = Entrada.lerTexto("cpf (só números): ");
        String nome = Entrada.lerTexto("nome: ");
        String funcao = Entrada.lerTexto("função: ");
        double salario = Entrada.lerDouble("salário: ");
        String telefone = Entrada.lerTextoOpcional("telefone (Enter para deixar vazio): ");

        FuncionarioBean f = new FuncionarioBean(id, cpf, nome, funcao, salario, telefone);
        FuncionarioModel.create(f, con);
        System.out.println("Funcionário inserido com sucesso!");
    }

    public void removerFuncionario(Connection con) throws SQLException {
        int id = Entrada.lerInt("id_funcionario a remover: ");
        if (FuncionarioModel.remove(id, con) > 0) {
            System.out.println("Funcionário removido com sucesso!");
        } else {
            System.out.println("Nenhum funcionário com esse id.");
        }
    }

    public void listarFuncionarios(Connection con) throws SQLException {
        ArrayList<FuncionarioBean> lista = FuncionarioModel.listAll(con);
        for (FuncionarioBean f : lista) {
            System.out.println(f);
        }
        System.out.println(lista.size() + " registro(s).");
    }
}

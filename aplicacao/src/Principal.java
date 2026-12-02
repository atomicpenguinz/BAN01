import java.sql.Connection;
import java.sql.SQLException;

/**
 * Programa principal: mostra o menu e chama o Controller certo.
 * Sistema do Zoológico - Trabalho de BAN.
 */
public class Principal {

    public static void main(String[] args) throws SQLException {
        Conexao c = new Conexao();
        Connection con = c.getConnection();
        int op;

        do {
            op = menuPrincipal();
            try {
                switch (op) {
                    case 1: inserir(menuTabelas("inserir"), con);
                            break;
                    case 2: remover(menuTabelas("remover"), con);
                            break;
                    case 3: listar(menuTabelas("listar"), con);
                            break;
                    case 4: new ConsultasController().animaisComEspecie(con);
                            break;
                    case 5: new ConsultasController().funcionariosAcimaDaMedia(con);
                            break;
                }
            } catch (SQLException ex) {
                // Ex: chave repetida, chave estrangeira inexistente,
                // ou tentar remover algo que outra tabela ainda usa
                System.out.println("Erro no banco: " + ex.getMessage());
            }
        } while (op != 0);

        c.closeConnection();
        System.out.println("Até mais!");
    }

    private static int menuPrincipal() {
        System.out.println("");
        System.out.println("========= ZOOLÓGICO =========");
        System.out.println("1 - Inserir");
        System.out.println("2 - Remover");
        System.out.println("3 - Listar todos");
        System.out.println("4 - Consulta: animais e suas espécies (junção)");
        System.out.println("5 - Consulta: funcionários com salário acima da média (subconsulta + AVG)");
        System.out.println("0 - Sair");
        return Entrada.lerInt("Sua opção: ");
    }

    private static int menuTabelas(String acao) {
        System.out.println("");
        System.out.println("Em qual tabela deseja " + acao + "?");
        System.out.println("1 - Recinto");
        System.out.println("2 - Funcionário");
        System.out.println("3 - Responsabilidade por Recinto");
        System.out.println("4 - Espécie");
        System.out.println("5 - Animal");
        System.out.println("0 - Voltar");
        return Entrada.lerInt("Sua opção: ");
    }

    private static void inserir(int tabela, Connection con) throws SQLException {
        switch (tabela) {
            case 1: new RecintoController().createRecinto(con); break;
            case 2: new FuncionarioController().createFuncionario(con); break;
            case 3: new ResponsabilidadeRecintoController().createResponsabilidade(con); break;
            case 4: new EspecieController().createEspecie(con); break;
            case 5: new AnimalController().createAnimal(con); break;
        }
    }

    private static void remover(int tabela, Connection con) throws SQLException {
        switch (tabela) {
            case 1: new RecintoController().removerRecinto(con); break;
            case 2: new FuncionarioController().removerFuncionario(con); break;
            case 3: new ResponsabilidadeRecintoController().removerResponsabilidade(con); break;
            case 4: new EspecieController().removerEspecie(con); break;
            case 5: new AnimalController().removerAnimal(con); break;
        }
    }

    private static void listar(int tabela, Connection con) throws SQLException {
        switch (tabela) {
            case 1: new RecintoController().listarRecintos(con); break;
            case 2: new FuncionarioController().listarFuncionarios(con); break;
            case 3: new ResponsabilidadeRecintoController().listarResponsabilidades(con); break;
            case 4: new EspecieController().listarEspecies(con); break;
            case 5: new AnimalController().listarAnimais(con); break;
        }
    }
}

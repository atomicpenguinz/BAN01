/**
 * Representa uma linha da tabela funcionario.
 */
public class FuncionarioBean {
    private int idFuncionario;
    private String cpf;
    private String nome;
    private String funcao;
    private double salario;
    private String telefone;

    public FuncionarioBean(int idFuncionario, String cpf, String nome, String funcao, double salario, String telefone) {
        this.idFuncionario = idFuncionario;
        this.cpf = cpf;
        this.nome = nome;
        this.funcao = funcao;
        this.salario = salario;
        this.telefone = telefone;
    }

    public int getIdFuncionario() {
        return idFuncionario;
    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public String getFuncao() {
        return funcao;
    }

    public double getSalario() {
        return salario;
    }

    public String getTelefone() {
        return telefone;
    }

    public String toString() {
        return "id_funcionario: " + idFuncionario + " | nome: " + nome + " | cpf: " + cpf
                + " | função: " + funcao + " | salário: R$ " + salario + " | telefone: " + telefone;
    }
}

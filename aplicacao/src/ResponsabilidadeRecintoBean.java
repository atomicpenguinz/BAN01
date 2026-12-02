/**
 * Representa uma linha da tabela responsabilidade_recinto
 * (relacionamento N:N entre Funcionario e Recinto).
 */
public class ResponsabilidadeRecintoBean {
    private int idPessoa;
    private int idRecinto;

    public ResponsabilidadeRecintoBean(int idPessoa, int idRecinto) {
        this.idPessoa = idPessoa;
        this.idRecinto = idRecinto;
    }

    public int getIdPessoa() {
        return idPessoa;
    }

    public int getIdRecinto() {
        return idRecinto;
    }

    public String toString() {
        return "id_pessoa: " + idPessoa + " | id_recinto: " + idRecinto;
    }
}

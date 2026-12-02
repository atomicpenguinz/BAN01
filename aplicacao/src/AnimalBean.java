import java.sql.Date;

/**
 * Representa uma linha da tabela animal.
 */
public class AnimalBean {
    private int idAnimal;
    private Date dataNascimento;
    private String nomeProprio; // pode ser null (opcional)
    private int idEspecie;
    private Date dataEntradaRecinto;
    private int idRecinto;

    public AnimalBean(int idAnimal, Date dataNascimento, String nomeProprio, int idEspecie, Date dataEntradaRecinto, int idRecinto) {
        this.idAnimal = idAnimal;
        this.dataNascimento = dataNascimento;
        this.nomeProprio = nomeProprio;
        this.idEspecie = idEspecie;
        this.dataEntradaRecinto = dataEntradaRecinto;
        this.idRecinto = idRecinto;
    }

    public int getIdAnimal() {
        return idAnimal;
    }

    public Date getDataNascimento() {
        return dataNascimento;
    }

    public String getNomeProprio() {
        return nomeProprio;
    }

    public int getIdEspecie() {
        return idEspecie;
    }

    public Date getDataEntradaRecinto() {
        return dataEntradaRecinto;
    }

    public int getIdRecinto() {
        return idRecinto;
    }

    public String toString() {
        String nome = (nomeProprio == null) ? "(sem nome)" : nomeProprio;
        return "id_animal: " + idAnimal + " | nome: " + nome + " | nascimento: " + dataNascimento
                + " | id_especie: " + idEspecie + " | id_recinto: " + idRecinto
                + " | entrada no recinto: " + dataEntradaRecinto;
    }
}

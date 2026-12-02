/**
 * Representa uma linha da tabela recinto.
 */
public class RecintoBean {
    private int idRecinto;
    private String localizacao;
    private int capacidade;

    public RecintoBean(int idRecinto, String localizacao, int capacidade) {
        this.idRecinto = idRecinto;
        this.localizacao = localizacao;
        this.capacidade = capacidade;
    }

    public int getIdRecinto() {
        return idRecinto;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public String toString() {
        return "id_recinto: " + idRecinto + " | localização: " + localizacao + " | capacidade: " + capacidade;
    }
}

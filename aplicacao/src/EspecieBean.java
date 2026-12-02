/**
 * Representa uma linha da tabela especie.
 */
public class EspecieBean {
    private int idEspecie;
    private String nomeCientifico;
    private int expectativaVida;
    private String habitatNatural;
    private String nomePopular;

    public EspecieBean(int idEspecie, String nomeCientifico, int expectativaVida, String habitatNatural, String nomePopular) {
        this.idEspecie = idEspecie;
        this.nomeCientifico = nomeCientifico;
        this.expectativaVida = expectativaVida;
        this.habitatNatural = habitatNatural;
        this.nomePopular = nomePopular;
    }

    public int getIdEspecie() {
        return idEspecie;
    }

    public String getNomeCientifico() {
        return nomeCientifico;
    }

    public int getExpectativaVida() {
        return expectativaVida;
    }

    public String getHabitatNatural() {
        return habitatNatural;
    }

    public String getNomePopular() {
        return nomePopular;
    }

    public String toString() {
        return "id_especie: " + idEspecie + " | nome popular: " + nomePopular + " | nome científico: " + nomeCientifico
                + " | expectativa de vida: " + expectativaVida + " anos | habitat: " + habitatNatural;
    }
}

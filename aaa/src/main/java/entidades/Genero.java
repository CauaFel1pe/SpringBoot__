package entidades;

/**
 * Classe/Tipo Enumerado (Enum) para representar os possíveis gêneros.
 * O Enum é ideal para um conjunto fixo de constantes.
 */
public enum Genero {
    MASCULINO("M"),
    FEMININO("F"),
    NAO_BINARIO("NB"),
    NAO_INFORMADO("NI");

    private final String sigla;

    // Construtor do Enum
    Genero(String sigla) {
        this.sigla = sigla;
    }

    // Método para obter a sigla (ex: para salvar no banco de dados)
    public String getSigla() {
        return sigla;
    }
}

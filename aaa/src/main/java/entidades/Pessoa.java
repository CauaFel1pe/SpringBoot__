package entidades;

public class Pessoa {
    // ... outros atributos (nome, cpf, email)

    // NOVO ATRIBUTO: Usando o Enum Genero como tipo
    private Genero genero;

    /**
     * Construtor da classe Pessoa atualizado.
     */
    public Pessoa(String nome, String cpf, String email, Genero genero) {
        // ... inicialização dos atributos existentes
        this.genero = genero; // Inicializa o novo atributo
    }

    // NOVO GETTER
    public Genero getGenero() {
        return genero;
    }

    // NOVO SETTER
    public void setGenero(Genero genero) {
        this.genero = genero;
    }
}
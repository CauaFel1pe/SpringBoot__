package entidades;

// Aluno estende Pessoa para herdar atributos como nome e CPF
public class Aluno extends Pessoa {
    private String matricula;

    /**
     * Construtor da classe Aluno.
     * @param matricula O número de identificação do aluno na universidade.
     */
    public Aluno(String nome, String cpf, String email, String matricula) {
        super(nome, cpf, email); // Chama o construtor da superclasse Pessoa
        this.matricula = matricula;
    }

    // --- GETTERS E SETTERS ESPECÍFICOS DE ALUNO ---
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
}
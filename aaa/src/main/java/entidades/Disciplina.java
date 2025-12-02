package entidades;

public class Disciplina {
    private String codigo;
    private String nome;
    private int creditos;
    // ASSOCIAÇÃO: Toda disciplina tem um professor responsável.
    private Professor professorResponsavel;

    /**
     * Construtor da classe Disciplina.
     */
    public Disciplina(String codigo, String nome, int creditos, Professor professorResponsavel) {
        this.codigo = codigo;
        this.nome = nome;
        this.creditos = creditos;
        this.professorResponsavel = professorResponsavel;
    }

    // --- GETTERS E SETTERS ---
    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public int getCreditos() { return creditos; }
    public Professor getProfessorResponsavel() { return professorResponsavel; }

    public void setProfessorResponsavel(Professor professorResponsavel) {
        this.professorResponsavel = professorResponsavel;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    // ... outros getters/setters
}

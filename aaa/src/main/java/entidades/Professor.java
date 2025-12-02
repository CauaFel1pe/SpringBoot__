package entidades;

// Professor HERDA de Pessoa. Ele é uma Pessoa.

[Image of a simple inheritance diagram]

public class Professor extends Pessoa {
    private String areaAtuacao;
    private double salario;

    /**
     * Construtor da classe Professor.
     * Chama o construtor de Pessoa (super) para inicializar os atributos herdados.
     */
    public Professor(String nome, String cpf, String email, String areaAtuacao, double salario) {
        super(nome, cpf, email); // Chama o construtor de Pessoa
        this.areaAtuacao = areaAtuacao;
        this.salario = salario;
    }

    // --- GETTERS E SETTERS ESPECÍFICOS DE PROFESSOR ---
    public String getAreaAtuacao() {
        return areaAtuacao;
    }

    public void setAreaAtuacao(String areaAtuacao) {
        this.areaAtuacao = areaAtuacao;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}
package entidades;

import java.util.ArrayList;
import java.util.List;

public class Turma {
    private String codigoTurma;
    private int ano;
    private Disciplina disciplina; // Associação com Disciplina
    private Professor professor;   // Associação com Professor
    private List<Aluno> alunos;    // AGREGAÇÃO: Lista de Alunos na Turma

    /**
     * Construtor da classe Turma.
     */
    public Turma(String codigoTurma, int ano, Disciplina disciplina, Professor professor) {
        this.codigoTurma = codigoTurma;
        this.ano = ano;
        this.disciplina = disciplina;
        this.professor = professor;
        this.alunos = new ArrayList<>(); // Inicializa a lista de alunos vazia
    }

    // --- MÉTODOS DE MANIPULAÇÃO DA LISTA ---

    /** Adiciona um aluno à lista da turma. */
    public void adicionarAluno(Aluno aluno) {
        this.alunos.add(aluno);
    }

    /** Remove um aluno da lista da turma. */
    public void removerAluno(Aluno aluno) {
        this.alunos.remove(aluno);
    }

    // --- GETTERS E SETTERS ---
    public String getCodigoTurma() { return codigoTurma; }
    public int getAno() { return ano; }
    public Disciplina getDisciplina() { return disciplina; }
    public Professor getProfessor() { return professor; }
    public List<Aluno> getAlunos() { return alunos; }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }
    // ...
}

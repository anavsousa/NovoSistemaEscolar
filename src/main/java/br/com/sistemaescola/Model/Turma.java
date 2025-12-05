package br.com.sistemaescola.Model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe Turma - Instância específica de uma disciplina
 */
@Entity
@Table(name = "turmas")
public class Turma {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "numero_turma", unique = true, nullable = false)
    private String numeroTurma;
    
    @Column(name = "ano")
    private Integer ano;
    
    @Column(name = "vagas")
    private Integer vagas;
    
    @ManyToOne
    @JoinColumn(name = "professor_id")
    private Professor professor;
    
    @ManyToOne
    @JoinColumn(name = "disciplina_id")
    private Disciplina disciplina;
    
    @ManyToMany
    @JoinTable(
        name = "turma_alunos",
        joinColumns = @JoinColumn(name = "turma_id"),
        inverseJoinColumns = @JoinColumn(name = "aluno_id")
    )
    private List<Aluno> alunosMatriculados = new ArrayList<>();
    
    // Construtores
    public Turma() {
    }
    
    public Turma(String numeroTurma, Integer ano, Integer vagas) {
        this.numeroTurma = numeroTurma;
        this.ano = ano;
        this.vagas = vagas;
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNumeroTurma() {
        return numeroTurma;
    }
    
    public void setNumeroTurma(String numeroTurma) {
        this.numeroTurma = numeroTurma;
    }
    
    public Integer getAno() {
        return ano;
    }
    
    public void setAno(Integer ano) {
        this.ano = ano;
    }
    
    public Integer getVagas() {
        return vagas;
    }
    
    public void setVagas(Integer vagas) {
        this.vagas = vagas;
    }
    
    public Professor getProfessor() {
        return professor;
    }
    
    public void setProfessor(Professor professor) {
        this.professor = professor;
    }
    
    public void professorResponsavel(Professor professor) {
        this.professor = professor;
    }
    
    public Disciplina getDisciplina() {
        return disciplina;
    }
    
    public void setDisciplina(Disciplina disciplina) {
        this.disciplina = disciplina;
    }
    
    public List<Aluno> getAlunosMatriculados() {
        return alunosMatriculados;
    }
    
    public void setAlunosMatriculados(List<Aluno> alunosMatriculados) {
        this.alunosMatriculados = alunosMatriculados;
    }
    
    // Métodos de negócio
    public void getVagas(Aluno aluno) {
        // Implementação conforme diagrama
    }
    
    public void matricularAluno(Aluno aluno) {
        if (aluno != null && !alunosMatriculados.contains(aluno) && vagas > alunosMatriculados.size()) {
            alunosMatriculados.add(aluno);
        }
    }
    
    public boolean getAlunoMatriculados(Aluno aluno) {
        return alunosMatriculados != null && alunosMatriculados.contains(aluno);
    }
    
    public void desmatricularAluno(Aluno aluno) {
        if (aluno != null) {
            alunosMatriculados.remove(aluno);
        }
    }
    
    public void listaNomes() {
        // Implementação conforme diagrama
    }
}

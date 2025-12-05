package br.com.sistemaescola.Model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe InscricaoExame - Gerencia inscrições em exames
 */
@Entity
@Table(name = "inscricoes_exame")
public class InscricaoExame {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "horario_exame_graduacao")
    private Double horarioExameGraduacao;
    
    @Column(name = "local_exame")
    private String localExame;
    
    @Column(name = "salario_professor")
    private Double salarioProfessor;
    
    @ElementCollection
    @CollectionTable(name = "exame_disciplinas", joinColumns = @JoinColumn(name = "inscricao_id"))
    @Column(name = "disciplina")
    private List<String> disciplinasGraduacao = new ArrayList<>();
    
    @ManyToOne
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;
    
    // Construtores
    public InscricaoExame() {
    }
    
    public InscricaoExame(Double horarioExameGraduacao, String localExame, Double salarioProfessor) {
        this.horarioExameGraduacao = horarioExameGraduacao;
        this.localExame = localExame;
        this.salarioProfessor = salarioProfessor;
    }
    
    // Métodos de negócio
    public void avaliacaoDaResidencia(Disciplina disciplina, Double nota) {
        // Lógica de avaliação da residência
    }
    
    public void avaliacaoQualitativa(Disciplina disciplina, String criterio) {
        // Lógica de avaliação qualitativa
    }
    
    public void avaliacaoQuantitativa(Disciplina disciplina, Professor professor) {
        // Lógica de avaliação quantitativa
    }
    
    public void disciplinasGraduacao(String disciplina) {
        if (disciplina != null && !disciplinasGraduacao.contains(disciplina)) {
            disciplinasGraduacao.add(disciplina);
        }
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Double getHorarioExameGraduacao() {
        return horarioExameGraduacao;
    }
    
    public void setHorarioExameGraduacao(Double horarioExameGraduacao) {
        this.horarioExameGraduacao = horarioExameGraduacao;
    }
    
    public String getLocalExame() {
        return localExame;
    }
    
    public void setLocalExame(String localExame) {
        this.localExame = localExame;
    }
    
    public Double getSalarioProfessor() {
        return salarioProfessor;
    }
    
    public void setSalarioProfessor(Double salarioProfessor) {
        this.salarioProfessor = salarioProfessor;
    }
    
    public List<String> getDisciplinasGraduacao() {
        return disciplinasGraduacao;
    }
    
    public void setDisciplinasGraduacao(List<String> disciplinasGraduacao) {
        this.disciplinasGraduacao = disciplinasGraduacao;
    }
    
    public Aluno getAluno() {
        return aluno;
    }
    
    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }
}

package br.com.sistemaescola.Model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe Docente - Qualificação docente
 */
@Entity
@Table(name = "docentes")
public class Docente {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "tit_docente_graduacao")
    private String titDocenteGraduacao;
    
    @Column(name = "salario_professor")
    private Double salarioProfessor;
    
    @ElementCollection
    @CollectionTable(name = "docente_disciplinas", joinColumns = @JoinColumn(name = "docente_id"))
    @Column(name = "disciplina")
    private List<String> disciplinasGraduacao = new ArrayList<>();
    
    @OneToOne
    @JoinColumn(name = "professor_id")
    private Professor professor;
    
    // Construtores
    public Docente() {
    }
    
    public Docente(String titDocenteGraduacao, Double salarioProfessor) {
        this.titDocenteGraduacao = titDocenteGraduacao;
        this.salarioProfessor = salarioProfessor;
    }
    
    // Métodos de negócio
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
    
    public String getTitDocenteGraduacao() {
        return titDocenteGraduacao;
    }
    
    public void setTitDocenteGraduacao(String titDocenteGraduacao) {
        this.titDocenteGraduacao = titDocenteGraduacao;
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
    
    public Professor getProfessor() {
        return professor;
    }
    
    public void setProfessor(Professor professor) {
        this.professor = professor;
    }
}

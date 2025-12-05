package br.com.sistemaescola.Model;

import jakarta.persistence.*;

/**
 * Classe abstrata Avaliacao - Base para diferentes tipos de avaliação
 */
@Entity
@Table(name = "avaliacoes")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_avaliacao")
public abstract class Avaliacao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "peso")
    private Double peso;
    
    @Column(name = "nota")
    private Double nota;
    
    @ManyToOne
    @JoinColumn(name = "disciplina_id")
    private Disciplina disciplina;
    
    // Construtores
    public Avaliacao() {
    }
    
    public Avaliacao(Double peso, Double nota) {
        this.peso = peso;
        this.nota = nota;
    }
    
    // Métodos abstratos/comportamentais
    public abstract TipoDeAvaliacao avaliacaoDaResidencia(Disciplina disciplina, Double nota);
    
    public abstract void avaliacaoQualitativa(Disciplina disciplina, String criterio);
    
    public abstract void avaliacaoQuantitativa(Disciplina disciplina, Professor professor);
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Double getPeso() {
        return peso;
    }
    
    public void setPeso(Double peso) {
        this.peso = peso;
    }
    
    public Double getNota() {
        return nota;
    }
    
    public void setNota(Double nota) {
        this.nota = nota;
    }
    
    public Disciplina getDisciplina() {
        return disciplina;
    }
    
    public void setDisciplina(Disciplina disciplina) {
        this.disciplina = disciplina;
    }
}

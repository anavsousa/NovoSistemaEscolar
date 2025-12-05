package br.com.sistemaescola.Model;

import jakarta.persistence.*;

/**
 * Enum TipoDeAvaliacao - Tipos possíveis de avaliação
 */
@Entity
@DiscriminatorValue("TIPO_AVALIACAO")
public class TipoDeAvaliacao extends Avaliacao {
    
    public enum Tipo {
        TRABALHOESCRITO,
        TRABALHOORAL,
        PROVA_OBJETIVA,
        PROVA_SUBJETIVA,
        SEMINARIO
    }
    
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo")
    private Tipo tipo;
    
    @ManyToOne
    @JoinColumn(name = "turma_id")
    private Turma turma;
    
    @ManyToOne
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;
    
    @Column(name = "descricao")
    private String descricao;
    
    @Column(name = "data_avaliacao")
    private String dataAvaliacao;
    
    // Construtores
    public TipoDeAvaliacao() {
        super();
    }
    
    public TipoDeAvaliacao(Double peso, Double nota, Tipo tipo) {
        super(peso, nota);
        this.tipo = tipo;
    }
    
    public TipoDeAvaliacao(Double peso, Double nota, Tipo tipo, Turma turma, Aluno aluno, String descricao, String dataAvaliacao) {
        super(peso, nota);
        this.tipo = tipo;
        this.turma = turma;
        this.aluno = aluno;
        this.descricao = descricao;
        this.dataAvaliacao = dataAvaliacao;
    }
    
    // Implementação dos métodos abstratos
    @Override
    public TipoDeAvaliacao avaliacaoDaResidencia(Disciplina disciplina, Double nota) {
        setDisciplina(disciplina);
        setNota(nota);
        return this;
    }
    
    @Override
    public void avaliacaoQualitativa(Disciplina disciplina, String criterio) {
        setDisciplina(disciplina);
        // Lógica de avaliação qualitativa
    }
    
    @Override
    public void avaliacaoQuantitativa(Disciplina disciplina, Professor professor) {
        setDisciplina(disciplina);
        // Lógica de avaliação quantitativa
    }
    
    // Getters e Setters
    public Tipo getTipo() {
        return tipo;
    }
    
    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }
    
    public Turma getTurma() {
        return turma;
    }
    
    public void setTurma(Turma turma) {
        this.turma = turma;
    }
    
    public Aluno getAluno() {
        return aluno;
    }
    
    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDataAvaliacao() {
        return dataAvaliacao;
    }
    
    public void setDataAvaliacao(String dataAvaliacao) {
        this.dataAvaliacao = dataAvaliacao;
    }
}

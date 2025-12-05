package br.com.sistemaescola.Model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe Aluno - Representa os estudantes matriculados
 */
@Entity
@Table(name = "alunos")
@PrimaryKeyJoinColumn(name = "pessoa_id")
public class Aluno extends Pessoa {
    
    @Column(name = "matricula", unique = true, nullable = false)
    private String matricula;
    
    @Column(name = "ano_ingresso")
    private String anoIngresso;
    
    @Column(name = "serie")
    private String serie;
    
    @ElementCollection
    @CollectionTable(name = "aluno_disciplinas", joinColumns = @JoinColumn(name = "aluno_id"))
    @Column(name = "disciplina")
    private List<String> disciplinasMatriculadas = new ArrayList<>();
    
    @OneToOne(mappedBy = "aluno", cascade = CascadeType.ALL, orphanRemoval = true)
    private Boletim boletim;
    
    @OneToMany(mappedBy = "aluno", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Mensalidade> mensalidades = new ArrayList<>();
    
    // Construtores
    public Aluno() {
        super();
    }
    
    public Aluno(String nome, String cpf, String dataNascimento, Endereco endereco,
                 String ufrNascimento, String localnascimento, String matricula, 
                 String anoIngresso, String serie) {
        super(nome, cpf, dataNascimento, endereco, ufrNascimento, localnascimento);
        this.matricula = matricula;
        this.anoIngresso = anoIngresso;
        this.serie = serie;
    }
    
    // Getters e Setters
    public String getMatricula() {
        return matricula;
    }
    
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    
    public String getAnoIngresso() {
        return anoIngresso;
    }
    
    public void setAnoIngresso(String anoIngresso) {
        this.anoIngresso = anoIngresso;
    }
    
    public String getSerie() {
        return serie;
    }
    
    public void setSerie(String serie) {
        this.serie = serie;
    }
    
    public List<String> getDisciplinasMatriculadas() {
        return disciplinasMatriculadas;
    }
    
    public boolean setDisciplinasMatriculadas(String disciplina, String serie, String semestre) {
        if (disciplina != null && !disciplinasMatriculadas.contains(disciplina)) {
            disciplinasMatriculadas.add(disciplina);
            return true;
        }
        return false;
    }
    
    public String getFormacao() {
        return this.serie;
    }
    
    public void setFormacao(String formacao) {
        this.serie = formacao;
    }
    
    public Boletim getBoletim() {
        return boletim;
    }
    
    public void setBoletim(Boletim boletim) {
        this.boletim = boletim;
    }
    
    public List<Mensalidade> getMensalidades() {
        return mensalidades;
    }
    
    public void setMensalidades(List<Mensalidade> mensalidades) {
        this.mensalidades = mensalidades;
    }
}

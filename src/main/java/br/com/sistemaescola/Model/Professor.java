package br.com.sistemaescola.Model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe Professor - Representa os docentes
 */
@Entity
@Table(name = "professores")
@PrimaryKeyJoinColumn(name = "pessoa_id")
public class Professor extends Pessoa {
    
    @Column(name = "id_professor", unique = true)
    private String idProfessor;
    
    @Column(name = "formacao")
    private String formacao;
    
    @Column(name = "salario")
    private String salario;
    
    @Column(name = "disciplina_lecionada")
    private String disciplinaLecionada;
    
    @OneToMany(mappedBy = "professor", cascade = CascadeType.ALL)
    private List<Turma> turmas = new ArrayList<>();
    
    // Construtores
    public Professor() {
        super();
    }
    
    public Professor(String nome, String cpf, String dataNascimento, Endereco endereco,
                     String ufrNascimento, String localnascimento, String idProfessor, 
                     String formacao, String salario, String disciplinaLecionada) {
        super(nome, cpf, dataNascimento, endereco, ufrNascimento, localnascimento);
        this.idProfessor = idProfessor;
        this.formacao = formacao;
        this.salario = salario;
        this.disciplinaLecionada = disciplinaLecionada;
    }
    
    // Getters e Setters
    public String getIdProfessor() {
        return idProfessor;
    }
    
    public void setIdProfessor(String idProfessor) {
        this.idProfessor = idProfessor;
    }
    
    public String getFormacao() {
        return formacao;
    }
    
    public void setFormacao(String formacao) {
        this.formacao = formacao;
    }
    
    public String getSalario() {
        return salario;
    }
    
    public void setSalario(String salario) {
        this.salario = salario;
    }
    
    public String getDisciplinaLecionada() {
        return disciplinaLecionada;
    }
    
    public void setDisciplinaLecionada(String disciplinaLecionada) {
        this.disciplinaLecionada = disciplinaLecionada;
    }
    
    public List<Turma> getTurmas() {
        return turmas;
    }
    
    public void setTurmas(List<Turma> turmas) {
        this.turmas = turmas;
    }
}

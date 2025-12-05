package br.com.sistemaescola.Model;

import jakarta.persistence.*;

/**
 * Classe abstrata Pessoa - Base para Aluno, Professor e Funcionario
 */
@Entity
@Table(name = "pessoas")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Pessoa {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "nome", nullable = false)
    private String nome;
    
    @Column(name = "cpf", unique = true, nullable = false)
    private String cpf;
    
    @Column(name = "data_nascimento")
    private String dataNascimento;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "endereco_id")
    private Endereco endereco;
    
    @Column(name = "ufr_nascimento")
    private String ufrNascimento;
    
    @Column(name = "local_nascimento")
    private String localnascimento;
    
    // Construtores
    public Pessoa() {
    }
    
    public Pessoa(String nome, String cpf, String dataNascimento, Endereco endereco, 
                  String ufrNascimento, String localnascimento) {
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.endereco = endereco;
        this.ufrNascimento = ufrNascimento;
        this.localnascimento = localnascimento;
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getCpf() {
        return cpf;
    }
    
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    
    public String getDataNascimento() {
        return dataNascimento;
    }
    
    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
    
    public Endereco getEndereco() {
        return endereco;
    }
    
    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
    
    public String getLocalnascimento() {
        return localnascimento;
    }
    
    public void setLocalnascimento(String localnascimento) {
        this.localnascimento = localnascimento;
    }
    
    public String getUfrNascimento() {
        return ufrNascimento;
    }
    
    public void setUfrNascimento(String ufrNascimento) {
        this.ufrNascimento = ufrNascimento;
    }
}

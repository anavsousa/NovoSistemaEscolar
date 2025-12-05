package br.com.sistemaescola.Model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe Funcionario - Representa funcionários administrativos
 */
@Entity
@Table(name = "funcionarios")
@PrimaryKeyJoinColumn(name = "pessoa_id")
public class Funcionario extends Pessoa {
    
    @Column(name = "id_funcionario", unique = true)
    private String idFuncionario;
    
    @Column(name = "salario")
    private Double salario;
    
    @Column(name = "usuario", unique = true)
    private String usuario;
    
    @Column(name = "cargo")
    private String cargo;
    
    @Column(name = "senha")
    private String senha;
    
    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
        name = "funcionario_endereco",
        joinColumns = @JoinColumn(name = "funcionario_id"),
        inverseJoinColumns = @JoinColumn(name = "endereco_id")
    )
    private List<Endereco> funcionarioEndereco = new ArrayList<>();
    
    // Construtores
    public Funcionario() {
        super();
    }
    
    public Funcionario(String nome, String cpf, String dataNascimento, Endereco endereco,
                       String ufrNascimento, String localnascimento, String idFuncionario, 
                       Double salario, String usuario, String cargo, String senha) {
        super(nome, cpf, dataNascimento, endereco, ufrNascimento, localnascimento);
        this.idFuncionario = idFuncionario;
        this.salario = salario;
        this.usuario = usuario;
        this.cargo = cargo;
        this.senha = senha;
    }
    
    // Getters e Setters
    public String getIdFuncionario() {
        return idFuncionario;
    }
    
    public void setIdFuncionario(String idFuncionario) {
        this.idFuncionario = idFuncionario;
    }
    
    public Double getSalario() {
        return salario;
    }
    
    public void setSalario(Double salario) {
        this.salario = salario;
    }
    
    public String getUsuario() {
        return usuario;
    }
    
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
    
    public String getCargo() {
        return cargo;
    }
    
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    
    public String getSenha() {
        return senha;
    }
    
    public void setSenha(String senha) {
        this.senha = senha;
    }
    
    public List<Endereco> getFuncionarioEndereco() {
        return funcionarioEndereco;
    }
    
    public void setFuncionarioEndereco(List<Endereco> funcionarioEndereco) {
        this.funcionarioEndereco = funcionarioEndereco;
    }
    
    public String getFormacao() {
        return this.cargo;
    }
    
    public void setFormacao(String formacao) {
        this.cargo = formacao;
    }
}

package br.com.sistemaescola.Model;

import jakarta.persistence.*;

/**
 * Classe Endereco - Armazena informações de localização
 */
@Entity
@Table(name = "enderecos")
public class Endereco {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "pais")
    private Double pais;
    
    @Column(name = "uf")
    private Double uf;
    
    // Construtores
    public Endereco() {
    }
    
    public Endereco(Double pais, Double uf) {
        this.pais = pais;
        this.uf = uf;
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Double getPais() {
        return pais;
    }
    
    public void setPais(Double pais) {
        this.pais = pais;
    }
    
    public Double getUf() {
        return uf;
    }
    
    public void setUf(Double uf) {
        this.uf = uf;
    }
}

package br.com.sistemaescola.Model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe Boletim - Consolida notas do aluno
 */
@Entity
@Table(name = "boletins")
public class Boletim {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "data_emissao")
    private String dataDeEmissao;
    
    @OneToOne
    @JoinColumn(name = "aluno_id", unique = true)
    private Aluno aluno;
    
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "boletim_id")
    private List<Avaliacao> avaliacoes = new ArrayList<>();
    
    // Construtores
    public Boletim() {
    }
    
    public Boletim(String dataDeEmissao, Aluno aluno) {
        this.dataDeEmissao = dataDeEmissao;
        this.aluno = aluno;
    }
    
    // Métodos de negócio
    public void registrarNotasAvaliacoes(Avaliacao avaliacao) {
        if (avaliacao != null) {
            this.avaliacoes.add(avaliacao);
        }
    }
    
    public Double calcularNotaFinal() {
        if (avaliacoes.isEmpty()) {
            return 0.0;
        }
        
        double somaNotas = 0.0;
        double somaPesos = 0.0;
        
        for (Avaliacao av : avaliacoes) {
            if (av.getNota() != null && av.getPeso() != null) {
                somaNotas += av.getNota() * av.getPeso();
                somaPesos += av.getPeso();
            }
        }
        
        return somaPesos > 0 ? somaNotas / somaPesos : 0.0;
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getDataDeEmissao() {
        return dataDeEmissao;
    }
    
    public void setDataDeEmissao(String dataDeEmissao) {
        this.dataDeEmissao = dataDeEmissao;
    }
    
    public Aluno getAluno() {
        return aluno;
    }
    
    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }
    
    public List<Avaliacao> getAvaliacoes() {
        return avaliacoes;
    }
    
    public void setAvaliacoes(List<Avaliacao> avaliacoes) {
        this.avaliacoes = avaliacoes;
    }
}

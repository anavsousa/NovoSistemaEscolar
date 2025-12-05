package br.com.sistemaescola.Model;

import jakarta.persistence.*;

/**
 * Classe Mensalidade - Controla pagamentos mensais dos alunos
 */
@Entity
@Table(name = "mensalidades")
public class Mensalidade {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "valor")
    private Double valor;
    
    @Column(name = "desconto")
    private String desconto;
    
    @Column(name = "data_vencimento")
    private String dataVencimento;
    
    @Column(name = "pago")
    private Boolean pago = false;
    
    @ManyToOne
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;
    
    // Construtores
    public Mensalidade() {
    }
    
    public Mensalidade(Double valor, String desconto, String dataVencimento) {
        this.valor = valor;
        this.desconto = desconto;
        this.dataVencimento = dataVencimento;
    }
    
    // Métodos de negócio
    public void mensalidadeValor(Aluno aluno, Double valor, String dataVencimento) {
        this.aluno = aluno;
        this.valor = valor;
        this.dataVencimento = dataVencimento;
    }
    
    public void mensalidadeDesconto() {
        // Lógica para aplicar desconto
        if (this.desconto != null && !this.desconto.isEmpty()) {
            // Aplicar desconto percentual ou fixo
        }
    }
    
    public void getMensalidade() {
        // Retorna informações da mensalidade
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Double getValor() {
        return valor;
    }
    
    public void setValor(Double valor) {
        this.valor = valor;
    }
    
    public String getDesconto() {
        return desconto;
    }
    
    public void setDesconto(String desconto) {
        this.desconto = desconto;
    }
    
    public String getDataVencimento() {
        return dataVencimento;
    }
    
    public void setDataVencimento(String dataVencimento) {
        this.dataVencimento = dataVencimento;
    }
    
    public Boolean getPago() {
        return pago;
    }
    
    public void setPago(Boolean pago) {
        this.pago = pago;
    }
    
    public Aluno getAluno() {
        return aluno;
    }
    
    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }
}

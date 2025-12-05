package br.com.sistemaescola.Factory;

import br.com.sistemaescola.Model.*;

/**
 * Factory para criação de objetos Acadêmicos (Disciplina, Turma, Avaliação, etc)
 */
public class AcademicoFactory {
    
    /**
     * Cria uma Disciplina
     */
    public static Disciplina criarDisciplina(String nome, Integer codigoDisciplina) {
        return new Disciplina(nome, codigoDisciplina);
    }
    
    /**
     * Cria uma Turma
     */
    public static Turma criarTurma(String numeroTurma, Integer ano, Integer vagas) {
        return new Turma(numeroTurma, ano, vagas);
    }
    
    /**
     * Cria um Boletim
     */
    public static Boletim criarBoletim(String dataDeEmissao, Aluno aluno) {
        return new Boletim(dataDeEmissao, aluno);
    }
    
    /**
     * Cria uma Mensalidade
     */
    public static Mensalidade criarMensalidade(Double valor, String desconto, 
                                                String dataVencimento) {
        return new Mensalidade(valor, desconto, dataVencimento);
    }
    
    /**
     * Cria uma Mensalidade com Aluno associado
     */
    public static Mensalidade criarMensalidade(Double valor, String desconto, 
                                                String dataVencimento, Aluno aluno) {
        Mensalidade mensalidade = new Mensalidade(valor, desconto, dataVencimento);
        mensalidade.setAluno(aluno);
        return mensalidade;
    }
    
    /**
     * Cria um Docente
     */
    public static Docente criarDocente(String titDocenteGraduacao, Double salarioProfessor) {
        return new Docente(titDocenteGraduacao, salarioProfessor);
    }
    
    /**
     * Cria um Endereço
     */
    public static Endereco criarEndereco(Double pais, Double uf) {
        return new Endereco(pais, uf);
    }
    
    /**
     * Cria uma Avaliação do tipo especificado
     */
    public static TipoDeAvaliacao criarAvaliacao(Double peso, Double nota, 
                                                  TipoDeAvaliacao.Tipo tipo) {
        return new TipoDeAvaliacao(peso, nota, tipo);
    }
}

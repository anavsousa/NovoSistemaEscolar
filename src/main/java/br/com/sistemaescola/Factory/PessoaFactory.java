package br.com.sistemaescola.Factory;

import br.com.sistemaescola.Model.*;

/**
 * Factory para criação de objetos Pessoa (Aluno, Professor, Funcionario)
 */
public class PessoaFactory {
    
    /**
     * Cria um Aluno
     */
    public static Aluno criarAluno(String nome, String cpf, String dataNascimento, 
                                    Endereco endereco, String ufrNascimento, 
                                    String localnascimento, String matricula, 
                                    String anoIngresso, String serie) {
        return new Aluno(nome, cpf, dataNascimento, endereco, ufrNascimento, 
                        localnascimento, matricula, anoIngresso, serie);
    }
    
    /**
     * Cria um Professor
     */
    public static Professor criarProfessor(String nome, String cpf, String dataNascimento, 
                                           Endereco endereco, String ufrNascimento, 
                                           String localnascimento, String idProfessor, 
                                           String formacao, String salario, 
                                           String disciplinaLecionada) {
        return new Professor(nome, cpf, dataNascimento, endereco, ufrNascimento, 
                            localnascimento, idProfessor, formacao, salario, 
                            disciplinaLecionada);
    }
    
    /**
     * Cria um Funcionário
     */
    public static Funcionario criarFuncionario(String nome, String cpf, String dataNascimento, 
                                                Endereco endereco, String ufrNascimento, 
                                                String localnascimento, String idFuncionario, 
                                                Double salario, String usuario, String cargo, 
                                                String senha) {
        return new Funcionario(nome, cpf, dataNascimento, endereco, ufrNascimento, 
                              localnascimento, idFuncionario, salario, usuario, 
                              cargo, senha);
    }
}

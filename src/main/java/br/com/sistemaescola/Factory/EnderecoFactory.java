package br.com.sistemaescola.Factory;

import br.com.sistemaescola.Model.Endereco;

/**
 * Factory para criação de objetos Endereco
 */
public class EnderecoFactory {
    
    /**
     * Cria um Endereco
     */
    public static Endereco criarEndereco(double pais, double uf) {
        return new Endereco(pais, uf);
    }
}

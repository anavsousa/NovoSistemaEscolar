package br.com.sistemaescola.DAO;

import java.util.List;

/**
 * Interface DAO genérica - Define operações CRUD
 * @param <T> Tipo da entidade
 */
public interface DAO<T> {
    
    /**
     * Insere uma nova entidade no banco de dados
     */
    void inserir(T objeto);
    
    /**
     * Atualiza uma entidade existente
     */
    void atualizar(T objeto);
    
    /**
     * Deleta uma entidade do banco de dados
     */
    void deletar(T objeto);
    
    /**
     * Busca uma entidade por ID
     */
    T buscar(Long id);
    
    /**
     * Lista todas as entidades
     */
    List<T> listarTodos();
}

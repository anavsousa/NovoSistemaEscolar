package br.com.sistemaescola.DAO;

import br.com.sistemaescola.Model.TipoDeAvaliacao;
import br.com.sistemaescola.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;

/**
 * DAO para TipoDeAvaliacao
 */
public class AvaliacaoDAO implements DAO<TipoDeAvaliacao> {
    
    @Override
    public void inserir(TipoDeAvaliacao avaliacao) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(avaliacao);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
    
    @Override
    public void atualizar(TipoDeAvaliacao avaliacao) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(avaliacao);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
    
    @Override
    public void deletar(TipoDeAvaliacao avaliacao) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            TipoDeAvaliacao av = em.find(TipoDeAvaliacao.class, avaliacao.getId());
            if (av != null) {
                em.remove(av);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
    
    @Override
    public TipoDeAvaliacao buscar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(TipoDeAvaliacao.class, id);
        } finally {
            em.close();
        }
    }
    
    public TipoDeAvaliacao buscarPorId(Long id) {
        return buscar(id);
    }
    
    public List<TipoDeAvaliacao> buscarTodos() {
        return listarTodos();
    }
    
    public List<TipoDeAvaliacao> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<TipoDeAvaliacao> query = em.createQuery(
                "SELECT a FROM TipoDeAvaliacao a", TipoDeAvaliacao.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Busca avaliações por turma
     */
    public List<TipoDeAvaliacao> buscarPorTurma(Long turmaId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<TipoDeAvaliacao> query = em.createQuery(
                "SELECT a FROM TipoDeAvaliacao a WHERE a.turma.id = :turmaId", 
                TipoDeAvaliacao.class);
            query.setParameter("turmaId", turmaId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Busca avaliações por tipo
     */
    public List<TipoDeAvaliacao> buscarPorTipo(TipoDeAvaliacao.Tipo tipo) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<TipoDeAvaliacao> query = em.createQuery(
                "SELECT a FROM TipoDeAvaliacao a WHERE a.tipo = :tipo", 
                TipoDeAvaliacao.class);
            query.setParameter("tipo", tipo);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Retorna a instância singleton do AvaliacaoDAO
     */
    private static AvaliacaoDAO instance;

    public static synchronized AvaliacaoDAO getInstance() {
        if (instance == null) {
            instance = new AvaliacaoDAO();
        }
        return instance;
    }
}

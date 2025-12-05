package br.com.sistemaescola.DAO;

import br.com.sistemaescola.Model.Mensalidade;
import br.com.sistemaescola.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

/**
 * DAO para manipulação de Mensalidades no banco de dados
 */
public class MensalidadeDAO implements DAO<Mensalidade> {
    
    @Override
    public void inserir(Mensalidade mensalidade) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(mensalidade);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erro ao inserir mensalidade: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
    
    @Override
    public void atualizar(Mensalidade mensalidade) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(mensalidade);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erro ao atualizar mensalidade: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
    
    @Override
    public void deletar(Mensalidade mensalidade) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Mensalidade mensalidadeGerenciada = em.find(Mensalidade.class, mensalidade.getId());
            if (mensalidadeGerenciada != null) {
                em.remove(mensalidadeGerenciada);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erro ao deletar mensalidade: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
    
    @Override
    public Mensalidade buscar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Mensalidade.class, id);
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<Mensalidade> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Mensalidade> query = em.createQuery("SELECT m FROM Mensalidade m", Mensalidade.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Lista mensalidades de um aluno específico
     */
    public List<Mensalidade> listarPorAluno(Long alunoId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Mensalidade> query = em.createQuery(
                "SELECT m FROM Mensalidade m WHERE m.aluno.id = :alunoId", Mensalidade.class);
            query.setParameter("alunoId", alunoId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Alias para buscar
     */
    public Mensalidade buscarPorId(Long id) {
        return buscar(id);
    }
    
    /**
     * Alias para listarTodos
     */
    public List<Mensalidade> buscarTodos() {
        return listarTodos();
    }

    /**
     * Retorna a instância singleton do MensalidadeDAO
     */
    private static MensalidadeDAO instance;

    public static synchronized MensalidadeDAO getInstance() {
        if (instance == null) {
            instance = new MensalidadeDAO();
        }
        return instance;
    }
}

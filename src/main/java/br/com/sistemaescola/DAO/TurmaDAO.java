package br.com.sistemaescola.DAO;

import br.com.sistemaescola.Model.Turma;
import br.com.sistemaescola.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

/**
 * DAO para manipulação de Turmas no banco de dados
 */
public class TurmaDAO implements DAO<Turma> {
    
    @Override
    public void inserir(Turma turma) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(turma);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erro ao inserir turma: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
    
    @Override
    public void atualizar(Turma turma) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(turma);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erro ao atualizar turma: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
    
    @Override
    public void deletar(Turma turma) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Turma turmaGerenciada = em.find(Turma.class, turma.getId());
            if (turmaGerenciada != null) {
                em.remove(turmaGerenciada);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erro ao deletar turma: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
    
    @Override
    public Turma buscar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Turma.class, id);
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<Turma> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Turma> query = em.createQuery("SELECT t FROM Turma t", Turma.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Busca turma por código
     */
    public Turma buscarPorCodigo(String codigoTurma) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Turma> query = em.createQuery(
                "SELECT t FROM Turma t WHERE t.codigoTurma = :codigoTurma", Turma.class);
            query.setParameter("codigoTurma", codigoTurma);
            return query.getSingleResult();
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }
    
    /**
     * Alias para buscar
     */
    public Turma buscarPorId(Long id) {
        return buscar(id);
    }
    
    /**
     * Alias para listarTodos
     */
    public List<Turma> buscarTodos() {
        return listarTodos();
    }

    /**
     * Retorna a instância singleton do TurmaDAO
     */
    private static TurmaDAO instance;

    public static synchronized TurmaDAO getInstance() {
        if (instance == null) {
            instance = new TurmaDAO();
        }
        return instance;
    }
}

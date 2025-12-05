package br.com.sistemaescola.DAO;

import br.com.sistemaescola.Model.Disciplina;
import br.com.sistemaescola.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

/**
 * DAO para manipulação de Disciplinas no banco de dados
 */
public class DisciplinaDAO implements DAO<Disciplina> {
    
    @Override
    public void inserir(Disciplina disciplina) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(disciplina);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erro ao inserir disciplina: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
    
    @Override
    public void atualizar(Disciplina disciplina) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(disciplina);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erro ao atualizar disciplina: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
    
    @Override
    public void deletar(Disciplina disciplina) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Disciplina disciplinaGerenciada = em.find(Disciplina.class, disciplina.getId());
            if (disciplinaGerenciada != null) {
                em.remove(disciplinaGerenciada);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erro ao deletar disciplina: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
    
    @Override
    public Disciplina buscar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Disciplina.class, id);
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<Disciplina> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Disciplina> query = em.createQuery("SELECT d FROM Disciplina d", Disciplina.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Busca disciplina por código
     */
    public Disciplina buscarPorCodigo(Integer codigo) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Disciplina> query = em.createQuery(
                "SELECT d FROM Disciplina d WHERE d.codigoDisciplina = :codigo", Disciplina.class);
            query.setParameter("codigo", codigo);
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
    public Disciplina buscarPorId(Long id) {
        return buscar(id);
    }
    
    /**
     * Alias para listarTodos
     */
    public List<Disciplina> buscarTodos() {
        return listarTodos();
    }

    /**
     * Retorna a instância singleton do DisciplinaDAO
     */
    private static DisciplinaDAO instance;

    public static synchronized DisciplinaDAO getInstance() {
        if (instance == null) {
            instance = new DisciplinaDAO();
        }
        return instance;
    }
}

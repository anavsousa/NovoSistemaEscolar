package br.com.sistemaescola.DAO;

import br.com.sistemaescola.Model.Professor;
import br.com.sistemaescola.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

/**
 * DAO para manipulação de Professores no banco de dados
 */
public class ProfessorDAO implements DAO<Professor> {
    
    @Override
    public void inserir(Professor professor) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(professor);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erro ao inserir professor: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
    
    @Override
    public void atualizar(Professor professor) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(professor);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erro ao atualizar professor: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
    
    @Override
    public void deletar(Professor professor) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Professor professorGerenciado = em.find(Professor.class, professor.getId());
            if (professorGerenciado != null) {
                em.remove(professorGerenciado);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erro ao deletar professor: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
    
    @Override
    public Professor buscar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Professor.class, id);
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<Professor> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Professor> query = em.createQuery("SELECT p FROM Professor p", Professor.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Busca professor por ID do professor
     */
    public Professor buscarPorIdProfessor(String idProfessor) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Professor> query = em.createQuery(
                "SELECT p FROM Professor p WHERE p.idProfessor = :idProfessor", Professor.class);
            query.setParameter("idProfessor", idProfessor);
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
    public Professor buscarPorId(Long id) {
        return buscar(id);
    }
    
    /**
     * Alias para listarTodos
     */
    public List<Professor> buscarTodos() {
        return listarTodos();
    }

    /**
     * Retorna a instância singleton do ProfessorDAO
     */
    private static ProfessorDAO instance;

    public static synchronized ProfessorDAO getInstance() {
        if (instance == null) {
            instance = new ProfessorDAO();
        }
        return instance;
    }
}

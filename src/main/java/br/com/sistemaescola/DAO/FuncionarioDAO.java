package br.com.sistemaescola.DAO;

import br.com.sistemaescola.Model.Funcionario;
import br.com.sistemaescola.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

/**
 * DAO para manipulação de Funcionários no banco de dados
 */
public class FuncionarioDAO implements DAO<Funcionario> {
    
    @Override
    public void inserir(Funcionario funcionario) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(funcionario);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erro ao inserir funcionário: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
    
    @Override
    public void atualizar(Funcionario funcionario) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(funcionario);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erro ao atualizar funcionário: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
    
    @Override
    public void deletar(Funcionario funcionario) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Funcionario funcionarioGerenciado = em.find(Funcionario.class, funcionario.getId());
            if (funcionarioGerenciado != null) {
                em.remove(funcionarioGerenciado);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erro ao deletar funcionário: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
    
    @Override
    public Funcionario buscar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Funcionario.class, id);
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<Funcionario> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Funcionario> query = em.createQuery("SELECT f FROM Funcionario f", Funcionario.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Busca funcionário por usuário (para login)
     */
    public Funcionario buscarPorUsuario(String usuario) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Funcionario> query = em.createQuery(
                "SELECT f FROM Funcionario f WHERE f.usuario = :usuario", Funcionario.class);
            query.setParameter("usuario", usuario);
            return query.getSingleResult();
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }
    
    /**
     * Autentica funcionário
     */
    public Funcionario autenticar(String usuario, String senha) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Funcionario> query = em.createQuery(
                "SELECT f FROM Funcionario f WHERE f.usuario = :usuario AND f.senha = :senha", 
                Funcionario.class);
            query.setParameter("usuario", usuario);
            query.setParameter("senha", senha);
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
    public Funcionario buscarPorId(Long id) {
        return buscar(id);
    }
    
    /**
     * Alias para listarTodos
     */
    public List<Funcionario> buscarTodos() {
        return listarTodos();
    }

    /**
     * Retorna a instância singleton do FuncionarioDAO
     */
    private static FuncionarioDAO instance;

    public static synchronized FuncionarioDAO getInstance() {
        if (instance == null) {
            instance = new FuncionarioDAO();
        }
        return instance;
    }
}

package alancasas.peluqueriacanina.persistencia.DAO;

import alancasas.peluqueriacanina.logica.entidades.Dueno;
import alancasas.peluqueriacanina.persistencia.DAO.exceptions.NonexistentEntityException;
import alancasas.peluqueriacanina.persistencia.DAO.exceptions.RollbackFailureException;

import javax.persistence.*;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.io.Serializable;
import java.util.List;

public class DuenoJpaController implements Serializable {

    private EntityManagerFactory emf;

    public DuenoJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    private EntityManager crearEntityManager() {
        if (emf == null) {
            throw new IllegalStateException("EntityManagerFactory no inicializado.");
        }
        return emf.createEntityManager();
    }

    // CREATE
    public void create(Dueno dueno) throws RollbackFailureException {
        EntityManager em = null;
        try {
            em = crearEntityManager();
            em.getTransaction().begin();
            em.persist(dueno);
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RollbackFailureException("Error al crear el dueño.", ex);
        } finally {
            if (em != null) em.close();
        }
    }

    // EDIT
    public void edit(Dueno dueno) throws NonexistentEntityException, RollbackFailureException {
        EntityManager em = null;
        try {
            em = crearEntityManager();
            em.getTransaction().begin();

            if (findDueno(dueno.getId_dueno()) == null) {
                throw new NonexistentEntityException(
                    "El dueño con id " + dueno.getId_dueno() + " no existe."
                );
            }

            em.merge(dueno);
            em.getTransaction().commit();

        } catch (Exception ex) {
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RollbackFailureException("Error al editar el dueño.", ex);
        } finally {
            if (em != null) em.close();
        }
    }

    // DELETE
    public void destroy(Integer id) throws NonexistentEntityException, RollbackFailureException {
        EntityManager em = null;
        try {
            em = crearEntityManager();
            em.getTransaction().begin();

            Dueno dueno = em.find(Dueno.class, id);
            if (dueno == null) {
                throw new NonexistentEntityException(
                    "El dueño con id " + id + " no existe."
                );
            }

            em.remove(dueno);
            em.getTransaction().commit();

        } catch (Exception ex) {
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RollbackFailureException("Error al eliminar el dueño.", ex);
        } finally {
            if (em != null) em.close();
        }
    }

    // FIND ONE
    public Dueno findDueno(Integer id) {
        EntityManager em = crearEntityManager();
        try {
            return em.find(Dueno.class, id);
        } finally {
            em.close();
        }
    }

    // FIND ALL
    public List<Dueno> findDuenoEntities() {
        return findDuenoEntities(true, -1, -1);
    }
    
    // Devuelve unas lista paginada 
    //(maxResulta: cantidad de registros que trae / firstResult: desde que registro empieza a traer, es index empieza en 0)
    //ejemplo de paginas de 10 registros: pagina 1 (10,0) pagina 2 (10,10)
    public List<Dueno> findDuenoEntities(int maxResults, int firstResult) {
        return findDuenoEntities(false, maxResults, firstResult);
    }

    private List<Dueno> findDuenoEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = crearEntityManager();
        try {
            CriteriaQuery<Dueno> cq = em.getCriteriaBuilder().createQuery(Dueno.class);
            cq.select(cq.from(Dueno.class));

            TypedQuery<Dueno> q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();

        } finally {
            em.close();
        }
    }

    // COUNT
    public int getDuenoCount() {
        EntityManager em = crearEntityManager();
        try {
            CriteriaQuery<Long> cq = em.getCriteriaBuilder().createQuery(Long.class);
            Root<Dueno> rt = cq.from(Dueno.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            return em.createQuery(cq).getSingleResult().intValue();
        } finally {
            em.close();
        }
    }
}

package alancasas.peluqueriacanina.persistencia.DAO;

import alancasas.peluqueriacanina.logica.entidades.Mascota;
import alancasas.peluqueriacanina.persistencia.DAO.exceptions.NonexistentEntityException;
import alancasas.peluqueriacanina.persistencia.DAO.exceptions.RollbackFailureException;

import javax.persistence.*;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.io.Serializable;
import java.util.List;

public class MascotaJpaController implements Serializable {

    private EntityManagerFactory emf;

    public MascotaJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    private EntityManager crearEntityManager() {
        if (emf == null) {
            throw new IllegalStateException("EntityManagerFactory no inicializado.");
        }
        return emf.createEntityManager();
    }

    // CREATE
    public void create(Mascota mascota) throws RollbackFailureException {
        EntityManager em = null;
        try {
            em = crearEntityManager();
            em.getTransaction().begin();
            em.persist(mascota);
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RollbackFailureException("Error al crear la mascota.", ex);
        } finally {
            if (em != null) em.close();
        }
    }

    // EDIT
    public void edit(Mascota mascota) throws NonexistentEntityException, RollbackFailureException {
        EntityManager em = null;
        try {
            em = crearEntityManager();
            em.getTransaction().begin();

            if (findMascota(mascota.getNum_cliente()) == null) {
                throw new NonexistentEntityException(
                    "La mascota con id " + mascota.getNum_cliente() + " no existe."
                );
            }

            em.merge(mascota);
            em.getTransaction().commit();

        } catch (Exception ex) {
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RollbackFailureException("Error al editar la mascota.", ex);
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

            Mascota mascota = em.find(Mascota.class, id);
            if (mascota == null) {
                throw new NonexistentEntityException(
                    "La mascota con id " + id + " no existe."
                );
            }

            em.remove(mascota);
            em.getTransaction().commit();

        } catch (Exception ex) {
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RollbackFailureException("Error al eliminar la mascota.", ex);
        } finally {
            if (em != null) em.close();
        }
    }

    // FIND ONE
    public Mascota findMascota(Integer id) {
        EntityManager em = crearEntityManager();
        try {
            return em.find(Mascota.class, id);
        } finally {
            em.close();
        }
    }

    // FIND ALL
    public List<Mascota> findMascotaEntities() {
        return findMascotaEntities(true, -1, -1);
    }

    public List<Mascota> findMascotaEntities(int maxResults, int firstResult) {
        return findMascotaEntities(false, maxResults, firstResult);
    }
    
    // Devuelve unas lista paginada 
    //(maxResulta: cantidad de registros que trae / firstResult: desde que registro empieza a traer, es index empieza en 0)
    //ejemplo de paginas de 10 registros: pagina 1 (10,0) pagina 2 (10,10)
    private List<Mascota> findMascotaEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = crearEntityManager();
        try {
            CriteriaQuery<Mascota> cq = em.getCriteriaBuilder().createQuery(Mascota.class);
            cq.select(cq.from(Mascota.class));

            TypedQuery<Mascota> q = em.createQuery(cq);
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
    public int getMascotaCount() {
        EntityManager em = crearEntityManager();
        try {
            CriteriaQuery<Long> cq = em.getCriteriaBuilder().createQuery(Long.class);
            Root<Mascota> rt = cq.from(Mascota.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            return em.createQuery(cq).getSingleResult().intValue();
        } finally {
            em.close();
        }
    }
}

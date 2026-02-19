package alancasas.peluqueriacanina.persistencia;

import alancasas.peluqueriacanina.logica.entidades.Dueno;
import alancasas.peluqueriacanina.logica.entidades.Mascota;
import alancasas.peluqueriacanina.persistencia.DAO.DuenoJpaController;
import alancasas.peluqueriacanina.persistencia.DAO.MascotaJpaController;
import alancasas.peluqueriacanina.persistencia.DAO.exceptions.NonexistentEntityException;
import alancasas.peluqueriacanina.persistencia.DAO.exceptions.RollbackFailureException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class ControladoraPersistencia {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("pelu_canina_PU");

    private DuenoJpaController duenoCtrl = new DuenoJpaController(emf);
    private MascotaJpaController mascotaCtrl = new MascotaJpaController(emf);

    /*---------------------METODOS MASCOTA---------------------*/
    public void crearMascota(Mascota mascota) {
        try {
            mascotaCtrl.create(mascota);
        } catch (Exception e) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, "Error al crear la mascota. Id: " + mascota.getNum_cliente() + " " + mascota.getNombre_masc(), e);
        }
    }
    
    public List<Mascota> traerMascotas() {
        try{
            return mascotaCtrl.findMascotaEntities();
        }catch(Exception e){
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, "Error al traer la lista de Mascotas", e);
            return null;
        }
    }
    
    public void borrarMascota(Integer id){
        try{
            mascotaCtrl.destroy(id);
        }catch (NonexistentEntityException | RollbackFailureException e) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, "Error al eliminar la mascota con Id: "+id, e);
        }
    }
    
    public Mascota buscarMascota(Integer id){
        return mascotaCtrl.findMascota(id);
    }
    
    public void editarMascota(Mascota mascota) {
        try{
            mascotaCtrl.edit(mascota);
        }catch(NonexistentEntityException | RollbackFailureException e) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, "Error al editar la mascota con Id: "+mascota.getNum_cliente(), e);        
        }
    }

    /*--------------------METODOS DUEÑO------------------------*/
    public void crearDueno(Dueno dueno) {
        try {
            duenoCtrl.create(dueno);
        } catch (Exception e) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, "Error al crear el propietario. Id: " + dueno.getId_dueno() + " " + dueno.getNombre_dueno(), e);
        }
    }

    
    public void guardar(Dueno dueno, Mascota masco) {

        try {
            /*Crea en la bd el dueño y la mascota (primero el dueño dado que la mascota necesita si o si un dueño creado antes para la relacion 1a1*/
            duenoCtrl.create(dueno);
            mascotaCtrl.create(masco);

        } catch (Exception e) {
            Logger.getLogger(ControladoraPersistencia.class.getName())
                    .log(Level.SEVERE, "Error guardando dueño/mascota", e);
        }
    }

    public void editarDueno(Dueno dueno) {
        try{
            duenoCtrl.edit(dueno);
        }catch(NonexistentEntityException | RollbackFailureException e) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, "Error al editar el dueño con Id: "+dueno.getId_dueno(), e);        
        }
    }





}


package alancasas.peluqueriacanina.logica;

import alancasas.peluqueriacanina.logica.entidades.Dueno;
import alancasas.peluqueriacanina.logica.entidades.Mascota;
import alancasas.peluqueriacanina.persistencia.ControladoraPersistencia;
import java.util.List;


public class ControladoraLogica {
    
    ControladoraPersistencia control_persist = new ControladoraPersistencia();

    public void guardarMascota(String nombreMasco, String raza, String color, String alergico, String atenEsp, String nombreDueno, String telDueno, String observaciones) {
        
        Dueno dueno = new Dueno(); //creamos la instancia luego seteamos
        dueno.setNombre_dueno(nombreDueno);
        dueno.setCel_dueno(telDueno);
        
        Mascota masco = new Mascota(); //creamos la instancia luego seteamos
        masco.setNombre_masc(nombreMasco);
        masco.setColor(color);
        masco.setRaza(raza);
        masco.setAlergico(alergico);
        masco.setAtenc_esp(atenEsp);
        masco.setObservaciones(observaciones);
        masco.setDueno(dueno); //Esto es importante, es setear el dueño y es la relacion
        
        control_persist.guardar(dueno,masco);
        
        /*Una vez creados los objetos dueño y mascota los persistirmos con la controladora de persistencia
        control_persist.crearDueno(dueno);
        control_persist.crearMascota(masco);*/
    }

    
    public List<Mascota> traerMascotas() {
        return control_persist.traerMascotas();
    }
    
    public void borrarMascota(int id){
        control_persist.borrarMascota(id);
    }

    public void editarMascota(Mascota masco) {
        control_persist.editarMascota(masco);    
    }

    public Mascota buscarMascota(int id) {
        return control_persist.buscarMascota(id);
    }

    public void editarDueno(Dueno dueno) {
        control_persist.editarDueno(dueno);
    }

    
}

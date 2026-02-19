
package alancasas.peluqueriacanina.logica.entidades;

import java.io.Serializable;
import javax.persistence.*;

@Entity
@Table(name="dueños")
public class Dueno implements Serializable {

    @Id
    @GeneratedValue(strategy= GenerationType.SEQUENCE)
    @Column(name = "id_dueno")
    private int id_dueno;

    @Column(name = "nombre_dueno", nullable = false, length = 50)
    private String nombre_dueno;

    @Column(name = "cel_dueno", nullable = false, length = 25)
    private String cel_dueno;

    
    public Dueno() {
    }

    public Dueno(int id_dueno, String nombre_dueno, String cel_dueno) {
        this.id_dueno = id_dueno;
        this.nombre_dueno = nombre_dueno;
        this.cel_dueno = cel_dueno;
    }

    
    public int getId_dueno() {
        return id_dueno;
    }

    public void setId_dueno(int id_dueno) {
        this.id_dueno = id_dueno;
    }

    public String getNombre_dueno() {
        return nombre_dueno;
    }

    public void setNombre_dueno(String nombre_dueno) {
        this.nombre_dueno = nombre_dueno;
    }

    public String getCel_dueno() {
        return cel_dueno;
    }

    public void setCel_dueno(String cel_dueno) {
        this.cel_dueno = cel_dueno;
    }
    
    
}

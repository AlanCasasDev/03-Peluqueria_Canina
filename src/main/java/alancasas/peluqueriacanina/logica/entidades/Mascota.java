
package alancasas.peluqueriacanina.logica.entidades;

import java.io.Serializable;
import javax.persistence.*;

@Entity
@Table(name="mascotas")
public class Mascota implements Serializable{

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE) //por lo general recomiendo IDENTITY
    @Column(name = "id_mascota")
    private int num_cliente;

    @Column(name ="nombre_mascota", nullable = false, length = 50)
    private String nombre_masc;

    @Column(name ="raza", length = 30)
    private String raza;

    @Column(name ="color", length = 20)
    private String color;

    @Column(name ="es_alergico", nullable = false)
    private String alergico;

    @Column(name ="atencion_esp", nullable = false)
    private String atenc_esp;

    @Column(name ="observaciones", length = 500)
    private String observaciones;

    @OneToOne(optional = false)
    @JoinColumn(
    name = "id_dueno",          // nombre de la columna FK
    referencedColumnName = "id_dueno")
    private Dueno dueno;

    
    public Mascota() {
    }

    public Mascota(int num_cliente, String nombre_masc, String raza, String color, String alergico, String atenc_esp, String observaciones, Dueno dueno) {
        this.num_cliente = num_cliente;
        this.nombre_masc = nombre_masc;
        this.raza = raza;
        this.color = color;
        this.alergico = alergico;
        this.atenc_esp = atenc_esp;
        this.observaciones = observaciones;
        this.dueno = dueno;
    }

    public int getNum_cliente() {
        return num_cliente;
    }

    public void setNum_cliente(int id_mascota) {
        this.num_cliente = id_mascota;
    }

    public String getNombre_masc() {
        return nombre_masc;
    }

    public void setNombre_masc(String nombre_masc) {
        this.nombre_masc = nombre_masc;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getAlergico() {
        return alergico;
    }

    public void setAlergico(String alergico) {
        this.alergico = alergico;
    }

    public String getAtenc_esp() {
        return atenc_esp;
    }

    public void setAtenc_esp(String atenc_esp) {
        this.atenc_esp = atenc_esp;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Dueno getDueno() {
        return dueno;
    }

    public void setDueno(Dueno dueno) {
        this.dueno = dueno;
    }    
    
}

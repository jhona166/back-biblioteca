//Codigo sujeto a cambios segun necesidades futuras
//Necesidad de aprobacion de pasar una materia sujeto pregunta o necesidad futura

package org.example.repository.modelo;
import jakarta.persistence.*;

@Entity
@Table(name="asignaturas")
public class Subject {
    @Id
    @GeneratedValue(generator = "seq_asignatura",strategy=GenerationType.SEQUENCE)
    @SequenceGenerator(name="seq_asignatura",sequenceName ="seq_asignatura", allocationSize = 1)
    @Column(name="asig_id")
    private Integer id;


    @Column(name = "asig_nombre", nullable = false, length = 100)
    private String nombre;



    @Column(name="asig_nivel")
    private String nivel;
    @Column(name = "asig_descripcion", columnDefinition = "TEXT")
    private String descripcion;
    @Column(name="asig_codigo", nullable = false, length = 20, unique = true)
    private String codigo;

    //Constructores
    public Subject() {

    }



    public Subject(Integer id, String nombre, String nivel,
                   String descripcion, String codigo) {
        this.id = id;
        this.nombre = nombre;
        this.nivel = nivel;
        this.descripcion = descripcion;
        this.codigo = codigo;
    }

    //Setters and Getters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }


}

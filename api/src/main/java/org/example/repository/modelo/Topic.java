package org.example.repository.modelo;


import jakarta.persistence.*;

@Entity
@Table(name="temas")
public class Topic {
    @Id
    @GeneratedValue(generator = "seq_tema",strategy=GenerationType.SEQUENCE)
    @SequenceGenerator(name="seq_tema",sequenceName ="seq_tema", allocationSize = 1)
    @Column(name="tem_id")
    private Integer id;

    @Column(name="tem_subject_id")
    private Integer subject_id;

    @Column(name= "tem_nombre", nullable = false, length = 100)
    private String nombre;
    @Column(name="tem_descripcion", columnDefinition = "TEXT")
    private String descripcion;
    @Column(name="tem_palabras_clave", length = 255)
    private String palabras_clave;

    //Constructores

    public Topic(Integer id, Integer subject_id, String nombre,
                 String descripcion, String palabras_clave) {
        this.id = id;
        this.subject_id = subject_id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.palabras_clave = palabras_clave;
    }

    public Topic() {

    }

    //Setters and Getters

    public Integer getSubject_id() {
        return subject_id;
    }

    public void setSubject_id(Integer subject_id) {
        this.subject_id = subject_id;
    }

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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getPalabras_clave() {
        return palabras_clave;
    }

    public void setPalabras_clave(String palabras_clave) {
        this.palabras_clave = palabras_clave;
    }


}

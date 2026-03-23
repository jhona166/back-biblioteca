package org.example.repository.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "asignaturas")
public class Subject {

    @Id
    @GeneratedValue(generator = "seq_asignatura", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "seq_asignatura", sequenceName = "seq_asignatura", allocationSize = 1)
    @Column(name = "asig_id")
    private Integer id;

    @Column(name = "asig_nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "asig_nivel")
    private String nivel;

    @Column(name = "asig_descripcion", columnDefinition = "text")
    private String descripcion;

    @Column(name = "temas_especiales", columnDefinition = "text")
    private String temasEspeciales;

    @Column(name = "asig_codigo", nullable = false, length = 20, unique = true)
    private String codigo;

    public Subject() {}

    public Subject(Integer id, String nombre, String nivel, String descripcion, String temasEspeciales, String codigo) {
        this.id = id;
        this.nombre = nombre;
        this.nivel = nivel;
        this.descripcion = descripcion;
        this.temasEspeciales = temasEspeciales;
        this.codigo = codigo;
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

    public String getTemasEspeciales() {
        return temasEspeciales;
    }

    public void setTemasEspeciales(String temasEspeciales) {
        this.temasEspeciales = temasEspeciales;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
}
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

    // ✅ CORRECTO: en tu BD es TEXT en la MISMA tabla "asignaturas"
    @Column(name = "asig_descripcion", columnDefinition = "text")
    private String descripcion;

    @Column(name = "asig_codigo", nullable = false, length = 20, unique = true)
    private String codigo;

    // Constructores
    public Subject() {}

    public Subject(Integer id, String nombre, String nivel, String descripcion, String codigo) {
        this.id = id;
        this.nombre = nombre;
        this.nivel = nivel;
        this.descripcion = descripcion;
        this.codigo = codigo;
    }

    // Getters & Setters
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

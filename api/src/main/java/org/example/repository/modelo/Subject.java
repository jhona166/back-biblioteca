package org.example.repository.modelo;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "asignaturas")
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "asig_id")
    private Integer id;

    @Column(name = "asig_nombre")
    private String nombre;

    @Column(name = "asig_nivel")
    private Integer nivel;

    // Mantener TEXT para no tener problemas de longitud
    @Column(name = "asig_descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "asig_codigo")
    private String codigo;

    // ✅ NO se persiste: viene de la tabla asignatura_descripcion
    @Transient
    private List<String> temario = new ArrayList<>();

    public Subject() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getNivel() { return nivel; }
    public void setNivel(Integer nivel) { this.nivel = nivel; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public List<String> getTemario() { return temario; }
    public void setTemario(List<String> temario) {
        this.temario = (temario == null) ? new ArrayList<>() : temario;
    }
}
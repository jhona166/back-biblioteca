package org.example.repository.modelo;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "usuario_recurso",
        uniqueConstraints = @UniqueConstraint(columnNames = {
                "usu_id","rec_id","usrrec_semestre_id","usrrec_materia_id","usrrec_tipo"
        }))

public class UserResource {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="usrrec_id")
    private Integer id;

    @Column(name="usu_id", nullable=false)
    private Integer usuarioId;

    @Column(name="rec_id", nullable=false)
    private Integer recursoId;

    @Column(name="usrrec_semestre_id", length=20)
    private String semestreId;

    @Column(name="usrrec_materia_id")
    private Integer materiaId;

    @Column(name="usrrec_tipo", length=20)
    private String tipo; // RUTA / FAVORITO / HISTORIAL

    @Column(name="usrrec_created_at")
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist(){ this.createdAt = LocalDateTime.now(); }


    //setters and getters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Integer usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Integer getRecursoId() {
        return recursoId;
    }

    public void setRecursoId(Integer recursoId) {
        this.recursoId = recursoId;
    }

    public String getSemestreId() {
        return semestreId;
    }

    public void setSemestreId(String semestreId) {
        this.semestreId = semestreId;
    }

    public Integer getMateriaId() {
        return materiaId;
    }

    public void setMateriaId(Integer materiaId) {
        this.materiaId = materiaId;
    }
}

package org.example.repository.modelo;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "historial")
public class History {

    @Id
    @GeneratedValue(generator = "seq_historial", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "seq_historial", sequenceName = "seq_historial", allocationSize = 1)
    @Column(name = "his_id")
    private Integer id;

    @Column(name = "his_usuario_id", nullable = false)
    private Integer usuarioId;

    @Column(name = "his_recurso_id", nullable = false)
    private Integer recursoId;

    @Column(name = "his_query", length = 255)
    private String query;

    // recompensa simple 1–5 (para RL)
    @Column(name = "his_relevancia")
    private Integer relevancia;

    @Column(name = "his_clicked_at", nullable = false)
    private LocalDateTime clickedAt;

    @PrePersist
    public void prePersist() {
        this.clickedAt = LocalDateTime.now();
    }

    // getters y setters…

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Integer usuarioId) { this.usuarioId = usuarioId; }

    public Integer getRecursoId() { return recursoId; }
    public void setRecursoId(Integer recursoId) { this.recursoId = recursoId; }

    public String getQuery() { return query; }
    public void setQuery(String query) { this.query = query; }

    public Integer getRelevancia() { return relevancia; }
    public void setRelevancia(Integer relevancia) { this.relevancia = relevancia; }

    public LocalDateTime getClickedAt() { return clickedAt; }
    public void setClickedAt(LocalDateTime clickedAt) { this.clickedAt = clickedAt; }
}

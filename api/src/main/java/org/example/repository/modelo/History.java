/*Ojo el rating puede ser esencial para el sistema
de recomendaciones*/

package org.example.repository.modelo;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="historiales")
public class History {
    @Id
    @GeneratedValue(generator = "seq_history",strategy= GenerationType.SEQUENCE)
    @SequenceGenerator(name="seq_history",sequenceName ="seq_history", allocationSize = 1)
    @Column(name="his_id")
    private Integer id;
    @Column(name = "his_resource_id")
    private Integer resource_id;
    @Column(name = "his_query_text", columnDefinition = "TEXT")
    private String query_text;
    @Column(name = "his_accion", length = 50)
    private String accion;
    @Column(name = "his_rating")
    private Integer rating;
    @Column(name = "his_created_at", nullable = false)
    private LocalDateTime created_at;

    //Constructores
    public History() {
    }
    public History(Integer id, Integer resource_id, String query_text,
                   String accion, Integer rating, LocalDateTime created_at) {
        this.id = id;
        this.resource_id = resource_id;
        this.query_text = query_text;
        this.accion = accion;
        this.rating = rating;
        this.created_at = created_at;
    }

    //Setters and Getters

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public String getAccion() {
        return accion;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }

    public String getQuery_text() {
        return query_text;
    }

    public void setQuery_text(String query_text) {
        this.query_text = query_text;
    }

    public Integer getResource_id() {
        return resource_id;
    }

    public void setResource_id(Integer resource_id) {
        this.resource_id = resource_id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}

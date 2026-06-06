package com.ufg.gamestore.model;

import jakarta.persistence.*;

/**
 * Entidad Resena
 * Tabla: resenas
 *
 * Relacion: @ManyToOne con Juego
 * (Muchas resenas pertenecen a un solo juego)
 */
@Entity
@Table(name = "resenas")
public class Resena {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String autor;

    @Column(nullable = false, length = 1000)
    private String comentario;

    // Calificacion del 1 al 5
    @Column(nullable = false)
    private Integer calificacion;

    // -------------------------------------------------------
    // @ManyToOne: Muchas Resenas -> Un Juego
    // @JoinColumn crea la columna FK "juego_id" en esta tabla
    // -------------------------------------------------------
    @ManyToOne
    @JoinColumn(name = "juego_id", nullable = false)
    private Juego juego;

    // --- Constructores ---
    public Resena() {}

    // --- Getters y Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }

    public Integer getCalificacion() { return calificacion; }
    public void setCalificacion(Integer calificacion) { this.calificacion = calificacion; }

    public Juego getJuego() { return juego; }
    public void setJuego(Juego juego) { this.juego = juego; }
}

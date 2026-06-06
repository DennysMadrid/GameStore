package com.ufg.gamestore.model;

import jakarta.persistence.*;
import java.util.List;

/**
 * Entidad Juego
 * Tabla: juegos
 *
 * Relaciones:
 *  - @OneToMany con Resena  (un juego tiene muchas reseñas)
 *  - @ManyToMany con Torneo (un juego puede estar en muchos torneos)
 */
@Entity
@Table(name = "juegos")
public class Juego {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String titulo;

    @Column(length = 100)
    private String genero;

    @Column(length = 100)
    private String plataforma;

    @Column(nullable = false)
    private Double precio;

    @Column(length = 500)
    private String descripcion;

    // -------------------------------------------------------
    // @OneToMany: Un Juego tiene MUCHAS Resenas
    // mappedBy = "juego" apunta al campo en la clase Resena
    // CascadeType.ALL: si borro el juego, se borran sus resenas
    // orphanRemoval: limpia resenas huerfanas
    // -------------------------------------------------------
    @OneToMany(mappedBy = "juego", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Resena> resenas;

    // -------------------------------------------------------
    // @ManyToMany: Un Juego puede estar en MUCHOS Torneos
    // La tabla intermedia se define en Torneo
    // -------------------------------------------------------
    @ManyToMany(mappedBy = "juegos")
    private List<Torneo> torneos;

    // --- Constructores ---
    public Juego() {}

    public Juego(String titulo, String genero, String plataforma, Double precio, String descripcion) {
        this.titulo = titulo;
        this.genero = genero;
        this.plataforma = plataforma;
        this.precio = precio;
        this.descripcion = descripcion;
    }

    // --- Getters y Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getPlataforma() { return plataforma; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public List<Resena> getResenas() { return resenas; }
    public void setResenas(List<Resena> resenas) { this.resenas = resenas; }

    public List<Torneo> getTorneos() { return torneos; }
    public void setTorneos(List<Torneo> torneos) { this.torneos = torneos; }
}

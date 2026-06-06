package com.ufg.gamestore.model;

import jakarta.persistence.*;
import java.util.List;

/**
 * Entidad Torneo
 * Tabla: torneos
 *
 * Relaciones:
 *  - @ManyToMany con Juego    (un torneo usa muchos juegos)
 *  - @ManyToMany con Jugador  (un torneo tiene muchos jugadores)
 */
@Entity
@Table(name = "torneos")
public class Torneo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(length = 500)
    private String descripcion;

    @Column(length = 50)
    private String fechaInicio;

    @Column(length = 50)
    private String fechaFin;

    // -------------------------------------------------------
    // @ManyToMany: Un Torneo usa MUCHOS Juegos
    // Tabla intermedia: torneos_juegos
    // -------------------------------------------------------
    @ManyToMany
    @JoinTable(
        name = "torneos_juegos",
        joinColumns = @JoinColumn(name = "torneo_id"),
        inverseJoinColumns = @JoinColumn(name = "juego_id")
    )
    private List<Juego> juegos;

    // -------------------------------------------------------
    // @ManyToMany: Un Torneo tiene MUCHOS Jugadores
    // mappedBy apunta al campo "torneos" en Jugador
    // (Jugador es el dueno de la relacion, tiene el @JoinTable)
    // -------------------------------------------------------
    @ManyToMany(mappedBy = "torneos")
    private List<Jugador> jugadores;

    // --- Constructores ---
    public Torneo() {}

    public Torneo(String nombre, String descripcion, String fechaInicio, String fechaFin) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    // --- Getters y Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(String fechaInicio) { this.fechaInicio = fechaInicio; }

    public String getFechaFin() { return fechaFin; }
    public void setFechaFin(String fechaFin) { this.fechaFin = fechaFin; }

    public List<Juego> getJuegos() { return juegos; }
    public void setJuegos(List<Juego> juegos) { this.juegos = juegos; }

    public List<Jugador> getJugadores() { return jugadores; }
    public void setJugadores(List<Jugador> jugadores) { this.jugadores = jugadores; }
}

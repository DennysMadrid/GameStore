package com.ufg.gamestore.model;

import jakarta.persistence.*;
import java.util.List;

/**
 * Entidad Jugador
 * Tabla: jugadores
 *
 * Relacion: @ManyToMany con Torneo
 * (Un jugador puede participar en muchos torneos)
 */
@Entity
@Table(name = "jugadores")
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(length = 50)
    private String nickname;

    @Column(length = 50)
    private String pais;

    // -------------------------------------------------------
    // @ManyToMany: Un Jugador participa en MUCHOS Torneos
    // La tabla intermedia "jugadores_torneos" se define aqui
    // @JoinTable crea la tabla intermedia automaticamente
    // -------------------------------------------------------
    @ManyToMany
    @JoinTable(
        name = "jugadores_torneos",                          // nombre tabla intermedia
        joinColumns = @JoinColumn(name = "jugador_id"),      // FK hacia jugadores
        inverseJoinColumns = @JoinColumn(name = "torneo_id") // FK hacia torneos
    )
    private List<Torneo> torneos;

    // --- Constructores ---
    public Jugador() {}

    public Jugador(String nombre, String email, String nickname, String pais) {
        this.nombre = nombre;
        this.email = email;
        this.nickname = nickname;
        this.pais = pais;
    }

    // --- Getters y Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }

    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }

    public List<Torneo> getTorneos() { return torneos; }
    public void setTorneos(List<Torneo> torneos) { this.torneos = torneos; }
}

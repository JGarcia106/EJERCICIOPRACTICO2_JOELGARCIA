
package com.cineluciernaga.domain;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "pelicula")
public class Pelicula implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titulo", nullable = false, length = 150)
    private String titulo;

    @Column(name = "genero", nullable = false, length = 80)
    private String genero;

    @Column(name = "duracion_min", nullable = false)
    private Integer duracionMin;

    @Column(name = "sinopsis", nullable = false, length = 1000)
    private String sinopsis;

    @Column(name = "activa", nullable = false)
    private boolean activa = true;

    public Pelicula() {
    }

    public Pelicula(Long id, String titulo, String genero,
                    Integer duracionMin, String sinopsis, boolean activa) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.duracionMin = duracionMin;
        this.sinopsis = sinopsis;
        this.activa = activa;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Integer getDuracionMin() {
        return duracionMin;
    }

    public void setDuracionMin(Integer duracionMin) {
        this.duracionMin = duracionMin;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }
}

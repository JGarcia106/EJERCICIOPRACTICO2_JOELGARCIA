
package com.cineluciernaga.service;

import com.cineluciernaga.domain.Pelicula;
import java.util.List;
import java.util.Optional;

public interface PeliculaService {

    List<Pelicula> listarPeliculas();

    List<Pelicula> listarPeliculasActivas();

    Optional<Pelicula> buscarPorId(Long id);

    List<Pelicula> buscarPorGenero(String genero);

    List<Pelicula> buscarPorTitulo(String titulo);

    Pelicula guardarPelicula(Pelicula pelicula);

    void desactivarPelicula(Long id);

}

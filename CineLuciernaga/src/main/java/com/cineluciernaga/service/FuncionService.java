
package com.cineluciernaga.service;

import com.cineluciernaga.domain.Funcion;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface FuncionService {

    List<Funcion> listarFunciones();

    List<Funcion> listarFuncionesActivas();

    Optional<Funcion> buscarPorId(Long id);

    List<Funcion> buscarCartelera(
            LocalDateTime fechaInicio,
            LocalDateTime fechaFin,
            String genero,
            String titulo
    );

    Funcion guardarFuncion(Funcion funcion);

    void desactivarFuncion(Long id);

}

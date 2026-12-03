
package com.cineluciernaga.serviceimpl;

import com.cineluciernaga.domain.Funcion;
import com.cineluciernaga.repository.FuncionRepository;
import com.cineluciernaga.service.FuncionService;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class FuncionServiceImpl implements FuncionService {

    private final FuncionRepository funcionRepository;

    public FuncionServiceImpl(FuncionRepository funcionRepository) {
        this.funcionRepository = funcionRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Funcion> listarFunciones() {
        return funcionRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Funcion> listarFuncionesActivas() {
        return funcionRepository.findByActivaTrue();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Funcion> buscarPorId(Long id) {
        return funcionRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Funcion> buscarCartelera(
            LocalDateTime fechaInicio,
            LocalDateTime fechaFin,
            String genero,
            String titulo) {

        return funcionRepository.buscarCartelera(
                fechaInicio,
                fechaFin,
                genero,
                titulo
        );
    }

    @Override
    public Funcion guardarFuncion(Funcion funcion) {
        return funcionRepository.save(funcion);
    }

    @Override
    public void desactivarFuncion(Long id) {
        Funcion funcion = funcionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró la función."));

        funcion.setActiva(false);
        funcionRepository.save(funcion);
    }
}


package com.cineluciernaga.service;

import com.cineluciernaga.domain.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioService {

    List<Usuario> listarUsuarios();

    Optional<Usuario> buscarPorId(Long id);

    Optional<Usuario> buscarPorEmail(String email);

    Usuario guardarUsuario(Usuario usuario);

    Usuario registrarUsuario(Usuario usuario);

    void desactivarUsuario(Long id);

}

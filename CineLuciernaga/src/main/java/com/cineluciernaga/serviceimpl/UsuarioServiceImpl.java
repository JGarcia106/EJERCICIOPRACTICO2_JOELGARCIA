
package com.cineluciernaga.serviceimpl;

import com.cineluciernaga.domain.Rol;
import com.cineluciernaga.domain.Usuario;
import com.cineluciernaga.repository.RolRepository;
import com.cineluciernaga.repository.UsuarioRepository;
import com.cineluciernaga.service.UsuarioService;
import java.util.List;
import java.util.Optional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UsuarioServiceImpl(
            UsuarioRepository usuarioRepository,
            RolRepository rolRepository) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    @Override
    public Usuario guardarUsuario(Usuario usuario) {

        if (usuario.getEmail() == null || usuario.getEmail().isBlank()) {
            throw new IllegalArgumentException("El correo es obligatorio.");
        }

        Optional<Usuario> existente =
                usuarioRepository.findByEmail(usuario.getEmail());

        if (existente.isPresent()
                && !existente.get().getId().equals(usuario.getId())) {
            throw new IllegalArgumentException(
                    "El correo electrónico ya está registrado.");
        }

        if (usuario.getId() != null) {
            Usuario anterior = usuarioRepository.findById(usuario.getId())
                    .orElseThrow(() ->
                            new IllegalArgumentException("Usuario no encontrado."));

            if (usuario.getPassword() == null
                    || usuario.getPassword().isBlank()) {
                usuario.setPassword(anterior.getPassword());
            } else {
                usuario.setPassword(
                        passwordEncoder.encode(usuario.getPassword()));
            }
        } else {
            if (usuario.getPassword() == null
                    || usuario.getPassword().isBlank()) {
                throw new IllegalArgumentException(
                        "La contraseña es obligatoria.");
            }

            usuario.setPassword(
                    passwordEncoder.encode(usuario.getPassword()));
        }

        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario registrarUsuario(Usuario usuario) {

        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new IllegalArgumentException(
                    "El correo electrónico ya está registrado.");
        }

        if (usuario.getPassword() == null
                || usuario.getPassword().isBlank()) {
            throw new IllegalArgumentException(
                    "La contraseña es obligatoria.");
        }

        Rol rolUsuario = rolRepository.findByNombre("USUARIO");

        if (rolUsuario == null) {
            throw new IllegalStateException(
                    "No se encontró el rol USUARIO.");
        }

        usuario.setId(null);
        usuario.setRol(rolUsuario);
        usuario.setActivo(true);
        usuario.setPassword(
                passwordEncoder.encode(usuario.getPassword()));

        return usuarioRepository.save(usuario);
    }

    @Override
    public void desactivarUsuario(Long id) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Usuario no encontrado."));

        usuario.setActivo(false);
        usuarioRepository.save(usuario);
    }
}

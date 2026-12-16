
package com.generation.ajoloteygrulla.service;

import com.generation.ajoloteygrulla.dto.UsuarioRegistroDTO;
import com.generation.ajoloteygrulla.dto.UsuarioRespuestaDTO;
import com.generation.ajoloteygrulla.model.Rol;
import com.generation.ajoloteygrulla.model.Usuario;
import com.generation.ajoloteygrulla.repository.RolRepository;
import com.generation.ajoloteygrulla.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.generation.ajoloteygrulla.dto.UsuarioLoginDTO;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository,
                          RolRepository rolRepository) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    // Registrar usuario
    @Transactional
    public UsuarioRespuestaDTO registrarUsuario(UsuarioRegistroDTO datos) {

        if (usuarioRepository.existsByEmail(datos.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El correo ya está registrado"
            );
        }

        Rol rolCliente = rolRepository.findAll().stream()
                .filter(rol -> rol.getNombre().equals("CLIENTE"))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No existe el rol CLIENTE"));

        String passwordHash = passwordEncoder.encode(datos.getPassword());

        Usuario usuario = new Usuario(
                datos.getNombre(),
                datos.getEmail(),
                passwordHash,
                datos.getDireccion(),
                rolCliente
        );

        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        return convertirRespuesta(usuarioGuardado);
    }

    // Iniciar sesión
    @Transactional(readOnly = true)
    public UsuarioRespuestaDTO iniciarSesion(UsuarioLoginDTO datos) {

        // Validar campos obligatorios
        if (datos.getEmail() == null || datos.getEmail().isBlank()
                || datos.getPassword() == null || datos.getPassword().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El correo y la contraseña son obligatorios"
            );
        }

        // Buscar usuario por correo
        Usuario usuario = usuarioRepository.findByEmail(datos.getEmail().trim())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Correo o contraseña incorrectos"
                ));

        // Verificar contraseña
        if (!passwordEncoder.matches(
                datos.getPassword(),
                usuario.getPasswordHash())) {

            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Correo o contraseña incorrectos"
            );
        }

        // Devolver información del usuario
        return convertirRespuesta(usuario);
    }

    // Obtener todos los usuarios
    @Transactional(readOnly = true)
    public List<UsuarioRespuestaDTO> obtenerUsuarios() {
        return usuarioRepository.findAll()
                .stream()
                .map(this::convertirRespuesta)
                .toList();
    }

    // Obtener usuario por ID
    @Transactional(readOnly = true)
    public UsuarioRespuestaDTO obtenerUsuarioPorId(Integer id) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Usuario no encontrado con ID " + id
                ));

        return convertirRespuesta(usuario);
    }

    // Convertir entidad a DTO
    private UsuarioRespuestaDTO convertirRespuesta(Usuario usuario) {
        return new UsuarioRespuestaDTO(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getEmail(),
                usuario.getDireccion(),
                usuario.getRol().getNombre()
        );
    }
}

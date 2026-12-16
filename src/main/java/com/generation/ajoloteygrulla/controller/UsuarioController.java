
package com.generation.ajoloteygrulla.controller;

import com.generation.ajoloteygrulla.dto.UsuarioRegistroDTO;
import com.generation.ajoloteygrulla.dto.UsuarioRespuestaDTO;
import com.generation.ajoloteygrulla.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.generation.ajoloteygrulla.dto.UsuarioLoginDTO;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // Registrar usuario
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioRespuestaDTO registrarUsuario(
            @RequestBody UsuarioRegistroDTO datos) {
        return usuarioService.registrarUsuario(datos);
    }

    // Obtener todos los usuarios
    @GetMapping
    public List<UsuarioRespuestaDTO> obtenerUsuarios() {
        return usuarioService.obtenerUsuarios();
    }

    // Obtener usuario por ID
    @GetMapping("/{id}")
    public UsuarioRespuestaDTO obtenerUsuarioPorId(@PathVariable Integer id) {
        return usuarioService.obtenerUsuarioPorId(id);
    }

    // Iniciar sesión
    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public UsuarioRespuestaDTO iniciarSesion(
            @RequestBody UsuarioLoginDTO datos) {

        return usuarioService.iniciarSesion(datos);
    }
}

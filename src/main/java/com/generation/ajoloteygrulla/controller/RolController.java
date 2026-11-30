package com.generation.ajoloteygrulla.controller;

import com.generation.ajoloteygrulla.model.Rol;
import com.generation.ajoloteygrulla.service.RolService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RolController {

    private final RolService rolService;

    public RolController(RolService rolService) {
        this.rolService = rolService;
    }

    // Obtener todos los roles
    @GetMapping
    public ResponseEntity<List<Rol>> obtenerRoles() {
        return ResponseEntity.ok(rolService.obtenerRoles());
    }

    // Obtener un rol por ID
    @GetMapping("/{id}")
    public ResponseEntity<Rol> obtenerRolPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(rolService.obtenerRolPorId(id));
    }

    // Crear un rol
    @PostMapping
    public ResponseEntity<Rol> crearRol(@RequestBody Rol rol) {
        return ResponseEntity.status(201).body(
                rolService.crearRol(rol)
        );
    }

    // Actualizar un rol
    @PutMapping("/{id}")
    public ResponseEntity<Rol> actualizarRol(
            @PathVariable Integer id,
            @RequestBody Rol rol) {
        return ResponseEntity.ok(
                rolService.actualizarRol(id, rol)
        );
    }

    // Eliminar un rol
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarRol(@PathVariable Integer id) {
        rolService.eliminarRol(id);
        return ResponseEntity.noContent().build();
    }
}

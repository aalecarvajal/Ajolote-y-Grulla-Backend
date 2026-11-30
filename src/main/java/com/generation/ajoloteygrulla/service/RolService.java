package com.generation.ajoloteygrulla.service;

import com.generation.ajoloteygrulla.model.Rol;
import com.generation.ajoloteygrulla.repository.RolRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RolService {

    private final RolRepository rolRepository;

    public RolService(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    // Obtener todos los roles
    public List<Rol> obtenerRoles() {
        return rolRepository.findAll();
    }

    // Obtener un rol por ID
    public Rol obtenerRolPorId(Integer id) {
        return rolRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Rol no encontrado con ID " + id
                ));
    }

    // Crear un rol
    public Rol crearRol(Rol rol) {
        if (rolRepository.findByNombre(rol.getNombre()).isPresent()) {
            throw new RuntimeException("El rol ya existe");
        }

        rol.setId(null);
        return rolRepository.save(rol);
    }

    // Actualizar un rol
    public Rol actualizarRol(Integer id, Rol datosRol) {
        Rol rol = obtenerRolPorId(id);

        if (rolRepository.findByNombre(datosRol.getNombre()).isPresent()
                && !rol.getNombre().equals(datosRol.getNombre())) {
            throw new RuntimeException("El rol ya existe");
        }

        rol.setNombre(datosRol.getNombre());
        return rolRepository.save(rol);
    }

    // Eliminar un rol
    public void eliminarRol(Integer id) {
        Rol rol = obtenerRolPorId(id);
        rolRepository.delete(rol);
    }
}

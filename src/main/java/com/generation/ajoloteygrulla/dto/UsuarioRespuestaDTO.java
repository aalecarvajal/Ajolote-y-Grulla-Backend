
package com.generation.ajoloteygrulla.dto;

public class UsuarioRespuestaDTO {

    private Integer id;
    private String nombre;
    private String email;
    private String direccion;
    private String rol;

    public UsuarioRespuestaDTO(Integer id, String nombre, String email,
                               String direccion, String rol) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.direccion = direccion;
        this.rol = rol;
    }

    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getRol() {
        return rol;
    }
}

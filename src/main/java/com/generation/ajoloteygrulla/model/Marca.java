package com.generation.ajoloteygrulla.model;

import jakarta.persistence.*;

@Entity
@Table(name = "marcas")
public class Marca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre", nullable = false, unique = true, length = 100)
    private String nombre;

    // ==============================
    //      CONSTRUCTOR
    // ==============================
    public Marca() {}

    public Marca (String nombre) {
        this.nombre = nombre;
    }

    // ==============================
    //      GETTERS & SETTERS
    // ==============================
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}

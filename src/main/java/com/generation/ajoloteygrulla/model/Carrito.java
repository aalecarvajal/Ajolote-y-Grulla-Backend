package com.generation.ajoloteygrulla.model;

import jakarta.persistence.*;

@Entity
@Table(name = "carritos")
public class Carrito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, unique = true)
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    @Column(name = "cantidad", nullable = false)
    private int cantidad;

    @Column(name = "usuario", nullable = false)
    private int usuario;

    // ==============================
    //         CONSTRUCTOR
    // ==============================
    public Carrito() {
    }

    public Carrito(Producto producto, int cantidad, int usuario) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.usuario = usuario;
    }

    // ==============================
    //      GETTERS & SETTERS
    // ==============================
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getUsuario() {
        return usuario;
    }

    public void setUsuario(int usuario) {
        this.usuario = usuario;
    }
}
package com.generation.ajoloteygrulla.model;

import jakarta.persistence.*;

@Entity
@Table(
        name = "carrito",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_carrito_producto",
                        columnNames = {"usuario_id", "producto_id"}
                )
        }
)
public class Carrito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @Column(name = "cantidad", nullable = false)
    private int cantidad = 1;

    // CONSTRUCTORES

    public Carrito() {
    }

    public Carrito(Producto producto, int cantidad, Usuario usuario) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.usuario = usuario;
    }

    // GETTERS Y SETTERS

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
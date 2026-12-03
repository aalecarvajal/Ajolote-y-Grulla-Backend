package com.generation.ajoloteygrulla.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, unique = true)
    private Integer id;

    @Column(name = "nombre", nullable = false, unique = true)
    private String nombre;

    @Column(name = "award", length = 100, nullable = true)
    private String award;

    @Column(name = "descripcion", columnDefinition = "TEXT", nullable = false)
    private String descripcion;

    @Column(name = "precio", nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(name = "stock", nullable = false)
    private Integer stock;

    @Column(name = "image_url", nullable = false)
    private String image_url;

    @Column(name = "image_public_id")
    private String imagePublicId;

    @Column(name = "video_url")
    private String video_url;

    @Column(name = "video_public_id")
    private String videoPublicId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "marca_id", nullable = false)
    private Marca marca;

    @ManyToMany
    @OrderBy("id ASC")
    @JoinTable(
            name= "producto_caracteristicas",
            joinColumns = @JoinColumn(name = "producto_id"),
            inverseJoinColumns = @JoinColumn(name = "caracteristica_id")
    )
    private Set<Caracteristica> caracteristicas = new HashSet<>();

    @ManyToMany
    @OrderBy("id ASC")
    @JoinTable(
            name= "producto_detalle",
            joinColumns = @JoinColumn(name = "producto_id"),
            inverseJoinColumns = @JoinColumn(name = "detalle_id")
    )
    private Set<Detalle> detalle = new HashSet<>();


    // ==============================
    //      CONSTRUCTOR
    // ==============================
    public Producto() {
    }

    public Producto(String nombre, String award, String descripcion, BigDecimal precio, Integer stock, String image_url, String video_url, Categoria categoria, Marca marca) {
        this.nombre = nombre;
        this.award = award;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.image_url = image_url;
        this.video_url = video_url;
        this.categoria = categoria;
        this.marca = marca;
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

    public String getAward() {
        return award;
    }

    public void setAward(String award) {
        this.award = award;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public String getImage_url() {
        return image_url;
    }

    public void setImage_url(String image_url) {
        this.image_url = image_url;
    }

    public String getImagePublicId() { return imagePublicId; }

    public void setImagePublicId(String imagePublicId) { this.imagePublicId = imagePublicId; }

    public String getVideo_url() {
        return video_url;
    }

    public void setVideo_url(String video_url) {
        this.video_url = video_url;
    }

    public String getVideoPublicId() { return videoPublicId; }

    public void setVideoPublicId(String videoPublicId) { this.videoPublicId = videoPublicId; }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    public Set<Detalle> getDetalle() {
        return detalle;
    }

    public void setDetalle(Set<Detalle> detalle) {
        this.detalle = detalle;
    }

    public Set<Caracteristica> getCaracteristicas() {
        return caracteristicas;
    }

    public void setCaracteristicas(Set<Caracteristica> caracteristicas) {
        this.caracteristicas = caracteristicas;
    }
}

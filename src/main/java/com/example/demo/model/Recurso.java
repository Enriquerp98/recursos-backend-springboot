package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "RECURSOS")
public class Recurso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_RECURSO")
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 50)
    private String tipo; // SALA, PORTATIL, etc.

    @Column(length = 200)
    private String ubicacion;

    @Column(nullable = false)
    private Boolean activo = true;

    public Recurso() {
    }

    public Recurso(Long id, String nombre, String tipo, String ubicacion, Boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.ubicacion = ubicacion;
        this.activo = activo;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public String getUbicacion() { return ubicacion; }
    public Boolean getActivo() { return activo; }

    public void setId(Long id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    public void setActivo(Boolean activo) { this.activo = activo; }
}

package com.solocar.api.model;

import java.time.LocalDate;

/**
 * Modelo que representa la tabla usuarios en la base de datos
 */
public class Usuario {

    private int id;
    private String nombre;
    private String email;
    private String contrasena;
    private LocalDate fechaRegistro;

    // Constructor vacio
    public Usuario() {}

    // Constructor completo
    public Usuario(int id, String nombre, String email, 
                   String contrasena, LocalDate fechaRegistro) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.contrasena = contrasena;
        this.fechaRegistro = fechaRegistro;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { 
        this.contrasena = contrasena; 
    }

    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDate fechaRegistro) { 
        this.fechaRegistro = fechaRegistro; 
    }
}
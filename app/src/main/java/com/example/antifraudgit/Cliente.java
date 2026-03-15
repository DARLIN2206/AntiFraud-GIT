package com.example.antifraudgit;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Entidad Room que representa un cliente registrado en el sistema antifraude.
 * Cada instancia corresponde a una fila en la tabla "clientes" de la base de datos local.
 */
@Entity(tableName = "clientes")
public class Cliente {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String nombreCliente;
    private String usuario;
    private String contrasena;
    private String urlMicroservicio;
    private String tipoMicroservicio;

    // -------------------------
    // Getters y Setters
    // -------------------------

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getUrlMicroservicio() {
        return urlMicroservicio;
    }

    public void setUrlMicroservicio(String urlMicroservicio) {
        this.urlMicroservicio = urlMicroservicio;
    }

    public String getTipoMicroservicio() {
        return tipoMicroservicio;
    }

    public void setTipoMicroservicio(String tipoMicroservicio) {
        this.tipoMicroservicio = tipoMicroservicio;
    }
}

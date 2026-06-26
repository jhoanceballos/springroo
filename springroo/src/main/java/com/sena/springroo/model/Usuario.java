package com.sena.springroo.model;

public class Usuario extends Persona {

    private int id;
    private String correo;
    private String clave;

    public Usuario() {
        super();
    }

    public Usuario(String nombre, String correo, String clave) {
        super(nombre);
        this.correo = correo;
        this.clave = clave;
    }

    public Usuario(int id, String nombre, String correo, String clave) {
        super(nombre);
        this.id = id;
        this.correo = correo;
        this.clave = clave;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // El nombre viene de Persona
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }
}
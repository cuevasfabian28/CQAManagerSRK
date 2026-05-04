package com.cqa.modelo;

public class Usuario {

    private int idUsuario;
    private String nombre;
    private String cargo;
    private String email;

    public Usuario() {}

    public Usuario(int idUsuario, String nombre, String cargo, String email) {
        this.idUsuario = idUsuario;
        this.nombre    = nombre;
        this.cargo     = cargo;
        this.email     = email;
    }

    public int getIdUsuario()            { return idUsuario; }
    public void setIdUsuario(int id)     { this.idUsuario = id; }

    public String getNombre()            { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCargo()             { return cargo; }
    public void setCargo(String cargo)   { this.cargo = cargo; }

    public String getEmail()             { return email; }
    public void setEmail(String email)   { this.email = email; }
}
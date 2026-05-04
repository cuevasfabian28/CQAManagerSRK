package com.cqa.modelo;

public class Liberacion {

    private int idLiberacion;
    private String fecha;
    private String estado;
    private String observaciones;
    private int idEstructura;
    private int idUsuario;

    public Liberacion() {}

    public Liberacion(int idLiberacion, String fecha, String estado,
                      String observaciones, int idEstructura, int idUsuario) {
        this.idLiberacion  = idLiberacion;
        this.fecha         = fecha;
        this.estado        = estado;
        this.observaciones = observaciones;
        this.idEstructura  = idEstructura;
        this.idUsuario     = idUsuario;
    }

    public int getIdLiberacion()                        { return idLiberacion; }
    public void setIdLiberacion(int idLiberacion)       { this.idLiberacion = idLiberacion; }

    public String getFecha()                            { return fecha; }
    public void setFecha(String fecha)                  { this.fecha = fecha; }

    public String getEstado()                           { return estado; }
    public void setEstado(String estado)                { this.estado = estado; }

    public String getObservaciones()                    { return observaciones; }
    public void setObservaciones(String observaciones)  { this.observaciones = observaciones; }

    public int getIdEstructura()                        { return idEstructura; }
    public void setIdEstructura(int idEstructura)       { this.idEstructura = idEstructura; }

    public int getIdUsuario()                           { return idUsuario; }
    public void setIdUsuario(int idUsuario)             { this.idUsuario = idUsuario; }
}
package com.cqa.modelo;

public class Ensayo {

    private int idEnsayo;
    private String fecha;
    private String observaciones;
    private int idUsuario;
    private int idMaterial;
    private int idTipoEnsayo;

    public Ensayo() {}

    public Ensayo(int idEnsayo, String fecha, String observaciones,
                  int idUsuario, int idMaterial, int idTipoEnsayo) {
        this.idEnsayo      = idEnsayo;
        this.fecha         = fecha;
        this.observaciones = observaciones;
        this.idUsuario     = idUsuario;
        this.idMaterial    = idMaterial;
        this.idTipoEnsayo  = idTipoEnsayo;
    }

    public int getIdEnsayo()                      { return idEnsayo; }
    public void setIdEnsayo(int idEnsayo)         { this.idEnsayo = idEnsayo; }

    public String getFecha()                      { return fecha; }
    public void setFecha(String fecha)            { this.fecha = fecha; }

    public String getObservaciones()              { return observaciones; }
    public void setObservaciones(String obs)      { this.observaciones = obs; }

    public int getIdUsuario()                     { return idUsuario; }
    public void setIdUsuario(int idUsuario)       { this.idUsuario = idUsuario; }

    public int getIdMaterial()                    { return idMaterial; }
    public void setIdMaterial(int idMaterial)     { this.idMaterial = idMaterial; }

    public int getIdTipoEnsayo()                  { return idTipoEnsayo; }
    public void setIdTipoEnsayo(int idTipoEnsayo) { this.idTipoEnsayo = idTipoEnsayo; }
}
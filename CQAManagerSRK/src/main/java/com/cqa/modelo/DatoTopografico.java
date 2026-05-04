package com.cqa.modelo;

public class DatoTopografico {

    private int idDatoTopografico;
    private String fecha;
    private double area;
    private double volumen;
    private int idEstructura;
    private int idUsuario;

    public DatoTopografico() {}

    public DatoTopografico(int idDatoTopografico, String fecha, double area,
                           double volumen, int idEstructura, int idUsuario) {
        this.idDatoTopografico = idDatoTopografico;
        this.fecha             = fecha;
        this.area              = area;
        this.volumen           = volumen;
        this.idEstructura      = idEstructura;
        this.idUsuario         = idUsuario;
    }

    public int getIdDatoTopografico()                       { return idDatoTopografico; }
    public void setIdDatoTopografico(int idDatoTopografico) { this.idDatoTopografico = idDatoTopografico; }

    public String getFecha()                                { return fecha; }
    public void setFecha(String fecha)                      { this.fecha = fecha; }

    public double getArea()                                 { return area; }
    public void setArea(double area)                        { this.area = area; }

    public double getVolumen()                              { return volumen; }
    public void setVolumen(double volumen)                  { this.volumen = volumen; }

    public int getIdEstructura()                            { return idEstructura; }
    public void setIdEstructura(int idEstructura)           { this.idEstructura = idEstructura; }

    public int getIdUsuario()                               { return idUsuario; }
    public void setIdUsuario(int idUsuario)                 { this.idUsuario = idUsuario; }
}
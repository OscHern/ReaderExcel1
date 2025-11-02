package com.dto;

import java.time.LocalDate;

public class RegistroExcel {
    private String nombre;
    private String dni;
    private Double monto;
    private String tipoComercio;
    private String tipoServicio;
    private LocalDate fechaInicio;
    private LocalDate fechaVencimiento;
    private Boolean activo = true; 
    private String idArchivo;
    private String numeroTarjeta;
    private String numeroRecibo;

    public RegistroExcel() { }

	public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public Double getMonto() { return monto; }
    public void setMonto(Double monto) { this.monto = monto; }

    public String getTipoComercio() { return tipoComercio; }
    public void setTipoComercio(String tipoComercio) { this.tipoComercio = tipoComercio; }

    public String getTipoServicio() { return tipoServicio; }
    public void setTipoServicio(String tipoServicio) { this.tipoServicio = tipoServicio; }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(LocalDate fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }

    public String getIdArchivo() { return idArchivo; }
    public void setIdArchivo(String idArchivo) { this.idArchivo = idArchivo; }

    public String getNumeroTarjeta() { return numeroTarjeta; }
    public void setNumeroTarjeta(String numeroTarjeta) { this.numeroTarjeta = numeroTarjeta; }

    public String getNumeroRecibo() { return numeroRecibo; }
    public void setNumeroRecibo(String numeroRecibo) { this.numeroRecibo = numeroRecibo; }

    @Override
    public String toString() {
        return "RegistroExcel{" +
                "nombre='" + nombre + '\'' +
                ", dni='" + dni + '\'' +
                ", monto=" + monto +
                ", tipoComercio='" + tipoComercio + '\'' +
                ", tipoServicio='" + tipoServicio + '\'' +
                ", fechaInicio=" + fechaInicio +
                ", fechaVencimiento=" + fechaVencimiento +
                ", activo=" + activo +
                ", idArchivo='" + idArchivo + '\'' +
                ", numeroTarjeta='" + numeroTarjeta + '\'' +
                ", numeroRecibo='" + numeroRecibo + '\'' +
                '}';
    }
}
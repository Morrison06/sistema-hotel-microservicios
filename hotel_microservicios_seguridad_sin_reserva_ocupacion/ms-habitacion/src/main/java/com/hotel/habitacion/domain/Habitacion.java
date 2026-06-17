package com.hotel.habitacion.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;

@Entity
@Table(name = "habitaciones", indexes = {
        @Index(name = "idx_codigo_hotel", columnList = "codigo_hotel"),
        @Index(name = "idx_codigo_categoria", columnList = "codigo_categoria")
})
public class Habitacion {
    @Id
    @Column(name = "codigo_habitacion", length = 10, nullable = false)
    private String codigoHabitacion;

    @Column(name = "codigo_hotel", length = 10, nullable = false)
    private String codigoHotel;

    @Column(name = "nro_habitacion", length = 10, nullable = false)
    private String nroHabitacion;

    @Column(name = "codigo_categoria", length = 10, nullable = false)
    private String codigoCategoria;

    @Column(name = "capacidad_maxima", nullable = false)
    private Integer capacidadMaxima;

    public Habitacion() {}

    public Habitacion(String codigoHabitacion, String codigoHotel, String nroHabitacion, String codigoCategoria, Integer capacidadMaxima) {
        this.codigoHabitacion = codigoHabitacion;
        this.codigoHotel = codigoHotel;
        this.nroHabitacion = nroHabitacion;
        this.codigoCategoria = codigoCategoria;
        this.capacidadMaxima = capacidadMaxima;
    }

    public String getCodigoHabitacion() { return codigoHabitacion; }
    public void setCodigoHabitacion(String codigoHabitacion) { this.codigoHabitacion = codigoHabitacion; }
    public String getCodigoHotel() { return codigoHotel; }
    public void setCodigoHotel(String codigoHotel) { this.codigoHotel = codigoHotel; }
    public String getNroHabitacion() { return nroHabitacion; }
    public void setNroHabitacion(String nroHabitacion) { this.nroHabitacion = nroHabitacion; }
    public String getCodigoCategoria() { return codigoCategoria; }
    public void setCodigoCategoria(String codigoCategoria) { this.codigoCategoria = codigoCategoria; }
    public Integer getCapacidadMaxima() { return capacidadMaxima; }
    public void setCapacidadMaxima(Integer capacidadMaxima) { this.capacidadMaxima = capacidadMaxima; }
}

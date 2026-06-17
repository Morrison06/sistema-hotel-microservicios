package com.hotel.hotel.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;

@Entity
@Table(name = "hoteles", indexes = @Index(name = "idx_cod_ciudad", columnList = "cod_ciudad"))
public class Hotel {
    @Id
    @Column(name = "codigo_hotel", length = 10, nullable = false)
    private String codigoHotel;

    @Column(name = "descripcion", length = 100, nullable = false)
    private String descripcion;

    @Column(name = "cod_ciudad", length = 10, nullable = false)
    private String codCiudad;

    public Hotel() {}

    public Hotel(String codigoHotel, String descripcion, String codCiudad) {
        this.codigoHotel = codigoHotel;
        this.descripcion = descripcion;
        this.codCiudad = codCiudad;
    }

    public String getCodigoHotel() { return codigoHotel; }
    public void setCodigoHotel(String codigoHotel) { this.codigoHotel = codigoHotel; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getCodCiudad() { return codCiudad; }
    public void setCodCiudad(String codCiudad) { this.codCiudad = codCiudad; }
}

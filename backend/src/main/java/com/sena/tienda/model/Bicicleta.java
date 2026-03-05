package com.sena.tienda.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

/**
 * ENTIDAD: Bicicleta
 * Tabla: bicicleta
 *
 * Columnas según diagrama:
 *   id_bicicleta  BIGINT        PK AUTO_INCREMENT
 *   codigo        VARCHAR(50)   único
 *   modelo        VARCHAR(100)
 *   marca         VARCHAR(100)
 *   precio        DECIMAL(10,2)
 *   tipo          VARCHAR(50)
 */
@Entity
@Table(name = "bicicleta")
public class Bicicleta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_bicicleta")
    private Long idBicicleta;

    @Column(name = "codigo", nullable = false, unique = true, length = 50)
    private String codigo;

    @Column(name = "modelo", nullable = false, length = 100)
    private String modelo;

    @Column(name = "marca", nullable = false, length = 100)
    private String marca;

    @Column(name = "precio", nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(name = "tipo", nullable = false, length = 50)
    private String tipo;

    // ========================== CONSTRUCTORES ==========================

    public Bicicleta() {}

    public Bicicleta(String codigo, String modelo, String marca, BigDecimal precio, String tipo) {
        this.codigo = codigo;
        this.modelo = modelo;
        this.marca  = marca;
        this.precio = precio;
        this.tipo   = tipo;
    }

    // ========================== GETTERS Y SETTERS ==========================

    public Long getIdBicicleta()             { return idBicicleta; }
    public void setIdBicicleta(Long v)       { this.idBicicleta = v; }

    public String getCodigo()                { return codigo; }
    public void setCodigo(String v)          { this.codigo = v; }

    public String getModelo()                { return modelo; }
    public void setModelo(String v)          { this.modelo = v; }

    public String getMarca()                 { return marca; }
    public void setMarca(String v)           { this.marca = v; }

    public BigDecimal getPrecio()            { return precio; }
    public void setPrecio(BigDecimal v)      { this.precio = v; }

    public String getTipo()                  { return tipo; }
    public void setTipo(String v)            { this.tipo = v; }

    @Override
    public String toString() {
        return "Bicicleta{idBicicleta=" + idBicicleta +
                ", codigo='" + codigo + "', marca='" + marca +
                "', modelo='" + modelo + "', tipo='" + tipo +
                "', precio=" + precio + "}";
    }
}
package com.agrofinca.backend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "venta")
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_venta")
    private Integer idVenta;

    @Column(name = "fecha_venta", nullable = false)
    private LocalDate fechaVenta;

    @Column(name = "cantidad_cafe", nullable = false, precision = 10, scale = 2)
    private BigDecimal cantidadCafe;

    @Column(name = "valor_venta", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorVenta;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "usuario_id_usuario", nullable = false)
    private Usuario usuario;

    public Venta() {}

    public Venta(Integer idVenta, LocalDate fechaVenta, BigDecimal cantidadCafe, BigDecimal valorVenta, Usuario usuario) {
        this.idVenta = idVenta;
        this.fechaVenta = fechaVenta;
        this.cantidadCafe = cantidadCafe;
        this.valorVenta = valorVenta;
        this.usuario = usuario;
    }

    public Integer getIdVenta() { return idVenta; }
    public void setIdVenta(Integer idVenta) { this.idVenta = idVenta; }

    public LocalDate getFechaVenta() { return fechaVenta; }
    public void setFechaVenta(LocalDate fechaVenta) { this.fechaVenta = fechaVenta; }

    public BigDecimal getCantidadCafe() { return cantidadCafe; }
    public void setCantidadCafe(BigDecimal cantidadCafe) { this.cantidadCafe = cantidadCafe; }

    public BigDecimal getValorVenta() { return valorVenta; }
    public void setValorVenta(BigDecimal valorVenta) { this.valorVenta = valorVenta; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
}

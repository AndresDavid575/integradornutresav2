package com.example.NutreAppBack2.models.mercadeo;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "canjes")
public class Canje {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "fecha_canje", nullable = false)
    private LocalDate fechaCanje;

    @Column(name = "puntos_usados", nullable = false)
    private Integer puntosUsados;

    @ManyToOne
    @JoinColumn(name = "id_cuenta_fidelizacion", nullable = false)
    @JsonBackReference(value = "cuentafidelizacion-canje")
    private CuentaFidelizacion cuentaFidelizacion;

    public Canje() {
    }

    public Canje(LocalDate fechaCanje, Integer puntosUsados, CuentaFidelizacion cuentaFidelizacion) {
        this.fechaCanje = fechaCanje;
        this.puntosUsados = puntosUsados;
        this.cuentaFidelizacion = cuentaFidelizacion;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDate getFechaCanje() {
        return fechaCanje;
    }

    public void setFechaCanje(LocalDate fechaCanje) {
        this.fechaCanje = fechaCanje;
    }

    public Integer getPuntosUsados() {
        return puntosUsados;
    }

    public void setPuntosUsados(Integer puntosUsados) {
        this.puntosUsados = puntosUsados;
    }

    public CuentaFidelizacion getCuentaFidelizacion() {
        return cuentaFidelizacion;
    }

    public void setCuentaFidelizacion(CuentaFidelizacion cuentaFidelizacion) {
        this.cuentaFidelizacion = cuentaFidelizacion;
    }
}
package com.revisiones.review.Model.Entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String numero_recibo;

    private String medio_pago;

    private double total;

    private Date fecha;

    public Venta() {
    }

    public Venta(String numero_recibo, String medio_pago, double total, Date fecha) {
        this.numero_recibo = numero_recibo;
        this.medio_pago = medio_pago;
        this.total = total;
        this.fecha = fecha;
    }

    public void setNumero_recibo(String numero_recibo) {
        this.numero_recibo = numero_recibo;
    }

    public void setMedio_pago(String medio_pago) {
        this.medio_pago = medio_pago;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public long getId() {
        return id;
    }

    public String getNumero_recibo() {
        return numero_recibo;
    }

    public String getMedio_pago() {
        return medio_pago;
    }

    public double getTotal() {
        return total;
    }

    public Date getFecha() {
        return fecha;
    }

}

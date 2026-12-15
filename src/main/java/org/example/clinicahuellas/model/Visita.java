package org.example.clinicahuellas.model;

import java.time.LocalDate;

public class Visita {
    private final int id;
    private LocalDate fecha;
    private String motivo;
    private double importe;

    public Visita(int id, LocalDate fecha, String motivo, double importe) {
        this.id = id;
        this.fecha = fecha;
        this.motivo = motivo;
        this.importe = importe;
    }

    public int getId() {
        return id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }
}
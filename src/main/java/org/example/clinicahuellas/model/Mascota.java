package org.example.clinicahuellas.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

public class Mascota {
    private final int id;
    private String nombre;
    private String especie;
    private LocalDate fechaNacimiento;
    private String nombreDueno;
    private String telefonoDueno;
    private LocalDate ultimaVisita;
    private final ObservableList<Visita> visitas = FXCollections.observableArrayList();

    public Mascota(int id, String nombre, String especie, LocalDate fechaNacimiento,
                   String nombreDueno, String telefonoDueno) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.fechaNacimiento = fechaNacimiento;
        this.nombreDueno = nombreDueno;
        this.telefonoDueno = telefonoDueno;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getNombreDueno() {
        return nombreDueno;
    }

    public void setNombreDueno(String nombreDueno) {
        this.nombreDueno = nombreDueno;
    }

    public String getTelefonoDueno() {
        return telefonoDueno;
    }

    public void setTelefonoDueno(String telefonoDueno) {
        this.telefonoDueno = telefonoDueno;
    }

    public LocalDate getUltimaVisita() {
        return ultimaVisita;
    }

    public ObservableList<Visita> getVisitas() {
        return visitas;
    }

    public void agregarVisita(Visita visita) {
        visitas.add(visita);
        if (ultimaVisita == null || (visita.getFecha() != null && visita.getFecha().isAfter(ultimaVisita))) {
            ultimaVisita = visita.getFecha();
        }
    }

    public double getTotalFacturado() {
        double total = 0.0;
        for (Visita v : visitas) {
            total += v.getImporte();
        }
        return total;
    }
}
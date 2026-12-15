package org.example.clinicahuellas.data;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.clinicahuellas.model.Mascota;
import org.example.clinicahuellas.model.Visita;

import java.time.LocalDate;

public class ClinicaRepository {
    private static final ClinicaRepository INSTANCE = new ClinicaRepository();
    private final ObservableList<Mascota> mascotas = FXCollections.observableArrayList();
    private int siguienteIdMascota = 1;
    private int siguienteIdVisita = 1;

    private ClinicaRepository() {
        cargarDatosEjemplo();
    }

    public static ClinicaRepository getInstance() {
        return INSTANCE;
    }

    public ObservableList<Mascota> getMascotas() {
        return mascotas;
    }

    public void agregarMascota(String nombre, String especie, LocalDate fechaNacimiento,
                               String nombreDueno, String telefonoDueno) {
        Mascota mascota = new Mascota(
                siguienteIdMascota++,
                nombre,
                especie,
                fechaNacimiento,
                nombreDueno,
                telefonoDueno
        );
        mascotas.add(mascota);
    }

    public void eliminarMascota(Mascota mascota) {
        mascotas.remove(mascota);
    }

    public void registrarVisita(Mascota mascota, LocalDate fecha, String motivo, double importe) {
        Visita visita = new Visita(siguienteIdVisita++, fecha, motivo, importe);
        mascota.agregarVisita(visita);
    }

    public double getTotalFacturadoClinica() {
        double total = 0.0;
        for (Mascota m : mascotas) {
            total += m.getTotalFacturado();
        }
        return total;
    }

    private void cargarDatosEjemplo() {
        agregarMascota("Toby", "Perro", LocalDate.of(2021, 4, 12), "Laura Gómez", "611223344");
        registrarVisita(mascotas.get(0), LocalDate.of(2026, 2, 10), "Vacunación anual", 45.0);
        registrarVisita(mascotas.get(0), LocalDate.of(2026, 3, 2), "Revisión general", 30.0);

        agregarMascota("Misu", "Gato", LocalDate.of(2022, 9, 5), "Carlos Ruiz", "622334455");
        registrarVisita(mascotas.get(1), LocalDate.of(2026, 1, 20), "Desparasitación", 25.0);

        agregarMascota("Pippo", "Conejo", LocalDate.of(2023, 6, 18), "Sofía Martín", "633445566");
        registrarVisita(mascotas.get(2), LocalDate.of(2026, 2, 25), "Corte de uñas y revisión", 22.5);

        agregarMascota("Rocky", "Perro", LocalDate.of(2019, 11, 2), "David Pérez", "644556677");
        agregarMascota("Luna", "Gato", LocalDate.of(2020, 7, 30), "Elena Navarro", "655667788");
        agregarMascota("Tambor", "Conejo", LocalDate.of(2024, 1, 14), "Miguel Torres", "666778899");
    }
}
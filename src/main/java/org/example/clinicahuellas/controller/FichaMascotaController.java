package org.example.clinicahuellas.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import org.example.clinicahuellas.data.ClinicaRepository;
import org.example.clinicahuellas.model.Mascota;
import org.example.clinicahuellas.model.Visita;

import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class FichaMascotaController {

    @FXML private ImageView imgLogo;
    @FXML private Label lblAlumno;
    @FXML private Label lblNombreMascota;
    @FXML private Label lblDatosMascota;
    @FXML private TableView<Visita> tablaVisitas;
    @FXML private TableColumn<Visita, String> colFecha;
    @FXML private TableColumn<Visita, String> colMotivo;
    @FXML private TableColumn<Visita, String> colImporte;
    @FXML private DatePicker dpFechaVisita;
    @FXML private TextField txtMotivo;
    @FXML private TextField txtImporte;
    @FXML private Label lblErrorVisita;
    @FXML private Label lblNumVisitas;
    @FXML private Label lblCosteTotal;

    private final ClinicaRepository repo = ClinicaRepository.getInstance();
    private final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private Mascota mascota;

    @FXML
    public void initialize() {
        URL logoUrl = getClass().getResource("/org/example/clinicahuellas/logo.png");
        if (logoUrl != null) {
            imgLogo.setImage(new Image(logoUrl.toExternalForm()));
        }

        dpFechaVisita.setValue(LocalDate.now());

        colFecha.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue().getFecha() == null ? "" : c.getValue().getFecha().format(formato)
        ));
        colMotivo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMotivo()));
        colImporte.setCellValueFactory(c -> new SimpleStringProperty(
                String.format(Locale.forLanguageTag("es-ES"), "%.2f €", c.getValue().getImporte())
        ));
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
        tablaVisitas.setItems(mascota.getVisitas());
        actualizarFicha();
    }

    private void actualizarFicha() {
        if (mascota == null) return;

        lblNombreMascota.setText(mascota.getNombre() + " (" + mascota.getEspecie() + ")");
        String nac = mascota.getFechaNacimiento() == null ? "-" : mascota.getFechaNacimiento().format(formato);
        String ult = mascota.getUltimaVisita() == null ? "Sin visitas" : mascota.getUltimaVisita().format(formato);

        lblDatosMascota.setText(
                "Nacimiento: " + nac +
                        " | Dueño: " + mascota.getNombreDueno() +
                        " | Teléfono: " + (mascota.getTelefonoDueno().isEmpty() ? "-" : mascota.getTelefonoDueno()) +
                        " | Última visita: " + ult
        );

        lblNumVisitas.setText("Número de visitas: " + mascota.getVisitas().size());
        lblCosteTotal.setText(String.format(
                Locale.forLanguageTag("es-ES"), "Coste total: %.2f €", mascota.getTotalFacturado()
        ));
    }

    @FXML
    private void registrarVisita() {
        if (mascota == null) return;

        LocalDate fecha = dpFechaVisita.getValue();
        String motivo = txtMotivo.getText().trim();
        String importeStr = txtImporte.getText().trim().replace(",", ".");

        if (fecha == null || motivo.isEmpty() || importeStr.isEmpty()) {
            lblErrorVisita.setText("Completa fecha, motivo e importe.");
            return;
        }

        double importe;
        try {
            importe = Double.parseDouble(importeStr);
            if (importe < 0) {
                lblErrorVisita.setText("El importe no puede ser negativo.");
                return;
            }
        } catch (NumberFormatException e) {
            lblErrorVisita.setText("Importe no válido.");
            return;
        }

        lblErrorVisita.setText("");
        repo.registrarVisita(mascota, fecha, motivo, importe);
        txtMotivo.clear();
        txtImporte.clear();
        dpFechaVisita.setValue(LocalDate.now());
        actualizarFicha();
    }

    @FXML
    private void cerrar() {
        Stage stage = (Stage) lblNombreMascota.getScene().getWindow();
        stage.close();
    }
}
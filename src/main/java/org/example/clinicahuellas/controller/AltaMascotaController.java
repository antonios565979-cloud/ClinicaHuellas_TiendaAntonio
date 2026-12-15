package org.example.clinicahuellas.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import org.example.clinicahuellas.data.ClinicaRepository;

import java.net.URL;
import java.time.LocalDate;

public class AltaMascotaController {

    @FXML private ImageView imgLogo;
    @FXML private Label lblAlumno;
    @FXML private TextField txtNombre;
    @FXML private ComboBox<String> cmbEspecie;
    @FXML private DatePicker dpFechaNacimiento;
    @FXML private TextField txtDueno;
    @FXML private TextField txtTelefono;
    @FXML private Label lblError;

    private final ClinicaRepository repo = ClinicaRepository.getInstance();

    @FXML
    public void initialize() {
        URL logoUrl = getClass().getResource("/org/example/clinicahuellas/logo.png");
        if (logoUrl != null) {
            imgLogo.setImage(new Image(logoUrl.toExternalForm()));
        }

        cmbEspecie.getItems().addAll("Perro", "Gato", "Conejo", "Ave");
        dpFechaNacimiento.setValue(LocalDate.now());

        txtTelefono.textProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal.matches("\\d*")) {
                txtTelefono.setText(newVal.replaceAll("\\D", ""));
            }
        });
    }

    @FXML
    private void guardar() {
        String nombre = txtNombre.getText().trim();
        String especie = cmbEspecie.getValue() == null ? "" : cmbEspecie.getValue().trim();
        String dueno = txtDueno.getText().trim();
        String telefono = txtTelefono.getText().trim();
        LocalDate fechaNac = dpFechaNacimiento.getValue();

        if (nombre.isEmpty() || especie.isEmpty() || dueno.isEmpty()) {
            lblError.setText("Nombre, especie y dueño son obligatorios.");
            return;
        }

        if (!telefono.isEmpty() && !telefono.matches("\\d+")) {
            lblError.setText("El teléfono solo admite números.");
            return;
        }

        repo.agregarMascota(nombre, especie, fechaNac, dueno, telefono);
        cerrar();
    }

    @FXML
    private void cancelar() {
        cerrar();
    }

    private void cerrar() {
        Stage stage = (Stage) txtNombre.getScene().getWindow();
        stage.close();
    }
}
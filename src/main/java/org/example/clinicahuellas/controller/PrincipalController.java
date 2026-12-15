package org.example.clinicahuellas.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.clinicahuellas.data.ClinicaRepository;
import org.example.clinicahuellas.model.Mascota;

import java.net.URL;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class PrincipalController {

    @FXML private ImageView imgLogo;
    @FXML private Label lblAlumno;
    @FXML private TextField txtBuscar;
    @FXML private ComboBox<String> cmbEspecie;
    @FXML private TableView<Mascota> tablaMascotas;
    @FXML private TableColumn<Mascota, String> colNombre;
    @FXML private TableColumn<Mascota, String> colEspecie;
    @FXML private TableColumn<Mascota, String> colDueno;
    @FXML private Label lblResumenEspecies;
    @FXML private Label lblTotalFacturado;

    private final ClinicaRepository repo = ClinicaRepository.getInstance();
    private FilteredList<Mascota> listaFiltrada;

    @FXML
    public void initialize() {
        URL logoUrl = getClass().getResource("/org/example/clinicahuellas/logo.png");
        if (logoUrl != null) {
            imgLogo.setImage(new Image(logoUrl.toExternalForm()));
        }

        colNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombre()));
        colEspecie.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEspecie()));
        colDueno.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombreDueno()));

        listaFiltrada = new FilteredList<>(repo.getMascotas(), m -> true);
        tablaMascotas.setItems(listaFiltrada);

        cargarEspecies();
        txtBuscar.textProperty().addListener((obs, a, b) -> filtrar());
        cmbEspecie.valueProperty().addListener((obs, a, b) -> filtrar());

        actualizarResumen();
    }

    private void cargarEspecies() {
        cmbEspecie.getItems().setAll("Todas", "Perro", "Gato", "Conejo", "Ave");
        cmbEspecie.setValue("Todas");
    }

    private void filtrar() {
        String texto = txtBuscar.getText() == null ? "" : txtBuscar.getText().trim().toLowerCase();
        String especie = cmbEspecie.getValue();

        listaFiltrada.setPredicate(m -> {
            boolean okNombre = texto.isEmpty() || m.getNombre().toLowerCase().contains(texto);
            boolean okEspecie = especie == null || "Todas".equals(especie) || m.getEspecie().equalsIgnoreCase(especie);
            return okNombre && okEspecie;
        });
    }

    private void actualizarResumen() {
        Map<String, Integer> porEspecie = new HashMap<>();
        for (Mascota m : repo.getMascotas()) {
            porEspecie.put(m.getEspecie(), porEspecie.getOrDefault(m.getEspecie(), 0) + 1);
        }

        StringBuilder texto = new StringBuilder();
        for (Map.Entry<String, Integer> e : porEspecie.entrySet()) {
            texto.append("• ").append(e.getKey()).append(": ").append(e.getValue()).append("\n");
        }
        lblResumenEspecies.setText(texto.toString().trim());
        lblTotalFacturado.setText(String.format(Locale.forLanguageTag("es-ES"), "%.2f €", repo.getTotalFacturadoClinica()));
    }

    @FXML
    private void abrirAlta() {
        abrirVentana("/org/example/clinicahuellas/alta.fxml", "Alta de mascota", null);
        actualizarResumen();
        tablaMascotas.refresh();
    }

    @FXML
    private void abrirFicha() {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            alerta(Alert.AlertType.INFORMATION, "Selecciona una mascota.");
            return;
        }
        abrirVentana("/org/example/clinicahuellas/ficha.fxml", "Ficha de mascota", seleccionada);
        actualizarResumen();
        tablaMascotas.refresh();
    }

    @FXML
    private void eliminarMascota() {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            alerta(Alert.AlertType.INFORMATION, "Selecciona una mascota para eliminar.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setHeaderText("¿Borrar mascota?");
        confirm.setContentText("Se eliminará a " + seleccionada.getNombre() + ".");
        if (confirm.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            repo.eliminarMascota(seleccionada);
            actualizarResumen();
        }
    }

    private void abrirVentana(String fxml, String titulo, Mascota mascota) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Parent root = loader.load();

            if (mascota != null && loader.getController() instanceof FichaMascotaController ficha) {
                ficha.setMascota(mascota);
            }

            Stage stage = new Stage();
            stage.setTitle(titulo);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root));
            stage.showAndWait();
        } catch (Exception e) {
            alerta(Alert.AlertType.ERROR, "No se pudo abrir la ventana: " + titulo);
        }
    }

    private void alerta(Alert.AlertType tipo, String mensaje) {
        Alert alert = new Alert(tipo, mensaje);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}
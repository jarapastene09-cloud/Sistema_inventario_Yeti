package com.mycompany.sistemaarriendoequiposyeti.controller;

import com.mycompany.sistemaarriendoequiposyeti.dao.PersistenciaException;
import com.mycompany.sistemaarriendoequiposyeti.model.Equipo;
import com.mycompany.sistemaarriendoequiposyeti.repository.EquipoRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class EquiposViewController {
    @FXML private TextField txtBuscar;
    @FXML private TableView<Equipo> tabla;
    @FXML private TableColumn<Equipo, String> colCodigo, colTipo, colMarca, colModelo, colCliente, colEstado, colCosto;
    @FXML private Label lblMensaje, lblConteo;
    private final EquipoRepository repository = new EquipoRepository();
    private final ObservableList<Equipo> equipos = FXCollections.observableArrayList();
    private final FilteredList<Equipo> filtrados = new FilteredList<>(equipos);

    @FXML
    private void initialize() {
        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colMarca.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMarca()));
        colModelo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getModelo()));
        colCliente.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCliente().getNombreCompleto()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado().getEtiqueta()));
        colCosto.setCellValueFactory(c -> new SimpleStringProperty(NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL")).format(c.getValue().calcularCostoDiario())));
        tabla.setItems(filtrados);
        cargarTabla();
    }

    @FXML private void onBuscar() { filtrar(txtBuscar.getText()); }
    @FXML private void onNuevo() { abrirFormulario(null); }
    @FXML private void onEditar() { Equipo e = seleccionado(); if (e != null) abrirFormulario(e); }
    @FXML private void onArrendar() { cambiarEstado(true); }
    @FXML private void onDevolver() { cambiarEstado(false); }

    @FXML
    private void onEliminar() {
        Equipo equipo = seleccionado();
        if (equipo == null) return;
        try {
            repository.eliminar(equipo.getId());
            cargarTabla();
            mostrar("Equipo eliminado correctamente.", false);
        } catch (PersistenciaException e) { mostrar(e.getMessage(), true); }
    }

    private void cambiarEstado(boolean arrendar) {
        Equipo equipo = seleccionado();
        if (equipo == null) return;
        try {
            if (arrendar) equipo.registrarArriendo(); else equipo.registrarDevolucion();
            repository.actualizar(equipo);
            cargarTabla();
            mostrar(arrendar ? "Arriendo registrado." : "Devolución registrada.", false);
        } catch (IllegalArgumentException | IllegalStateException | PersistenciaException e) {
            cargarTabla();
            mostrar(e.getMessage(), true);
        }
    }

    private void abrirFormulario(Equipo equipo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/mycompany/sistemaarriendoequiposyeti/view/Equipo-form.fxml"));
            Parent root = loader.load();
            ((EquipoFormController) loader.getController()).configurar(repository, equipo, this::cargarTabla);
            Stage stage = new Stage();
            stage.initOwner(tabla.getScene().getWindow());
            stage.setTitle(equipo == null ? "Nuevo equipo | Yeti" : "Editar equipo | Yeti");
            Scene scene = new Scene(root);
            scene.getStylesheets().add(getClass().getResource("/com/mycompany/sistemaarriendoequiposyeti/view/yeti.css").toExternalForm());
            stage.setScene(scene);
            stage.setWidth(960);
            stage.setHeight(600);
            stage.centerOnScreen();
            stage.showAndWait();
        } catch (IOException | PersistenciaException e) { mostrar("No se pudo abrir el formulario: " + e.getMessage(), true); }
    }

    private void cargarTabla() {
        try {
            List<Equipo> datos = repository.obtenerEquipos();
            lblMensaje.setText("");
            equipos.setAll(datos);
            lblConteo.setText(datos.size() + (datos.size() == 1 ? " equipo" : " equipos"));
            if (datos.isEmpty()) mostrar("Conexión correcta. La base de datos no contiene equipos.", false);
        } catch (PersistenciaException e) {
            equipos.clear();
            lblConteo.setText("Sin conexión");
            mostrar(e.getMessage(), true);
        }
    }

    private void filtrar(String texto) {
        String criterio = texto == null ? "" : texto.trim().toLowerCase();
        filtrados.setPredicate(e -> (e.getCodigo() + " " + e.getTipo() + " " + e.getMarca() + " " + e.getModelo()).toLowerCase().contains(criterio));
    }

    private Equipo seleccionado() {
        Equipo equipo = tabla.getSelectionModel().getSelectedItem();
        if (equipo == null) mostrar("Selecciona un equipo de la tabla.", true);
        return equipo;
    }

    private void mostrar(String mensaje, boolean error) {
        lblMensaje.setText(mensaje);
        lblMensaje.setStyle(error ? "-fx-background-color: #fbeeee; -fx-text-fill: #8a1f1f; -fx-padding: 8;" : "-fx-background-color: #e5f1f7; -fx-text-fill: #234b66; -fx-padding: 8;");
    }
}
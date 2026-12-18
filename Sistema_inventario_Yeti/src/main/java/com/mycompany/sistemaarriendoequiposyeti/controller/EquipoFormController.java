package com.mycompany.sistemaarriendoequiposyeti.controller;

import com.mycompany.sistemaarriendoequiposyeti.dao.PersistenciaException;
import com.mycompany.sistemaarriendoequiposyeti.model.Cliente;
import com.mycompany.sistemaarriendoequiposyeti.model.Equipo;
import com.mycompany.sistemaarriendoequiposyeti.model.Esqui;
import com.mycompany.sistemaarriendoequiposyeti.model.EstadoEquipo;
import com.mycompany.sistemaarriendoequiposyeti.model.Snowboard;
import com.mycompany.sistemaarriendoequiposyeti.repository.EquipoRepository;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class EquipoFormController {
    @FXML private Label lblTitulo;
    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private ComboBox<String> cbEstado;
    @FXML private CheckBox chkCasco;
    @FXML private VBox boxEsqui;
    @FXML private ComboBox<String> cbTipoEsqui;
    @FXML private CheckBox chkGuantes;
    @FXML private VBox boxSnowboard;
    @FXML private ComboBox<String> cbTipoSnowboard;
    @FXML private CheckBox chkMunequeras;
    @FXML private ComboBox<Cliente> cbCliente;
    @FXML private CheckBox checkboxNuevoCliente;
    @FXML private GridPane gridCliente;
    @FXML private TextField txtRut;
    @FXML private TextField txtNombre;
    @FXML private TextField txtTelefono;
    @FXML private Label lblMensaje;
    @FXML private Button btnGuardar;
    private EquipoRepository repository;
    private Equipo enEdicion;
    private Runnable alGuardar;

    @FXML
    private void initialize() {
        lblMensaje.managedProperty().bind(lblMensaje.visibleProperty());
        lblMensaje.visibleProperty().bind(lblMensaje.textProperty().isNotEmpty());
        cbTipo.setItems(FXCollections.observableArrayList(Esqui.TIPO, Snowboard.TIPO));
        cbEstado.setItems(FXCollections.observableArrayList("Disponible", "Arrendado", "Devuelto"));
        cbTipoEsqui.setItems(FXCollections.observableArrayList("Estándar", "Performance"));
        cbTipoSnowboard.setItems(FXCollections.observableArrayList("All-Mountain", "Freestyle"));
        cbTipo.valueProperty().addListener((obs, anterior, actual) -> actualizarTipo());
        checkboxNuevoCliente.selectedProperty().addListener((obs, anterior, actual) -> actualizarClienteNuevo());
        actualizarTipo();
        actualizarClienteNuevo();
    }

    public void configurar(EquipoRepository repository, Equipo equipo, Runnable alGuardar) throws PersistenciaException {
        this.repository = repository;
        this.enEdicion = equipo;
        this.alGuardar = alGuardar;
        cbCliente.setItems(FXCollections.observableArrayList(repository.obtenerClientes()));
        if (equipo != null) cargarEquipo(equipo);
    }

    private void cargarEquipo(Equipo equipo) {
        lblTitulo.setText("Editar equipo " + equipo.getCodigo());
        btnGuardar.setText("Guardar cambios");
        cbTipo.setValue(equipo.getTipo());
        cbTipo.setDisable(true);
        txtCodigo.setText(equipo.getCodigo());
        txtCodigo.setDisable(true);
        txtMarca.setText(equipo.getMarca());
        txtModelo.setText(equipo.getModelo());
        cbEstado.setValue(equipo.getEstado().getEtiqueta());
        cbEstado.setDisable(true);
        chkCasco.setSelected(equipo.isIncluyeCasco());
        if (equipo instanceof Esqui) {
            Esqui esqui = (Esqui) equipo;
            cbTipoEsqui.setValue(esqui.getTipoEsqui());
            chkGuantes.setSelected(esqui.isIncluyeGuantes());
        } else {
            Snowboard snowboard = (Snowboard) equipo;
            cbTipoSnowboard.setValue(snowboard.getTipoSnowboard());
            chkMunequeras.setSelected(snowboard.isIncluyeMunequeras());
        }
        cbCliente.setValue(cbCliente.getItems().stream().filter(c -> c.getId() == equipo.getCliente().getId()).findFirst().orElse(null));
    }

    @FXML
    private void onGuardar() {
        try {
            Cliente cliente = obtenerCliente();
            Equipo equipo = crearEquipo(cliente);
            if (enEdicion == null) validarCodigoLibre(equipo.getCodigo());
            if (checkboxNuevoCliente.isSelected()) guardarClienteNuevo(cliente);
            if (enEdicion == null) repository.registrar(equipo); else {
                equipo.setId(enEdicion.getId());
                repository.actualizar(equipo);
            }
            if (alGuardar != null) alGuardar.run();
            cerrar();
        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarError(e.getMessage());
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    private Cliente obtenerCliente() throws PersistenciaException {
        if (!checkboxNuevoCliente.isSelected()) {
            Cliente cliente = cbCliente.getValue();
            if (cliente == null) throw new IllegalArgumentException("Selecciona un cliente o registra uno nuevo.");
            return cliente;
        }
        return new Cliente(
        Integer.parseInt(txtRut.getText().trim()),
        txtNombre.getText(),
        txtTelefono.getText()
);
    }

        private void guardarClienteNuevo(Cliente nuevo)
            throws PersistenciaException {
        for (Cliente existente : repository.obtenerClientes()) {
            if (existente.getRut() != nuevo.getRut()) {
                continue;
            }

            boolean mismosDatos =
                    existente.getNombreCompleto()
                            .equalsIgnoreCase(nuevo.getNombreCompleto())
                    && existente.getTelefono()
                            .equals(nuevo.getTelefono());

            if (!mismosDatos) {
                throw new IllegalArgumentException(
                        "Ese RUT ya está registrado. Desmarca "
                        + "“Registrar cliente nuevo” y selecciónalo de la lista."
                );
            }

            return;
        }

    repository.guardarCliente(nuevo);
}

    private Equipo crearEquipo(Cliente cliente) {
        String tipo = cbTipo.getValue();
        if (tipo == null) throw new IllegalArgumentException("Selecciona el tipo de equipo.");
        EstadoEquipo estado = enEdicion == null ? EstadoEquipo.DISPONIBLE : EstadoEquipo.desdeEtiqueta(cbEstado.getValue());
        if (Esqui.TIPO.equals(tipo)) {
            return new Esqui(txtCodigo.getText(), txtMarca.getText(), txtModelo.getText(), chkCasco.isSelected(), cbTipoEsqui.getValue(), chkGuantes.isSelected(), estado, cliente);
        }
        return new Snowboard(txtCodigo.getText(), txtMarca.getText(), txtModelo.getText(), chkCasco.isSelected(), cbTipoSnowboard.getValue(), chkMunequeras.isSelected(), estado, cliente);
    }

    @FXML
    private void onCancelar() { cerrar(); }

    private void actualizarTipo() {
        boolean esqui = Esqui.TIPO.equals(cbTipo.getValue());
        boxEsqui.setVisible(esqui);
        boxEsqui.setManaged(esqui);
        boxSnowboard.setVisible(Snowboard.TIPO.equals(cbTipo.getValue()));
        boxSnowboard.setManaged(Snowboard.TIPO.equals(cbTipo.getValue()));
    }

    private void actualizarClienteNuevo() {
        boolean nuevo = checkboxNuevoCliente.isSelected();
        gridCliente.setVisible(nuevo);
        gridCliente.setManaged(nuevo);
        cbCliente.setDisable(nuevo);
    }

    private void mostrarError(String mensaje) {
        lblMensaje.setText(mensaje == null ? "No fue posible completar la operación." : mensaje);
        lblMensaje.setStyle("-fx-background-color: #fbeeee; -fx-text-fill: #8a1f1f; -fx-padding: 8;");
    }

    private void cerrar() { ((Stage) btnGuardar.getScene().getWindow()).close(); }
    
    private void validarCodigoLibre(String codigo)
            throws PersistenciaException {
        boolean existe = repository.obtenerEquipos().stream()
                .anyMatch(e -> e.getCodigo().equalsIgnoreCase(codigo));

        if (existe) {
            throw new IllegalArgumentException(
                    "Ya existe un equipo con el código " + codigo + "."
            );
        }
    }
}



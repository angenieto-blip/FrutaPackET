package cl.empresa.frutapackett.controller;

import cl.empresa.frutapackett.dao.AgricultorDAO;
import cl.empresa.frutapackett.dao.LoteFrutaDAO;
import cl.empresa.frutapackett.model.*;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.time.LocalDate;

public class Controller {

    // --- PESTAÑA 1: LOTES DE FRUTA ---
    @FXML private TextField txtCodigoLote;
    @FXML private ComboBox<String> cmbTipoFruta;
    @FXML private TextField txtKilos;
    @FXML private ComboBox<String> cmbCalibre;
    @FXML private DatePicker dpFechaIngreso;
    @FXML private ComboBox<Agricultor> cmbAgricultor;
    @FXML private CheckBox chkSag;

    @FXML private Label lblExtra1;
    @FXML private TextField txtExtra1;
    @FXML private CheckBox chkExtra2;
    @FXML private Label lblExtra2Texto;
    @FXML private TextField txtExtra2Texto;

    @FXML private TableView<LoteFruta> tblLotes;
    @FXML private TableColumn<LoteFruta, String> colCodigo;
    @FXML private TableColumn<LoteFruta, String> colFruta;
    @FXML private TableColumn<LoteFruta, String> colCalibre;
    @FXML private TableColumn<LoteFruta, Number> colKilos;
    @FXML private TableColumn<LoteFruta, String> colAgricultor;
    @FXML private TableColumn<LoteFruta, String> colEstado;
    @FXML private TableColumn<LoteFruta, Number> colCosto;
    @FXML private Label lblResumen;

    // --- PESTAÑA 2: AGRICULTORES ---
    @FXML private TextField txtRutAgr;
    @FXML private TextField txtNombreAgr;
    @FXML private TextField txtComunaAgr;
    @FXML private TextField txtTelefonoAgr;
    @FXML private TableView<Agricultor> tblAgricultores;
    @FXML private TableColumn<Agricultor, Number> colIdAgr;
    @FXML private TableColumn<Agricultor, String> colRutAgr;
    @FXML private TableColumn<Agricultor, String> colNombreAgr;
    @FXML private TableColumn<Agricultor, String> colComunaAgr;
    @FXML private TableColumn<Agricultor, String> colTelefonoAgr;

    private final AgricultorDAO agricultorDAO = new AgricultorDAO();
    private final LoteFrutaDAO loteFrutaDAO = new LoteFrutaDAO();
    private final ObservableList<LoteFruta> listaLotes = FXCollections.observableArrayList();
    private final ObservableList<Agricultor> listaAgricultores = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Configurar Lotes
        cmbTipoFruta.setItems(FXCollections.observableArrayList("Manzana", "Pera", "Cereza"));
        cmbTipoFruta.setValue("Manzana");

        cmbCalibre.setItems(FXCollections.observableArrayList("XL", "L", "M"));
        cmbCalibre.setValue("XL");

        dpFechaIngreso.setValue(LocalDate.now());
        actualizarCamposFruta();

        colCodigo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCodigoLote()));
        colFruta.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTipoFruta()));
        colCalibre.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCalibre()));
        colKilos.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().getPesoKg()));
        colAgricultor.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getAgricultor().getNombre()));
        colEstado.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEstado()));
        colCosto.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().calcularCostoPacking()));
        tblLotes.setItems(listaLotes);

        // Configurar Agricultores
        colIdAgr.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getIdAgricultor()));
        colRutAgr.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getRut()));
        colNombreAgr.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNombre()));
        colComunaAgr.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getComuna()));
        colTelefonoAgr.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTelefono()));
        tblAgricultores.setItems(listaAgricultores);

        cargarDatosDesdeBD();
    }

    private void cargarDatosDesdeBD() {
        try {
            listaAgricultores.setAll(agricultorDAO.listarTodos());
            cmbAgricultor.setItems(listaAgricultores);
            if (!cmbAgricultor.getItems().isEmpty()) {
                cmbAgricultor.getSelectionModel().selectFirst();
            }
            listaLotes.setAll(loteFrutaDAO.listarTodos());
            actualizarResumen();
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", e.getMessage());
        }
    }

    // --- ACCIONES DE LOTES ---

    @FXML
    public void actualizarCamposFruta() {
        String tipo = cmbTipoFruta.getValue();
        if ("Manzana".equals(tipo)) {
            lblExtra1.setText("Variedad:");
            txtExtra1.setPromptText("Ej: Pink Lady");
            chkExtra2.setText("Fruta Encerada");
            chkExtra2.setVisible(true);
            lblExtra2Texto.setVisible(false);
            txtExtra2Texto.setVisible(false);
        } else if ("Pera".equals(tipo)) {
            lblExtra1.setText("Firmeza (lbs):");
            txtExtra1.setPromptText("Ej: 14.5");
            chkExtra2.setText("Atmósfera Controlada");
            chkExtra2.setVisible(true);
            lblExtra2Texto.setVisible(false);
            txtExtra2Texto.setVisible(false);
        } else if ("Cereza".equals(tipo)) {
            lblExtra1.setText("Grados Brix:");
            txtExtra1.setPromptText("Ej: 19.2");
            chkExtra2.setVisible(false);
            lblExtra2Texto.setText("Embalaje:");
            lblExtra2Texto.setVisible(true);
            txtExtra2Texto.setPromptText("Ej: Aéreo / Marítimo");
            txtExtra2Texto.setVisible(true);
        }
    }

    @FXML
    public void guardarLote() {
        try {
            String codigo = txtCodigoLote.getText();
            String tipo = cmbTipoFruta.getValue();
            double kilos = Double.parseDouble(txtKilos.getText());
            String calibre = cmbCalibre.getValue();
            LocalDate fecha = dpFechaIngreso.getValue();
            Agricultor agricultor = cmbAgricultor.getValue();
            boolean sag = chkSag.isSelected();

            LoteFruta nuevoLote = null;

            if ("Manzana".equals(tipo)) {
                nuevoLote = new Manzana(codigo, fecha, agricultor, kilos, calibre,
                        EstadoLote.RECEPCIONADO, sag, txtExtra1.getText(), chkExtra2.isSelected());
            } else if ("Pera".equals(tipo)) {
                double firmeza = Double.parseDouble(txtExtra1.getText());
                nuevoLote = new Pera(codigo, fecha, agricultor, kilos, calibre,
                        EstadoLote.RECEPCIONADO, sag, firmeza, chkExtra2.isSelected());
            } else if ("Cereza".equals(tipo)) {
                double brix = Double.parseDouble(txtExtra1.getText());
                nuevoLote = new Cereza(codigo, fecha, agricultor, kilos, calibre,
                        EstadoLote.RECEPCIONADO, sag, brix, txtExtra2Texto.getText());
            }

            if (nuevoLote != null && loteFrutaDAO.insertar(nuevoLote)) {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Lote registrado correctamente.");
                limpiarFormularioLote();
                cargarDatosDesdeBD();
            }
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Dato inválido", "Peso, firmeza o Brix deben ser números válidos.");
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", e.getMessage());
        }
    }

    @FXML
    public void avanzarEstado() {
        LoteFruta seleccionado = tblLotes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Seleccione un lote de la tabla.");
            return;
        }

        if (EstadoLote.FRIGORIFICO.equalsIgnoreCase(seleccionado.getEstado()) && !seleccionado.cumpleRequisitosExportacion()) {
            mostrarAlerta(Alert.AlertType.ERROR, "Rechazado", "El lote no cumple certificado SAG o calidad mínima para despachar.");
            return;
        }

        if (seleccionado.avanzarEstado()) {
            try {
                loteFrutaDAO.actualizarEstado(seleccionado.getCodigoLote(), seleccionado.getEstado());
                tblLotes.refresh();
                actualizarResumen();
            } catch (Exception e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error BD", e.getMessage());
            }
        } else {
            mostrarAlerta(Alert.AlertType.INFORMATION, "Aviso", "El lote ya está DESPACHADO.");
        }
    }

    @FXML
    public void eliminarLote() {
        LoteFruta seleccionado = tblLotes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Seleccione un lote para eliminar.");
            return;
        }
        if (EstadoLote.DESPACHADO.equalsIgnoreCase(seleccionado.getEstado())) {
            mostrarAlerta(Alert.AlertType.ERROR, "No permitido", "No se puede eliminar un lote despachado.");
            return;
        }

        try {
            if (loteFrutaDAO.eliminar(seleccionado.getCodigoLote())) {
                cargarDatosDesdeBD();
            }
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error BD", e.getMessage());
        }
    }

    @FXML
    public void verEtiqueta() {
        LoteFruta seleccionado = tblLotes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Seleccione un lote para ver su etiqueta.");
            return;
        }
        mostrarAlerta(Alert.AlertType.INFORMATION, "Etiqueta de Despacho", seleccionado.generarEtiquetaDespacho());
    }

    // --- ACCIONES DE AGRICULTORES ---

    @FXML
    public void seleccionarAgricultorTabla() {
        Agricultor sel = tblAgricultores.getSelectionModel().getSelectedItem();
        if (sel != null) {
            txtRutAgr.setText(sel.getRut());
            txtNombreAgr.setText(sel.getNombre());
            txtComunaAgr.setText(sel.getComuna());
            txtTelefonoAgr.setText(sel.getTelefono());
        }
    }

    @FXML
    public void guardarAgricultor() {
        try {
            Agricultor nuevo = new Agricultor(0, txtRutAgr.getText(), txtNombreAgr.getText(),
                    txtComunaAgr.getText(), txtTelefonoAgr.getText());
            if (agricultorDAO.insertar(nuevo)) {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Agricultor registrado.");
                limpiarFormularioAgricultor();
                cargarDatosDesdeBD();
            }
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", e.getMessage());
        }
    }

    @FXML
    public void actualizarAgricultor() {
        Agricultor sel = tblAgricultores.getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Seleccione un agricultor de la tabla para actualizar.");
            return;
        }
        try {
            Agricultor editado = new Agricultor(sel.getIdAgricultor(), txtRutAgr.getText(), txtNombreAgr.getText(),
                    txtComunaAgr.getText(), txtTelefonoAgr.getText());
            if (agricultorDAO.actualizar(editado)) {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Agricultor actualizado.");
                limpiarFormularioAgricultor();
                cargarDatosDesdeBD();
            }
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", e.getMessage());
        }
    }

    @FXML
    public void eliminarAgricultor() {
        Agricultor sel = tblAgricultores.getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Seleccione un agricultor para eliminar.");
            return;
        }
        try {
            if (agricultorDAO.eliminar(sel.getIdAgricultor())) {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Agricultor eliminado.");
                limpiarFormularioAgricultor();
                cargarDatosDesdeBD();
            }
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "No se pudo eliminar", "Verifique que el agricultor no tenga lotes asociados.\n" + e.getMessage());
        }
    }

    private void actualizarResumen() {
        double totalKilos = 0;
        double totalCosto = 0;
        for (LoteFruta l : listaLotes) {
            totalKilos += l.getPesoKg();
            totalCosto += l.calcularCostoPacking();
        }
        lblResumen.setText("Total Lotes: " + listaLotes.size() + " | Kilos Totales: " + totalKilos + " kg | Costo Packing: $" + totalCosto);
    }

    private void limpiarFormularioLote() {
        txtCodigoLote.clear();
        txtKilos.clear();
        txtExtra1.clear();
        txtExtra2Texto.clear();
        chkExtra2.setSelected(false);
        chkSag.setSelected(false);
    }

    private void limpiarFormularioAgricultor() {
        txtRutAgr.clear();
        txtNombreAgr.clear();
        txtComunaAgr.clear();
        txtTelefonoAgr.clear();
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}

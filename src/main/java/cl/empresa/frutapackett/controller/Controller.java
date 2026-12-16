package cl.empresa.frutapackett.controller;

import cl.empresa.frutapackett.dao.AgricultorDAO;
import cl.empresa.frutapackett.dao.EmpleadoDAO;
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

    @FXML private ComboBox<String> cmbFiltroEstado;
    @FXML private TableView<LoteFruta> tblLotes;
    @FXML private TableColumn<LoteFruta, String> colCodigo;
    @FXML private TableColumn<LoteFruta, String> colFruta;
    @FXML private TableColumn<LoteFruta, String> colCalibre;
    @FXML private TableColumn<LoteFruta, Number> colKilos;
    @FXML private TableColumn<LoteFruta, String> colAgricultor;
    @FXML private TableColumn<LoteFruta, String> colEstado;
    @FXML private TableColumn<LoteFruta, Number> colCosto;
    @FXML private Label lblResumen;

    // --- PESTAÑA 2: EMPRESAS / AGRICULTORES (SOLO REGISTRO Y CONSULTA) ---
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

    // --- PESTAÑA 3: EMPLEADOS (EDICIÓN EXCLUSIVA DE CARGO) ---
    @FXML private TextField txtRutEmp;
    @FXML private TextField txtNombreEmp;
    @FXML private ComboBox<String> cmbCargoEmp;
    @FXML private Label lblEmpleadoSeleccionado;
    @FXML private ComboBox<String> cmbNuevoCargo;
    @FXML private TableView<Empleado> tblEmpleados;
    @FXML private TableColumn<Empleado, Number> colIdEmp;
    @FXML private TableColumn<Empleado, String> colRutEmp;
    @FXML private TableColumn<Empleado, String> colNombreEmp;
    @FXML private TableColumn<Empleado, String> colCargoEmp;

    private final AgricultorDAO agricultorDAO = new AgricultorDAO();
    private final LoteFrutaDAO loteFrutaDAO = new LoteFrutaDAO();
    private final EmpleadoDAO empleadoDAO = new EmpleadoDAO();

    private final ObservableList<LoteFruta> listaLotes = FXCollections.observableArrayList();
    private final ObservableList<Agricultor> listaAgricultores = FXCollections.observableArrayList();
    private final ObservableList<Empleado> listaEmpleados = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Lotes
        cmbTipoFruta.setItems(FXCollections.observableArrayList("Manzana", "Pera", "Cereza"));
        cmbTipoFruta.setValue("Manzana");

        cmbCalibre.setItems(FXCollections.observableArrayList("XL", "L", "M"));
        cmbCalibre.setValue("XL");

        cmbFiltroEstado.setItems(FXCollections.observableArrayList(
                "TODOS", EstadoLote.RECEPCIONADO, EstadoLote.EN_PACKING, EstadoLote.FRIGORIFICO, EstadoLote.DESPACHADO));
        cmbFiltroEstado.setValue("TODOS");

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

        // Empresas / Agricultores
        colIdAgr.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getIdAgricultor()));
        colRutAgr.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getRut()));
        colNombreAgr.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNombre()));
        colComunaAgr.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getComuna()));
        colTelefonoAgr.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTelefono()));
        tblAgricultores.setItems(listaAgricultores);

        // Empleados
        cmbCargoEmp.setItems(FXCollections.observableArrayList("Operario", "Jefe de Packing"));
        cmbCargoEmp.setValue("Operario");
        cmbNuevoCargo.setItems(FXCollections.observableArrayList("Operario", "Jefe de Packing"));
        cmbNuevoCargo.setValue("Jefe de Packing");

        colIdEmp.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getIdEmpleado()));
        colRutEmp.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getRut()));
        colNombreEmp.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNombre()));
        colCargoEmp.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCargo()));
        tblEmpleados.setItems(listaEmpleados);

        cargarDatosDesdeBD();
    }

    private void cargarDatosDesdeBD() {
        try {
            listaAgricultores.setAll(agricultorDAO.listarTodos());
            cmbAgricultor.setItems(listaAgricultores);
            if (!cmbAgricultor.getItems().isEmpty()) {
                cmbAgricultor.getSelectionModel().selectFirst();
            }
            listaEmpleados.setAll(empleadoDAO.listarTodos());
            filtrarPorEstado();
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", e.getMessage());
        }
    }

    // --- ACCIONES DE LOTES ---

    @FXML
    public void filtrarPorEstado() {
        try {
            String filtro = cmbFiltroEstado.getValue();
            if (filtro == null || "TODOS".equals(filtro)) {
                listaLotes.setAll(loteFrutaDAO.listarTodos());
            } else {
                listaLotes.setAll(loteFrutaDAO.listarPorEstado(filtro));
            }
            actualizarResumen();
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al filtrar", e.getMessage());
        }
    }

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
                filtrarPorEstado();
            } catch (Exception e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error BD", e.getMessage());
            }
        } else {
            mostrarAlerta(Alert.AlertType.INFORMATION, "Aviso", "El lote ya está DESPACHADO.");
        }
    }

    @FXML
    public void verificarExportacion() {
        LoteFruta seleccionado = tblLotes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Seleccione un lote para verificar.");
            return;
        }

        if (seleccionado.cumpleRequisitosExportacion()) {
            mostrarAlerta(Alert.AlertType.INFORMATION, "Apto para Exportación",
                    "El lote " + seleccionado.getCodigoLote() + " (" + seleccionado.getTipoFruta() + ") CUMPLE todos los requisitos SAG y de calidad.");
        } else {
            mostrarAlerta(Alert.AlertType.WARNING, "No Apto para Exportación",
                    "El lote " + seleccionado.getCodigoLote() + " NO cumple los requisitos (revise Certificado SAG, kilos mínimos, firmeza o Brix/calibre).");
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

    // --- ACCIONES DE EMPRESAS / AGRICULTORES (SIN EDICIÓN) ---

    @FXML
    public void guardarAgricultor() {
        try {
            Agricultor nuevo = new Agricultor(0, txtRutAgr.getText(), txtNombreAgr.getText(),
                    txtComunaAgr.getText(), txtTelefonoAgr.getText());
            if (agricultorDAO.insertar(nuevo)) {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Empresa productora registrada.");
                txtRutAgr.clear();
                txtNombreAgr.clear();
                txtComunaAgr.clear();
                txtTelefonoAgr.clear();
                cargarDatosDesdeBD();
            }
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", e.getMessage());
        }
    }

    // --- ACCIONES DE EMPLEADOS (SOLO SE EDITA EL CARGO) ---

    @FXML
    public void seleccionarEmpleadoTabla() {
        Empleado sel = tblEmpleados.getSelectionModel().getSelectedItem();
        if (sel != null) {
            lblEmpleadoSeleccionado.setText(sel.getNombre() + " (" + sel.getRut() + ") - Cargo actual: " + sel.getCargo());
            cmbNuevoCargo.setValue(sel.getCargo());
        }
    }

    @FXML
    public void guardarEmpleado() {
        try {
            Empleado nuevo = new Empleado(0, txtRutEmp.getText(), txtNombreEmp.getText(), cmbCargoEmp.getValue());
            if (empleadoDAO.insertar(nuevo)) {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Empleado registrado correctamente.");
                txtRutEmp.clear();
                txtNombreEmp.clear();
                cargarDatosDesdeBD();
            }
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", e.getMessage());
        }
    }

    @FXML
    public void actualizarCargoEmpleado() {
        Empleado sel = tblEmpleados.getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Seleccione un empleado de la tabla.");
            return;
        }
        String nuevoCargo = cmbNuevoCargo.getValue();
        try {
            if (empleadoDAO.cambiarCargo(sel.getIdEmpleado(), nuevoCargo)) {
                String msg = "Cargo actualizado a " + nuevoCargo + ".";
                if ("Jefe de Packing".equals(nuevoCargo)) {
                    msg += "\nSi existía otro Jefe de Packing anterior, fue degradado automáticamente a Operario.";
                }
                mostrarAlerta(Alert.AlertType.INFORMATION, "Cargo Actualizado", msg);
                lblEmpleadoSeleccionado.setText("Seleccione un empleado de la tabla");
                cargarDatosDesdeBD();
            }
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error BD", e.getMessage());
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

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
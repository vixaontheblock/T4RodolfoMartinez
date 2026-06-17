package controllers;

import hash.TablaHash;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import model.Contacto;
import utils.GestorContactos;
import utils.LectorTXT;
import views.components.CenterPanel;
import views.components.LeftPanel;
import views.components.RightPanel;

import java.io.File;

/**
 * Controlador principal.
 * Conecta la lógica (core) con la interfaz gráfica (UI).
 */
public class MainController {

    private final TablaHash        tabla;
    private final GestorContactos  gestor;

    private final LeftPanel        leftPanel;
    private final CenterPanel      centerPanel;
    private final RightPanel       rightPanel;

    /**
     * Constructor: recibe los tres paneles y crea la tabla hash + gestor.
     */
    public MainController(LeftPanel leftPanel,
                          CenterPanel centerPanel,
                          RightPanel rightPanel) {

        this.leftPanel   = leftPanel;
        this.centerPanel = centerPanel;
        this.rightPanel  = rightPanel;

        this.tabla  = new TablaHash(50);
        this.gestor = new GestorContactos(tabla);

        bindEvents();
        refreshTable();
        refreshStatus();
    }

    // ── Eventos ───────────────────────────────────────────────────────────────

    private void bindEvents() {

        // Sincronizar función hash seleccionada
        leftPanel.getHashComboBox()
                 .setOnAction(e -> {
                     String sel = leftPanel.getHashComboBox().getValue();
                     gestor.setTipoHash(sel);
                 });
        // Aplicar valor inicial
        gestor.setTipoHash(leftPanel.getHashComboBox().getValue());

        // Insertar
        leftPanel.getInsertarBtn().setOnAction(e -> handleInsertar());

        // Buscar
        leftPanel.getBuscarBtn().setOnAction(e -> handleBuscar());

        // Eliminar
        leftPanel.getEliminarBtn().setOnAction(e -> handleEliminar());

        // Cargar TXT
        leftPanel.getCargarTxtBtn().setOnAction(e -> handleCargarTxt());
    }

    // ── Handlers ──────────────────────────────────────────────────────────────

    private void handleInsertar() {
        String tel    = leftPanel.getTelefonoField().getText();
        String nombre = leftPanel.getNombreField().getText();
        String correo = leftPanel.getCorreoField().getText();

        GestorContactos.ResultadoOperacion res = gestor.insertar(tel, nombre, correo);
        mostrarAlerta(res.exitoso, res.mensaje);

        if (res.exitoso) {
            limpiarCampos();
            refreshTable();
            refreshStatus();
        }
    }

    private void handleBuscar() {
        String tel = leftPanel.getTelefonoField().getText();
        GestorContactos.ResultadoOperacion res = gestor.buscar(tel);
        mostrarAlerta(res.exitoso, res.mensaje);

        if (res.exitoso && res.contacto != null) {
            leftPanel.getNombreField().setText(res.contacto.getNombre());
            leftPanel.getCorreoField().setText(res.contacto.getCorreo());
            centerPanel.resaltarContacto(res.contacto.getTelefono());
        }
    }

    private void handleEliminar() {
        String tel = leftPanel.getTelefonoField().getText();
        GestorContactos.ResultadoOperacion res = gestor.eliminar(tel);
        mostrarAlerta(res.exitoso, res.mensaje);

        if (res.exitoso) {
            limpiarCampos();
            refreshTable();
            refreshStatus();
        }
    }

    private void handleCargarTxt() {
        FileChooser fc = new FileChooser();
        fc.setTitle("Seleccionar archivo TXT");
        fc.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("Archivos TXT", "*.txt")
        );

        Stage stage = (Stage) leftPanel.getScene().getWindow();
        File file = fc.showOpenDialog(stage);

        if (file == null) return;

        try {
            LectorTXT.ResultadoCarga resultado =
                LectorTXT.cargar(file.getAbsolutePath(), gestor);

            refreshTable();
            refreshStatus();
            rightPanel.setMensajesCarga(resultado.mensajes);
            mostrarAlerta(true, resultado.toString());

        } catch (Exception ex) {
            mostrarAlerta(false, "Error al cargar el archivo:\n" + ex.getMessage());
        }
    }

    // ── Actualización de UI ───────────────────────────────────────────────────

    private void refreshTable() {
        Contacto[] datos = tabla.obtenerTodos();
        // Convertimos cada slot en una fila (índice + datos, o slot vacío)
        ObservableList<CenterPanel.Fila> filas = FXCollections.observableArrayList();
        for (int i = 0; i < datos.length; i++) {
            Contacto c = datos[i];
            if (c != null && !c.getTelefono().equals("__ELIMINADO__")) {
                filas.add(new CenterPanel.Fila(i, c.getTelefono(), c.getNombre(), c.getCorreo()));
            } else if (c == null) {
                filas.add(new CenterPanel.Fila(i, "", "", ""));
            } else {
                filas.add(new CenterPanel.Fila(i, "[eliminado]", "", ""));
            }
        }
        centerPanel.setFilas(filas);
    }

    private void refreshStatus() {
        int ocupados   = tabla.getOcupados();
        int total      = tabla.getTamano();
        int colisiones = tabla.getColisiones();
        double pct     = tabla.porcentajeOcupacion();

        rightPanel.actualizarEstado(ocupados, total, colisiones, pct);
    }

    // ── Utilidades ────────────────────────────────────────────────────────────

    private void limpiarCampos() {
        leftPanel.getTelefonoField().clear();
        leftPanel.getNombreField().clear();
        leftPanel.getCorreoField().clear();
    }

    private void mostrarAlerta(boolean exitoso, String mensaje) {
        Alert alert = new Alert(
            exitoso ? Alert.AlertType.INFORMATION : Alert.AlertType.WARNING
        );
        alert.setTitle(exitoso ? "Operación exitosa" : "Atención");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}

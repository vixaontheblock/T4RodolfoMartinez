package views.components;

import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * Panel central: tabla hash visual.
 */
public class CenterPanel extends VBox {

    // ── Modelo de fila ────────────────────────────────────────────────────────

    /** Representa una fila de la TableView. */
    public static class Fila {
        private final int    indice;
        private final String telefono;
        private final String nombre;
        private final String correo;

        public Fila(int indice, String telefono, String nombre, String correo) {
            this.indice    = indice;
            this.telefono  = telefono;
            this.nombre    = nombre;
            this.correo    = correo;
        }

        public int    getIndice()    { return indice; }
        public String getTelefono()  { return telefono; }
        public String getNombre()    { return nombre; }
        public String getCorreo()    { return correo; }
    }

    // ── Componentes ───────────────────────────────────────────────────────────

    private TableView<Fila> tableView;

    public CenterPanel() {
        initializeComponents();
        configureLayout();
    }

    @SuppressWarnings("unchecked")
    private void initializeComponents() {

        tableView = new TableView<>();
        tableView.setPlaceholder(new Label("No hay registros"));
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        tableView.setStyle("""
                -fx-background-color: transparent;
                -fx-background-radius: 12px;
                -fx-border-radius: 12px;
                -fx-border-color: #CBD5E1;
                -fx-padding: 0px;
                """);

        TableColumn<Fila, Integer> indexColumn    = new TableColumn<>("Índice");
        TableColumn<Fila, String>  telefonoColumn = new TableColumn<>("Teléfono");
        TableColumn<Fila, String>  nombreColumn   = new TableColumn<>("Nombre");
        TableColumn<Fila, String>  correoColumn   = new TableColumn<>("Correo");

        indexColumn.setCellValueFactory(new PropertyValueFactory<>("indice"));
        telefonoColumn.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        nombreColumn.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        correoColumn.setCellValueFactory(new PropertyValueFactory<>("correo"));

        indexColumn.setSortable(false);
        telefonoColumn.setSortable(false);
        nombreColumn.setSortable(false);
        correoColumn.setSortable(false);

        // Resaltar filas vacías
        tableView.setRowFactory(tv -> new TableRow<Fila>() {
            @Override
            protected void updateItem(Fila item, boolean empty) {
                super.updateItem(item, empty);
                if (item == null || empty || item.getTelefono().isEmpty()) {
                    setStyle("-fx-background-color: #F8FAFC;");
                } else if ("[eliminado]".equals(item.getTelefono())) {
                    setStyle("-fx-background-color: #FEF2F2;");
                } else {
                    setStyle("");
                }
            }
        });

        tableView.getColumns().addAll(indexColumn, telefonoColumn, nombreColumn, correoColumn);
        VBox.setVgrow(tableView, Priority.ALWAYS);
    }

    private void configureLayout() {

        Label title = new Label("TABLA HASH");
        title.setStyle("""
                -fx-font-size: 20px;
                -fx-font-weight: bold;
                -fx-text-fill: #0F172A;
                """);

        Label subtitle = new Label("Visualización de registros");
        subtitle.setStyle("""
                -fx-text-fill: #64748B;
                -fx-font-size: 12px;
                """);

        StackPane tableWrapper = new StackPane(tableView);
        tableWrapper.setStyle("""
                -fx-background-color: white;
                -fx-background-radius: 12px;
                -fx-border-radius: 12px;
                -fx-border-color: #CBD5E1;
                -fx-padding: 0px;
                """);

        VBox.setVgrow(tableWrapper, Priority.ALWAYS);

        setSpacing(15);
        setStyle("""
                -fx-background-color: white;
                -fx-background-radius: 12px;
                -fx-border-radius: 12px;
                -fx-border-color: #E2E8F0;
                -fx-padding: 20px;
                """);

        getChildren().addAll(title, subtitle, tableWrapper);
    }

    // ── API pública ───────────────────────────────────────────────────────────

    /** Carga las filas en la TableView. */
    public void setFilas(ObservableList<Fila> filas) {
        tableView.setItems(filas);
    }

    /** Resalta la fila que coincide con el teléfono buscado. */
    public void resaltarContacto(String telefono) {
        for (int i = 0; i < tableView.getItems().size(); i++) {
            if (tableView.getItems().get(i).getTelefono().equals(telefono)) {
                tableView.scrollTo(i);
                tableView.getSelectionModel().select(i);
                return;
            }
        }
    }
}

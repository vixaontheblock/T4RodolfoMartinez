package views.components;

import javafx.scene.control.*;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * Panel central.
 *
 * Tabla Hash.
 */
public class CenterPanel
        extends VBox {

    private TableView<Object>
            tableView;

    /**
     * Constructor.
     */
    public CenterPanel() {

        initializeComponents();

        configureLayout();
    }

    /**
     * Inicializa tabla.
     */
    private void initializeComponents() {

        tableView =
                new TableView<>();

        tableView.setPlaceholder(
                new Label(
                        "No hay registros"
                )
        );

        tableView.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        // IMPORTANTE:
        // Hace clipping del contenido
        // para respetar border radius
        tableView.setStyle("""
                -fx-background-color:
                transparent;

                -fx-background-radius:
                12px;

                -fx-border-radius:
                12px;

                -fx-border-color:
                #CBD5E1;

                -fx-padding:
                0px;
                """);

        TableColumn<Object, String>
                indexColumn =
                new TableColumn<>(
                        "Índice"
                );

        TableColumn<Object, String>
                telefonoColumn =
                new TableColumn<>(
                        "Teléfono"
                );

        TableColumn<Object, String>
                nombreColumn =
                new TableColumn<>(
                        "Nombre"
                );

        TableColumn<Object, String>
                correoColumn =
                new TableColumn<>(
                        "Correo"
                );

        indexColumn.setSortable(
                false
        );

        telefonoColumn.setSortable(
                false
        );

        nombreColumn.setSortable(
                false
        );

        correoColumn.setSortable(
                false
        );

        tableView.getColumns()
                .addAll(
                        indexColumn,
                        telefonoColumn,
                        nombreColumn,
                        correoColumn
                );

        VBox.setVgrow(
                tableView,
                Priority.ALWAYS
        );
    }

    /**
     * Layout visual.
     */
    private void configureLayout() {

        Label title =
                new Label(
                        "TABLA HASH"
                );

        title.setStyle("""
                -fx-font-size:
                20px;

                -fx-font-weight:
                bold;

                -fx-text-fill:
                #0F172A;
                """);

        Label subtitle =
                new Label(
                        "Visualización de registros"
                );

        subtitle.setStyle("""
                -fx-text-fill:
                #64748B;

                -fx-font-size:
                12px;
                """);

        // Wrapper redondeado
        StackPane tableWrapper =
                new StackPane(
                        tableView
                );

        tableWrapper.setStyle("""
                -fx-background-color:
                white;

                -fx-background-radius:
                12px;

                -fx-border-radius:
                12px;

                -fx-border-color:
                #CBD5E1;

                -fx-padding:
                0px;
                """);

        VBox.setVgrow(
                tableWrapper,
                Priority.ALWAYS
        );

        setSpacing(15);

        setStyle("""
                -fx-background-color:
                white;

                -fx-background-radius:
                12px;

                -fx-border-radius:
                12px;

                -fx-border-color:
                #E2E8F0;

                -fx-padding:
                20px;
                """);

        getChildren().addAll(
                title,
                subtitle,
                tableWrapper
        );
    }
}
package views.components;

import javafx.scene.control.*;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * Panel central.
 *
 * Muestra la tabla hash.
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
                        "Sin registros"
                )
        );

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

        indexColumn
                .setPrefWidth(90);

        telefonoColumn
                .setPrefWidth(140);

        nombreColumn
                .setPrefWidth(180);

        correoColumn
                .setPrefWidth(250);

        tableView
                .getColumns()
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
     * Configura layout.
     */
    private void configureLayout() {

        Label title =
                new Label(
                        "TABLA HASH"
                );

        title.setStyle("""
                -fx-font-size:
                18px;

                -fx-font-weight:
                bold;
                """);

        setSpacing(15);

        setStyle("""
                -fx-background-color:
                white;

                -fx-background-radius:
                10px;

                -fx-border-radius:
                10px;

                -fx-border-color:
                #E2E8F0;

                -fx-padding:
                20px;
                """);

        getChildren().addAll(
                title,
                tableView
        );
    }

}
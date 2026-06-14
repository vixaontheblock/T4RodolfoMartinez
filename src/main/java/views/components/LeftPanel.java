package views.components;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

/**
 * Panel izquierdo.
 *
 * Contiene:
 * - Formulario
 * - Función hash
 * - Botones
 */
public class LeftPanel
        extends VBox {

    // Campos
    private TextField telefonoField;
    private TextField nombreField;
    private TextField correoField;

    // Selector hash
    private ComboBox<String>
            hashComboBox;

    // Botones
    private Button insertarBtn;
    private Button buscarBtn;
    private Button eliminarBtn;
    private Button cargarTxtBtn;

    /**
     * Constructor.
     */
    public LeftPanel() {

        initializeComponents();

        configureLayout();
    }

    /**
     * Inicializa componentes.
     */
    private void initializeComponents() {

        telefonoField =
                new TextField();

        telefonoField
                .setPromptText(
                        "Teléfono"
                );

        nombreField =
                new TextField();

        nombreField
                .setPromptText(
                        "Nombre"
                );

        correoField =
                new TextField();

        correoField
                .setPromptText(
                        "Correo"
                );

        hashComboBox =
                new ComboBox<>();

        hashComboBox
                .getItems()
                .addAll(
                        "Residuo",
                        "Cuadrado Medio",
                        "Pliegue"
                );

        hashComboBox
                .setValue(
                        "Cuadrado Medio"
                );

        insertarBtn =
                new Button(
                        "Insertar"
                );

        buscarBtn =
                new Button(
                        "Buscar"
                );

        eliminarBtn =
                new Button(
                        "Eliminar"
                );

        cargarTxtBtn =
                new Button(
                        "Cargar TXT"
                );

        configureButtons();
    }

    /**
     * Configura estilos botones.
     */
    private void configureButtons() {

        insertarBtn.setStyle("""
                -fx-background-color:
                #2563EB;

                -fx-text-fill:
                white;

                -fx-background-radius:
                10px;
                """);

        buscarBtn.setStyle("""
                -fx-background-color:
                #16A34A;

                -fx-text-fill:
                white;

                -fx-background-radius:
                10px;
                """);

        eliminarBtn.setStyle("""
                -fx-background-color:
                #DC2626;

                -fx-text-fill:
                white;

                -fx-background-radius:
                10px;
                """);

        cargarTxtBtn.setStyle("""
                -fx-background-color:
                #64748B;

                -fx-text-fill:
                white;

                -fx-background-radius:
                10px;
                """);

        insertarBtn.setMaxWidth(
                Double.MAX_VALUE
        );

        buscarBtn.setMaxWidth(
                Double.MAX_VALUE
        );

        eliminarBtn.setMaxWidth(
                Double.MAX_VALUE
        );

        cargarTxtBtn.setMaxWidth(
                Double.MAX_VALUE
        );
    }

    /**
     * Configura layout.
     */
    private void configureLayout() {

        Label title =
                new Label(
                        "DATOS DEL CONTACTO"
                );

        title.setStyle("""
                -fx-font-size:
                18px;

                -fx-font-weight:
                bold;
                """);

        setSpacing(15);

        setPadding(
                new Insets(20)
        );

        setPrefWidth(300);

        setStyle("""
                -fx-background-color:
                white;

                -fx-background-radius:
                10px;

                -fx-border-radius:
                10px;

                -fx-border-color:
                #E2E8F0;
                """);

        getChildren().addAll(

                title,

                new Label("Teléfono"),
                telefonoField,

                new Label("Nombre"),
                nombreField,

                new Label("Correo"),
                correoField,

                new Label(
                        "Función Hash"
                ),

                hashComboBox,

                insertarBtn,
                buscarBtn,
                eliminarBtn,
                cargarTxtBtn
        );
    }

}
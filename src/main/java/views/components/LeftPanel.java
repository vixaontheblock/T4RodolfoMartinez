package views.components;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * Panel izquierdo.
 *
 * Contiene:
 * - Formulario de contacto
 * - Selección de función hash
 * - Botones de acción
 */
public class LeftPanel
        extends VBox {

    // Campos de texto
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

        configureStyles();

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
                        "Ej: 61234567"
                );

        nombreField =
                new TextField();

        nombreField
                .setPromptText(
                        "Nombre del contacto"
                );

        correoField =
                new TextField();

        correoField
                .setPromptText(
                        "correo@email.com"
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
    }

    /**
     * Configura estilos.
     */
    private void configureStyles() {

        // Estilo inputs
        String inputStyle = """
                -fx-background-color:
                #F8FAFC;

                -fx-background-radius:
                10px;

                -fx-border-radius:
                10px;

                -fx-border-color:
                #CBD5E1;

                -fx-padding:
                10px;

                -fx-font-size:
                13px;
                """;

        telefonoField
                .setStyle(
                        inputStyle
                );

        nombreField
                .setStyle(
                        inputStyle
                );

        correoField
                .setStyle(
                        inputStyle
                );

        // ComboBox
        hashComboBox
                .setStyle("""
                        -fx-background-color:
                        #F8FAFC;

                        -fx-background-radius:
                        10px;

                        -fx-border-radius:
                        10px;

                        -fx-border-color:
                        #CBD5E1;

                        -fx-padding:
                        5px;
                        """);

        // Botones tamaño completo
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

        VBox.setVgrow(
                insertarBtn,
                Priority.NEVER
        );

        // Insertar
        insertarBtn.setStyle("""
                -fx-background-color:
                #2563EB;

                -fx-text-fill:
                white;

                -fx-background-radius:
                10px;

                -fx-font-weight:
                bold;

                -fx-font-size:
                13px;

                -fx-padding:
                10px;

                -fx-cursor:
                hand;
                """);

        // Buscar
        buscarBtn.setStyle("""
                -fx-background-color:
                #16A34A;

                -fx-text-fill:
                white;

                -fx-background-radius:
                10px;

                -fx-font-weight:
                bold;

                -fx-font-size:
                13px;

                -fx-padding:
                10px;

                -fx-cursor:
                hand;
                """);

        // Eliminar
        eliminarBtn.setStyle("""
                -fx-background-color:
                #DC2626;

                -fx-text-fill:
                white;

                -fx-background-radius:
                10px;

                -fx-font-weight:
                bold;

                -fx-font-size:
                13px;

                -fx-padding:
                10px;

                -fx-cursor:
                hand;
                """);

        // TXT
        cargarTxtBtn.setStyle("""
                -fx-background-color:
                #64748B;

                -fx-text-fill:
                white;

                -fx-background-radius:
                10px;

                -fx-font-weight:
                bold;

                -fx-font-size:
                13px;

                -fx-padding:
                10px;

                -fx-cursor:
                hand;
                """);
    }

    /**
     * Configura layout visual.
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

                -fx-text-fill:
                #0F172A;
                """);

        Label subtitle =
                new Label(
                        "Ingrese la información del usuario"
                );

        subtitle.setStyle("""
                -fx-text-fill:
                #64748B;

                -fx-font-size:
                12px;
                """);

        setSpacing(15);

        setPadding(
                new Insets(20)
        );

        setPrefWidth(320);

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
                subtitle,

                new Label(
                        "Teléfono"
                ),

                telefonoField,

                new Label(
                        "Nombre"
                ),

                nombreField,

                new Label(
                        "Correo"
                ),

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

    // ======================
    // GETTERS
    // ======================

    public TextField
    getTelefonoField() {

        return telefonoField;
    }

    public TextField
    getNombreField() {

        return nombreField;
    }

    public TextField
    getCorreoField() {

        return correoField;
    }

    public ComboBox<String>
    getHashComboBox() {

        return hashComboBox;
    }

    public Button
    getInsertarBtn() {

        return insertarBtn;
    }

    public Button
    getBuscarBtn() {

        return buscarBtn;
    }

    public Button
    getEliminarBtn() {

        return eliminarBtn;
    }

    public Button
    getCargarTxtBtn() {

        return cargarTxtBtn;
    }
}
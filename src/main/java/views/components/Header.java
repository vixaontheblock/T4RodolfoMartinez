package views.components;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/**
 * Encabezado.
 */
public class Header
        extends VBox {

    public Header() {

        Label title =
                new Label(
                        "DIRECTORIO TELEFÓNICO HASH"
                );

        title.setStyle("""
                -fx-font-size:
                26px;

                -fx-font-weight:
                bold;

                -fx-text-fill:
                white;
                """);

        Label subtitle =
                new Label(
                        "Tarea #4 · Transformación de Llaves · JavaFX"
                );

        subtitle.setStyle("""
                -fx-text-fill:
                #CBD5E1;

                -fx-font-size:
                14px;
                """);

        setPadding(
                new Insets(25)
        );

        setSpacing(8);

        setStyle("""
                -fx-background-color:
                #061634;

                -fx-background-radius:
                15px;
                """);

        getChildren().addAll(
                title,
                subtitle
        );
    }
}
package views.components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/**
 * Header superior del sistema.
 */
public class Header extends VBox {

    /**
     * Constructor.
     */
    public Header() {

        Label title =
                new Label(
                        "DIRECTORIO TELEFÓNICO HASH");

        title.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 28px;
                -fx-font-weight: bold;
                """);

        Label subtitle =
                new Label(
                        "Tarea #4 - Transformación de Llaves");

        subtitle.setStyle("""
                -fx-text-fill: #CBD5E1;
                -fx-font-size: 14px;
                """);

        setAlignment(
                Pos.CENTER_LEFT);

        setSpacing(5);

        setPadding(
                new Insets(20));

        setStyle("""
                -fx-background-color:
                #0F172A;

                -fx-background-radius:
                10px;
                """);

        getChildren().addAll(
                title,
                subtitle
        );
    }
}
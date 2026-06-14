package views.components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

/**
 * Footer del sistema.
 */
public class Footer extends HBox {

    /**
     * Constructor.
     */
    public Footer() {

        Label footer =
                new Label(
                        "Grupo: Rodolfo Martinez | Michelle Sanchez | Ariel Benitez");

        footer.setStyle("""
                -fx-font-size: 13px;
                -fx-text-fill: #475569;
                """);

        setAlignment(
                Pos.CENTER);

        setPadding(
                new Insets(15));

        setStyle("""
                -fx-background-color:
                white;

                -fx-background-radius:
                10px;
                """);

        getChildren().add(
                footer
        );
    }
}
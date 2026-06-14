package views.components;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

/**
 * Panel derecho.
 *
 * Muestra:
 * - Colisiones
 * - Ocupación
 */
public class RightPanel
        extends VBox {

    /**
     * Constructor.
     */
    public RightPanel() {

        Label collisionsTitle =
                new Label(
                        "COLISIONES"
                );

        collisionsTitle.setStyle("""
                -fx-font-size:
                18px;

                -fx-font-weight:
                bold;
                """);

        TextArea collisionArea =
                new TextArea();

        collisionArea
                .setEditable(false);

        collisionArea
                .setPromptText(
                        "Esperando datos..."
                );

        collisionArea
                .setPrefHeight(300);

        Label occupancyTitle =
                new Label(
                        "OCUPACIÓN"
                );

        occupancyTitle.setStyle("""
                -fx-font-size:
                18px;

                -fx-font-weight:
                bold;
                """);

        ProgressBar progressBar =
                new ProgressBar(0);

        progressBar
                .setPrefWidth(250);

        Label percentage =
                new Label("0%");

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
                collisionsTitle,
                collisionArea,

                occupancyTitle,
                progressBar,
                percentage
        );
    }

}
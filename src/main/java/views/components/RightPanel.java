package views.components;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * Estado del sistema.
 */
public class RightPanel
        extends VBox {

    /**
     * Constructor.
     */
    public RightPanel() {

        Label title =
                new Label(
                        "ESTADO DEL SISTEMA"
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
                        "Monitoreo de tabla hash"
                );

        subtitle.setStyle("""
                -fx-text-fill:
                #64748B;

                -fx-font-size:
                12px;
                """);

        // ==================
        // COLISIONES
        // ==================

        Label collisionsTitle =
                new Label(
                        "COLISIONES"
                );

        collisionsTitle.setStyle("""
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
                .setPrefHeight(220);

        collisionArea.setStyle("""
                -fx-background-color:
                transparent;

                -fx-border-color:
                transparent;
                """);

        // Wrapper redondeado
        StackPane collisionWrapper =
                new StackPane(
                        collisionArea
                );

        collisionWrapper.setStyle("""
                -fx-background-color:
                #F8FAFC;

                -fx-background-radius:
                12px;

                -fx-border-radius:
                12px;

                -fx-border-color:
                #CBD5E1;

                -fx-padding:
                5px;
                """);

        // ==================
        // OCUPACIÓN
        // ==================

        Label occupancyTitle =
                new Label(
                        "OCUPACIÓN"
                );

        occupancyTitle.setStyle("""
                -fx-font-weight:
                bold;
                """);

        ProgressBar progressBar =
                new ProgressBar(0);

        progressBar
                .setPrefWidth(240);

        progressBar.setStyle("""
                -fx-accent:
                #2563EB;
                """);

        // MÁS PEQUEÑO
        Label percentage =
                new Label(
                        "0%"
                );

        percentage.setStyle("""
                -fx-font-size:
                18px;

                -fx-font-weight:
                bold;

                -fx-text-fill:
                #2563EB;
                """);

        setSpacing(18);

        setPadding(
                new Insets(20)
        );

        setPrefWidth(280);

        setStyle("""
                -fx-background-color:
                white;

                -fx-background-radius:
                12px;

                -fx-border-radius:
                12px;

                -fx-border-color:
                #E2E8F0;
                """);

        getChildren().addAll(
                title,
                subtitle,

                collisionsTitle,
                collisionWrapper,

                occupancyTitle,
                progressBar,
                percentage
        );
    }
}
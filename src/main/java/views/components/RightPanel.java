package views.components;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.util.List;

/**
 * Panel derecho: estado del sistema.
 */
public class RightPanel extends VBox {

    private final TextArea   collisionArea;
    private final ProgressBar progressBar;
    private final Label      percentage;
    private final Label      statsLabel;

    public RightPanel() {

        Label title = new Label("ESTADO DEL SISTEMA");
        title.setStyle("""
                -fx-font-size: 20px;
                -fx-font-weight: bold;
                -fx-text-fill: #0F172A;
                """);

        Label subtitle = new Label("Monitoreo de tabla hash");
        subtitle.setStyle("""
                -fx-text-fill: #64748B;
                -fx-font-size: 12px;
                """);

        // ── Colisiones ────────────────────────────────────────────────────────

        Label collisionsTitle = new Label("COLISIONES");
        collisionsTitle.setStyle("-fx-font-weight: bold;");

        collisionArea = new TextArea();
        collisionArea.setEditable(false);
        collisionArea.setPromptText("Esperando datos...");
        collisionArea.setPrefHeight(180);
        collisionArea.setStyle("""
                -fx-background-color: transparent;
                -fx-border-color: transparent;
                """);

        StackPane collisionWrapper = new StackPane(collisionArea);
        collisionWrapper.setStyle("""
                -fx-background-color: #F8FAFC;
                -fx-background-radius: 12px;
                -fx-border-radius: 12px;
                -fx-border-color: #CBD5E1;
                -fx-padding: 5px;
                """);

        // ── Estadísticas ──────────────────────────────────────────────────────

        statsLabel = new Label("Elementos: 0 / 50   |   Colisiones: 0");
        statsLabel.setStyle("""
                -fx-text-fill: #475569;
                -fx-font-size: 12px;
                """);

        // ── Ocupación ─────────────────────────────────────────────────────────

        Label occupancyTitle = new Label("OCUPACIÓN");
        occupancyTitle.setStyle("-fx-font-weight: bold;");

        progressBar = new ProgressBar(0);
        progressBar.setPrefWidth(240);
        progressBar.setStyle("-fx-accent: #2563EB;");

        percentage = new Label("0%");
        percentage.setStyle("""
                -fx-font-size: 18px;
                -fx-font-weight: bold;
                -fx-text-fill: #2563EB;
                """);

        setSpacing(12);
        setPadding(new Insets(20));
        setPrefWidth(280);
        setStyle("""
                -fx-background-color: white;
                -fx-background-radius: 12px;
                -fx-border-radius: 12px;
                -fx-border-color: #E2E8F0;
                """);

        getChildren().addAll(
            title, subtitle,
            collisionsTitle, collisionWrapper,
            statsLabel,
            occupancyTitle, progressBar, percentage
        );
    }

    // ── API pública ───────────────────────────────────────────────────────────

    /** Actualiza los indicadores de estado. */
    public void actualizarEstado(int ocupados, int total, int colisiones, double pct) {
        double ratio = total > 0 ? (double) ocupados / total : 0;
        progressBar.setProgress(ratio);
        percentage.setText(String.format("%.1f%%", pct));
        statsLabel.setText(
            "Elementos: " + ocupados + " / " + total
            + "   |   Colisiones: " + colisiones
        );
        collisionArea.setText("Colisiones detectadas: " + colisiones
            + "\nElementos: " + ocupados
            + "\nEspacios libres: " + (total - ocupados));
    }

    /** Muestra el log de carga del TXT. */
    public void setMensajesCarga(List<String> mensajes) {
        StringBuilder sb = new StringBuilder();
        for (String m : mensajes) {
            sb.append(m).append("\n");
        }
        collisionArea.setText(sb.toString());
    }
}

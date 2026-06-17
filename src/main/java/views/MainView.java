package views;

import controllers.MainController;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.stage.Stage;

import views.components.CenterPanel;
import views.components.Footer;
import views.components.Header;
import views.components.LeftPanel;
import views.components.RightPanel;

/**
 * Vista principal del sistema.
 */
public class MainView {

    public void show(Stage stage) {

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));
        root.setStyle("""
                -fx-background-color: #F5F7FA;
                """);

        // Componentes
        Header      header      = new Header();
        LeftPanel   leftPanel   = new LeftPanel();
        CenterPanel centerPanel = new CenterPanel();
        RightPanel  rightPanel  = new RightPanel();
        Footer      footer      = new Footer();

        // Tamaños
        leftPanel.setPrefWidth(340);
        rightPanel.setPrefWidth(280);

        // Layout horizontal
        HBox content = new HBox(20);
        content.setPadding(new Insets(20, 0, 20, 0));

        HBox.setHgrow(centerPanel, Priority.ALWAYS);
        centerPanel.setMaxWidth(Double.MAX_VALUE);

        content.getChildren().addAll(leftPanel, centerPanel, rightPanel);

        root.setTop(header);
        root.setCenter(content);
        root.setBottom(footer);

        Scene scene = new Scene(root, 1450, 820);

        stage.setTitle("Tarea #4 - Tabla Hash");
        stage.setScene(scene);
        stage.show();

        // Conectar lógica con UI — DESPUÉS de show() para que la escena esté lista
        new MainController(leftPanel, centerPanel, rightPanel);
    }
}

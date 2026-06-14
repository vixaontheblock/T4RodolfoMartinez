package views;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import views.components.CenterPanel;
import views.components.Footer;
import views.components.Header;
import views.components.LeftPanel;
import views.components.RightPanel;

/**
 * Vista principal del sistema.
 *
 * Se encarga de unir todos
 * los componentes visuales.
 */
public class MainView {

    /**
     * Muestra la interfaz principal.
     *
     * @param stage ventana principal
     */
    public void show(Stage stage) {

        BorderPane root =
                new BorderPane();

        root.setPadding(
                new Insets(20));

        root.setStyle("""
                -fx-background-color:
                #F5F7FA;
                """);

        // Header
        Header header =
                new Header();

        // Panels
        LeftPanel leftPanel =
                new LeftPanel();

        CenterPanel centerPanel =
                new CenterPanel();

        RightPanel rightPanel =
                new RightPanel();

        // Layout horizontal
        HBox content =
                new HBox(20);

        content.setPadding(
                new Insets(20, 0, 20, 0));

        content.getChildren().addAll(
                leftPanel,
                centerPanel,
                rightPanel
        );

        // Footer
        Footer footer =
                new Footer();

        root.setTop(header);

        root.setCenter(content);

        root.setBottom(footer);

        Scene scene =
                new Scene(
                        root,
                        1450,
                        800
                );

        stage.setTitle(
                "Tarea #4 - Tabla Hash");

        stage.setScene(scene);

        stage.show();
    }
}
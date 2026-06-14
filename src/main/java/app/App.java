package app;

import javafx.application.Application;
import javafx.stage.Stage;
import views.MainView;

/**
 * Clase principal del sistema.
 * Inicia JavaFX y carga la vista principal.
 */
public class App extends Application {

    /**
     * Método principal.
     *
     * @param args argumentos del sistema
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Método ejecutado al iniciar JavaFX.
     *
     * @param stage ventana principal
     */
    @Override
    public void start(Stage stage) {

        MainView mainView = new MainView();

        mainView.show(stage);
    }
}
package cl.duoc.tabla;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {

        ProductoController controller = new ProductoController();

        Scene scene = new Scene(controller.crearVista(), 620, 400);

        // Configuramos la ventana principal.
        stage.setTitle("Productos");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {

        launch();
    }
}

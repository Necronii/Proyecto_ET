package Config;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(
                "/com/ejemplojavafxconscenebuilder/vista.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 500, 520);
        stage.setTitle("Registro Usuarios MVC con JSON");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args)
    {
        launch();
    }
}


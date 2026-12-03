package org.ies.tierno.demo;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class AppFunctional extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        //Contenedores
        BorderPane root = new BorderPane();
















        scene = new Scene(root, 500, 300);

        stage.setScene(scene);
        stage.setTitle("Primera App Funcional");

        stage.show();


    }

    public static void main(String[] args) {
        launch();
    }
}

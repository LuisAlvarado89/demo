package org.ies.tierno.demo;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class AppAnchorPane extends Application {

    @Override
    public void start(Stage stage) {

        // Panel principal
        AnchorPane root = new AnchorPane();
        root.setStyle("-fx-background-color: #CFA779;");

        // Rectangulo verde superior
        Button verde = new Button();
        verde.setPrefSize(347, 67);
        verde.setStyle("-fx-background-color: #6D9959;");

        AnchorPane.setTopAnchor(verde, 5.0);
        AnchorPane.setLeftAnchor(verde, 0.0);
        AnchorPane.setRightAnchor(verde, 0.0);

        // Rectangulo turquesa
        Button turquesa = new Button();
        turquesa.setPrefSize(163, 140);
        turquesa.setStyle("-fx-background-color: #4BC5AE;");

        AnchorPane.setTopAnchor(turquesa, 73.0);
        AnchorPane.setLeftAnchor(turquesa, 4.0);
        AnchorPane.setRightAnchor(turquesa, 175.0);

        // Rectangulo azul inferior
        Button azul = new Button();
        azul.setPrefSize(165, 55);
        azul.setMinSize(165, 55);
        azul.setMaxSize(165, 55);
        azul.setStyle("-fx-background-color: #559BD1;");

        // HBox para centrar el rectangulo azul
        HBox contenedorAzul = new HBox();

        contenedorAzul.setAlignment(Pos.CENTER);
        contenedorAzul.getChildren().add(azul);

        // centrar el HBox
        AnchorPane.setBottomAnchor(contenedorAzul, 0.0);
        AnchorPane.setLeftAnchor(contenedorAzul, 0.0);
        AnchorPane.setRightAnchor(contenedorAzul, 0.0);

        // Añadir elementos al panel principal
        root.getChildren().addAll(verde, turquesa, contenedorAzul);

        // Crear escena
        Scene scene = new Scene(root, 350, 635);

        stage.setTitle("Ejercicio AnchorPane");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}


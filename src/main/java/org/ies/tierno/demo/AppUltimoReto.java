package org.ies.tierno.demo;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class AppUltimoReto extends Application {
    public static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {

        //Box Principal
        VBox principal = new VBox(20);
        principal.setAlignment(Pos.CENTER);

        Label titulo = new Label("MINIJUEGOS");
        Label instrucciones = new Label("Selecciona un juego");

        //Botones
        Button contador = new Button("Contador de clicks");
        Button calculadora = new Button("Calculadora");
        Button piedraPapelTijera = new Button("Piedra, papel o tijera");
        Button quiz = new Button("Quiz");

        //Añadir los elementos
        principal.getChildren().addAll(titulo,
                instrucciones, contador, calculadora, piedraPapelTijera, quiz);




        Scene scene = new Scene(principal, 500, 450);
        stage.setTitle("MiniJuegos");
        stage.setScene(scene);
        stage.show();

    }

    public static void main(String[] args) {
        launch();
    }
}

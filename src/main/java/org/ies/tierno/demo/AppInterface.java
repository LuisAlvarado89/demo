package org.ies.tierno.demo;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AppInterface extends Application {
    public static Scene scene;

    int numeroSecreto = 64;
    int intentos = 0;

    @Override
    public void start(Stage stage) throws Exception {

        //<Contenedor Principal
        VBox principal = new VBox(15);
        principal.setAlignment(Pos.CENTER);

        //Elementos de la pantalla

        Label titulo = new Label("ADIVINA EL NUMERO ");
        Label instrucciones = new Label("Introduce un número del 1 al 100");

        TextField campoNum = new TextField();
        campoNum.setPromptText("Introduce un número");

        Label resultado = new Label("¡Empieza a jugar!");
        Label numIntentos = new Label("Intentos: 0");


        //Hbox para los botones

        HBox botones = new HBox(10);
        botones.setAlignment(Pos.CENTER);

        //Botones
        Button comprobar = new Button("Comprobar");
        Button reiniciar = new Button("Reiniciar");

        botones.getChildren().addAll(comprobar, reiniciar);

        principal.getChildren().addAll(titulo, instrucciones, campoNum, botones, resultado, numIntentos);


        //Evento para el botón Comprobar
        comprobar.setOnAction(event -> {
            int numJugador = Integer.parseInt(campoNum.getText());
            intentos++;

            numIntentos.setText("Intentos: " + intentos);

            if (numJugador < numeroSecreto) {
                resultado.setText("El número es MAYOR ");
            } else if (numJugador > numeroSecreto) {
                resultado.setText("El número es MENOR");
            } else {
                resultado.setText("¡HAS ACERTADO!");
            }
            campoNum.setText("");
        });

        //Evento para el botón Reiniciar

        reiniciar.setOnAction(event -> {
            numeroSecreto++;

            if (numeroSecreto > 100) {
                numeroSecreto = 1;
            }
            intentos = 0;

            numIntentos.setText("Intentos: 0");
            resultado.setText("¡Empieza de nuevo!");
            campoNum.setText("");

        });


        Scene scene = new Scene(principal, 400, 350);
        stage.setScene(scene);
        stage.show();

    }

    public static void main(String[] args) {
        launch();
    }
}

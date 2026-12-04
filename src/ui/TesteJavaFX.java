
package ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TesteJavaFX extends Application {

    @Override
    public void start(Stage palco) {

        Label titulo = new Label("Controle de Empréstimos do Laboratório");

        Button botao = new Button("JavaFX funcionando!");

        VBox layout = new VBox(15);
        layout.getChildren().addAll(titulo, botao);

        Scene cena = new Scene(layout, 400, 200);

        palco.setTitle("Teste JavaFX");
        palco.setScene(cena);
        palco.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}


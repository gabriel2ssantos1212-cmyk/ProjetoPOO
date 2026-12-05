
package ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import servico.sistema.ServicoEmprestimos;

public class JanelaPrincipal extends Application {

    private static ServicoEmprestimos servico;

    public static void configurarServico(ServicoEmprestimos servicoEmprestimos) {
        servico = servicoEmprestimos;
    }

    @Override
    public void start(Stage palco) {

        Label titulo = new Label("Controle de Empréstimos do Laboratório");
        titulo.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Button btnAcervo = new Button("Consultar acervo");
        Button btnEmprestimo = new Button("Realizar empréstimo");
        Button btnCadastroItem = new Button("Cadastrar item");
        Button btnCadastroPessoa = new Button("Cadastrar pessoa");
        Button btnEmprestimosAtivos = new Button("Empréstimos ativos");
        Button btnDevolucao = new Button("Registrar devolução");

        VBox layout = new VBox(15);

        layout.getChildren().addAll(
                titulo,
                btnAcervo,
                btnEmprestimo,
                btnCadastroItem,
                btnCadastroPessoa,
                btnEmprestimosAtivos,
                btnDevolucao
        );

        layout.setStyle("-fx-padding: 25px; -fx-alignment: center;");

        Scene cena = new Scene(layout, 500, 450);

        palco.setTitle("Controle de Empréstimos");
        palco.setScene(cena);
        palco.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}


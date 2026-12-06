package interfacegrafica.Telas;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import modelo.Emprestimo;
import servico.sistema.ServicoEmprestimos;

import java.util.ArrayList;

public class TelaListaEmprestimos extends BorderPane {

    protected final ServicoEmprestimos servico;
    protected final ArrayList<Emprestimo> listaEmprestimos;
    private String texto;

    public TelaListaEmprestimos(ServicoEmprestimos servico,
                                 ArrayList<Emprestimo> listaEmprestimos,
                                 String texto) {

        this.servico = servico;
        this.listaEmprestimos = listaEmprestimos;
        this.texto = texto;

        setStyle("-fx-background-color: #f4f6f9;");

        Node gradeAtual = atualizarTela();


        ScrollPane scroll = new ScrollPane(gradeAtual);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: #f4f6f9;");
        scroll.setFitToHeight(true); // Adicione esta linha


        setCenter(scroll);
    }

    private GridPane criarGradeEmprestimos() {

        GridPane grade = new GridPane();

        grade.setHgap(15);
        grade.setVgap(15);
        grade.setStyle("-fx-padding: 20px;");

        int coluna = 0;
        int linha = 0;

        for (Emprestimo emprestimo : listaEmprestimos) {

            VBox cartao = criarCartaoEmprestimo(emprestimo);

            grade.add(cartao, coluna, linha);

            coluna++;

            if (coluna == 3) {
                coluna = 0;
                linha++;
            }
        }

        return grade;
    }

    private Node atualizarTela() {

        if (listaEmprestimos.isEmpty()) {
            return criarMensagemVazia();
        } else {
            return criarGradeEmprestimos();
        }
    }

    private VBox criarMensagemVazia() {

        Label mensagem = new Label(texto);

        mensagem.setStyle("""
        -fx-font-size: 18px;
        -fx-font-weight: bold;
        -fx-text-fill: #777777;
        """);

        VBox conteudo = new VBox(15);

        conteudo.setAlignment(Pos.CENTER);
        conteudo.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

        conteudo.getChildren().add(mensagem);

        return conteudo;
    }


    private VBox criarCartaoEmprestimo(Emprestimo emprestimo) {

        Label informacoes = new Label(emprestimo.toString());

        informacoes.setWrapText(true);
        informacoes.setMaxWidth(Double.MAX_VALUE);

        VBox cartao = new VBox(informacoes);

        cartao.setPrefWidth(280);
        cartao.setMinHeight(220);

        cartao.setStyle("""
                -fx-background-color: white;
                -fx-padding: 15px;
                -fx-background-radius: 10px;
                -fx-border-color: #dddddd;
                -fx-border-radius: 10px;
                """);

        return cartao;
    }
}


package interfacegrafica.Telas;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.paint.Color;

import modelo.itens.ItemLaboratorio;
import servico.sistema.ServicoEmprestimos;

public class TelaAcervo extends BorderPane {

    private final ServicoEmprestimos servico;

    public TelaAcervo(ServicoEmprestimos servico) {

        this.servico = servico;

        GridPane grade = criarGradeAcervo();

        ScrollPane rolagem = new ScrollPane(grade);
        rolagem.setFitToWidth(true);
        rolagem.setStyle("""
            -fx-background: transparent;
            -fx-background-color: transparent;
            """);

        setCenter(rolagem);
        setStyle("-fx-background-color: #f4f5f7;");
    }

    private GridPane criarGradeAcervo() {

        GridPane grade = new GridPane();

        grade.setHgap(12);
        grade.setVgap(10);
        grade.setPadding(new Insets(25));

        // Proporção das colunas
        ColumnConstraints colunaItem = new ColumnConstraints();
        colunaItem.setPercentWidth(80);
        colunaItem.setHgrow(Priority.ALWAYS);

        ColumnConstraints colunaSituacao = new ColumnConstraints();
        colunaSituacao.setPercentWidth(20);
        colunaSituacao.setHgrow(Priority.ALWAYS);

        grade.getColumnConstraints().addAll(
                colunaItem,
                colunaSituacao
        );

        // Cabeçalho
        Label tituloItem = new Label("ACERVO");
        Label tituloSituacao = new Label("SITUAÇÃO");

        tituloItem.setStyle("""
            -fx-font-size: 18px;
            -fx-font-weight: bold;
            -fx-text-fill: #263238;
            """);

        tituloSituacao.setStyle("""
            -fx-font-size: 13px;
            -fx-font-weight: bold;
            -fx-text-fill: #6b7280;
            """);

        grade.add(tituloItem, 0, 0);
        grade.add(tituloSituacao, 1, 0);

        int linha = 1;

        for (ItemLaboratorio item : servico.getListaItens()) {

            // Cartão de fundo
            HBox fundoLinha = new HBox();

            fundoLinha.setMinHeight(45);
            fundoLinha.setMaxWidth(Double.MAX_VALUE);

            fundoLinha.setStyle("""
                -fx-background-color: white;
                -fx-border-color: #dddddd;
                -fx-border-radius: 8px;
                -fx-background-radius: 8px;
                """);

            grade.add(fundoLinha, 0, linha, 2, 1);
            GridPane.setHgrow(fundoLinha, Priority.ALWAYS);

            // Informações do item
            Label descricaoItem = new Label(item.toString());
            Label situacao = null;

            if(servico.itemJaEmprestado(item)){
                situacao = new Label("Emprestado");
                situacao.setTextFill(Color.web("#DC2626"));

            } else{
                situacao = new Label("Disponível");
                situacao.setTextFill(Color.web("#16A34A"));
            }

            descricaoItem.setPadding(new Insets(12));

            descricaoItem.setTextFill(Color.web("#374151"));

            grade.add(descricaoItem, 0, linha);
            grade.add(situacao, 1, linha);

            GridPane.setHgrow(descricaoItem, Priority.ALWAYS);
            GridPane.setHgrow(situacao, Priority.ALWAYS);

            linha++;
        }

        return grade;
    }
}

package interfacegrafica;

import interfacegrafica.Telas.TelaAcervo;
import javafx.scene.Node;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import servico.sistema.ServicoEmprestimos;
import javafx.scene.control.Label;

import java.io.File;


public class JanelaPrincipal extends BorderPane {

    private final ServicoEmprestimos servico;
    private final MenuPrincipal menu;
    private Label labelMultas;
    private Label labelEmprestimos;

    public JanelaPrincipal(ServicoEmprestimos servico,
                           File arquivoAcervo,
                           File arquivoPessoas) {
        this.servico = servico;

        this.menu = new MenuPrincipal(this, servico,arquivoAcervo,arquivoPessoas);
        setLeft(menu);
        setBottom(criarRodape());

        mostrarTela(new TelaAcervo(servico));

    }


    public void mostrarTela(Node tela) {
        setCenter(tela);
    }

    public void fecharJanela() {
        Stage stage = (Stage) getScene().getWindow();
        stage.close();
    }

    private HBox criarRodape() {

        labelMultas = new Label();
        labelEmprestimos = new Label();

        HBox rodape = new HBox(40);

        rodape.getChildren().addAll(
                labelMultas,
                labelEmprestimos
        );

        rodape.setStyle("""
            -fx-padding: 15px 25px;
            -fx-background-color: white;
            -fx-border-color: #dddddd;
            -fx-border-width: 1px 0 0 0;
            -fx-alignment: center-left;
            """);

        labelMultas.setStyle(
                "-fx-font-size: 14px; -fx-text-fill: #444444;"
        );

        labelEmprestimos.setStyle(
                "-fx-font-size: 14px; -fx-text-fill: #444444;"
        );

        atualizarRodape();

        return rodape;
    }

    public void atualizarRodape() {

        labelMultas.setText(
                "Total em multas: R$ " +
                        String.format("%.2f", servico.calcularTotalMultas())
        );

        labelEmprestimos.setText(
                "Empréstimos em aberto: " +
                        servico.listarEmprestimosAtivos().size()
        );
    }

}
package interfacegrafica.Telas;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

import modelo.Pessoa;
import servico.sistema.ServicoEmprestimos;

public class TelaEmprestimosPessoa extends BorderPane {

    private final ServicoEmprestimos servico;

    private ComboBox<Pessoa> comboPessoas;

    public TelaEmprestimosPessoa(ServicoEmprestimos servico) {

        this.servico = servico;

        setStyle("-fx-background-color: #f4f6f9;");

        setTop(criarPainelSelecao());

        Label mensagemInicial = new Label(
                "Selecione uma pessoa para consultar seus empréstimos."
        );

        mensagemInicial.setStyle("""
                -fx-font-size: 16px;
                -fx-text-fill: #777777;
                """);

        BorderPane.setAlignment(mensagemInicial, Pos.CENTER);

        setCenter(mensagemInicial);
    }

    // Cria a área de seleção da pessoa
    private VBox criarPainelSelecao() {

        Label titulo = new Label("EMPRÉSTIMOS POR PESSOA");

        titulo.setStyle("""
                -fx-font-size: 20px;
                -fx-font-weight: bold;
                -fx-text-fill: #333333;
                """);

        comboPessoas = criarComboPessoas();

        Button botao = criarBotao();

        VBox painel = new VBox(15);

        painel.setPadding(new Insets(25));
        painel.setAlignment(Pos.CENTER);
        painel.setStyle("-fx-background-color: white;");

        painel.getChildren().addAll(
                titulo,
                new Label("Selecione o usuário:"),
                comboPessoas,
                botao
        );

        return painel;
    }

    // Cria a ComboBox de pessoas
    private ComboBox<Pessoa> criarComboPessoas() {

        ComboBox<Pessoa> combo = new ComboBox<>();

        combo.getItems().addAll(servico.getListaPessoas());

        combo.setPromptText("Selecione um usuário");
        combo.setMaxWidth(350);

        estilizarCombo(combo);

        return combo;
    }

    // Cria o botão
    private Button criarBotao() {

        Button botao = new Button("Selecionar pessoa");

        botao.setMaxWidth(350);
        botao.setPrefHeight(45);

        String estiloNormal = """
                -fx-background-color: #2563eb;
                -fx-text-fill: white;
                -fx-font-size: 14px;
                -fx-font-weight: bold;
                -fx-background-radius: 7px;
                -fx-cursor: hand;
                """;

        String estiloHover = """
                -fx-background-color: #1d4ed8;
                -fx-text-fill: white;
                -fx-font-size: 14px;
                -fx-font-weight: bold;
                -fx-background-radius: 7px;
                -fx-cursor: hand;
                """;

        botao.setStyle(estiloNormal);

        botao.setOnMouseEntered(event ->
                botao.setStyle(estiloHover)
        );

        botao.setOnMouseExited(event ->
                botao.setStyle(estiloNormal)
        );

        botao.setOnAction(event -> selecionarPessoa());

        return botao;
    }

    // Executa a consulta dos empréstimos
    private void selecionarPessoa() {

        Pessoa pessoa = comboPessoas.getValue();

        if (pessoa == null) {

            Alert alerta = new Alert(Alert.AlertType.WARNING);

            alerta.setTitle("Seleção obrigatória");
            alerta.setHeaderText("Nenhuma pessoa selecionada");
            alerta.setContentText("Selecione um usuário antes de continuar.");

            alerta.showAndWait();

            return;
        }

        setCenter(
                new TelaListaEmprestimos(
                        servico,
                        servico.listarTodosEmprestimos(pessoa),
                        "Essa pessoa não tem empréstimos registrados."
                )
        );
    }

    // Estilização da ComboBox
    private void estilizarCombo(ComboBox<?> combo) {

        combo.setPrefHeight(42);

        combo.setStyle("""
                -fx-background-color: #f8f9fa;
                -fx-border-color: #d5d9df;
                -fx-border-radius: 6px;
                -fx-background-radius: 6px;
                -fx-font-size: 13px;
                """);
    }
}
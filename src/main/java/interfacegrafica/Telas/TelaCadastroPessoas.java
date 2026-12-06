package interfacegrafica.Telas;

import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Window;

import modelo.Pessoa;

public class TelaCadastroPessoas extends Dialog<Pessoa> {

    private final TextField campoMatricula;
    private final TextField campoNome;

    public TelaCadastroPessoas(Window janelaPrincipal) {

        setTitle("Cadastrar nova pessoa");

        initOwner(janelaPrincipal);
        initModality(Modality.APPLICATION_MODAL);

        // Criação dos campos
        campoMatricula = new TextField();
        campoNome = new TextField();

        configurarCampos();

        // Botões do diálogo
        ButtonType botaoCadastrar = new ButtonType(
                "Cadastrar",
                ButtonBar.ButtonData.OK_DONE
        );

        getDialogPane().getButtonTypes().addAll(
                botaoCadastrar,
                ButtonType.CANCEL
        );

        // Conteúdo da janela
        getDialogPane().setContent(criarFormulario());

        getDialogPane().setStyle("""
            -fx-background-color: #f4f6f9;
            """);

        getDialogPane().setPrefWidth(500);

        // Converte os dados preenchidos em um objeto
        setResultConverter(botao -> {

            if (botao == botaoCadastrar) {
                return criarPessoa();
            }

            return null;
        });

        configurarBotoes(botaoCadastrar);
    }

    // Configura os campos do formulário
    private void configurarCampos() {

        campoMatricula.setPromptText("Digite a matrícula");
        campoNome.setPromptText("Digite o nome");

        campoMatricula.setPrefHeight(42);
        campoNome.setPrefHeight(42);

        String estiloCampo = """
            -fx-background-color: #f8f9fa;
            -fx-border-color: #d5d9df;
            -fx-border-radius: 6px;
            -fx-background-radius: 6px;
            -fx-font-size: 13px;
            """;

        campoMatricula.setStyle(estiloCampo);
        campoNome.setStyle(estiloCampo);
    }

    // Cria a estrutura visual do formulário
    private VBox criarFormulario() {

        Label titulo = new Label("CADASTRAR PESSOA");

        titulo.setStyle("""
            -fx-font-size: 22px;
            -fx-font-weight: bold;
            -fx-text-fill: #333333;
            """);

        Label subtitulo = new Label(
                "Preencha os dados da nova pessoa."
        );

        subtitulo.setStyle("""
            -fx-font-size: 13px;
            -fx-text-fill: #777777;
            """);

        GridPane grade = new GridPane();

        grade.setHgap(15);
        grade.setVgap(18);
        grade.setAlignment(Pos.CENTER);

        adicionarCampo(grade, "Nome:", campoMatricula, 0);
        adicionarCampo(grade, "Descrição:", campoNome, 1);

        VBox formulario = new VBox(
                18,
                titulo,
                subtitulo,
                grade
        );

        formulario.setAlignment(Pos.CENTER_LEFT);
        formulario.setPadding(new Insets(30));
        formulario.setMaxWidth(450);

        formulario.setStyle("""
            -fx-background-color: white;
            -fx-background-radius: 12px;
            -fx-border-color: #dddddd;
            -fx-border-radius: 12px;
            """);

        VBox conteudo = new VBox(formulario);

        conteudo.setAlignment(Pos.CENTER);
        conteudo.setPadding(new Insets(15));

        return conteudo;
    }

    // Adiciona um rótulo e seu campo na grade
    private void adicionarCampo(
            GridPane grade,
            String texto,
            Control campo,
            int linha) {

        Label label = new Label(texto);

        label.setStyle("""
            -fx-font-size: 14px;
            -fx-font-weight: bold;
            -fx-text-fill: #444444;
            """);

        campo.setMaxWidth(Double.MAX_VALUE);

        grade.add(label, 0, linha);
        grade.add(campo, 1, linha);

        GridPane.setHgrow(campo, javafx.scene.layout.Priority.ALWAYS);
    }

    // Configura a aparência e a validação dos botões
    private void configurarBotoes(ButtonType botaoCadastrar) {

        setOnShown(event -> {

            Button cadastrar = (Button)
                    getDialogPane().lookupButton(botaoCadastrar);

            Button cancelar = (Button)
                    getDialogPane().lookupButton(ButtonType.CANCEL);

            String estiloNormal = """
                -fx-background-color: #2563eb;
                -fx-text-fill: white;
                -fx-font-size: 13px;
                -fx-font-weight: bold;
                -fx-background-radius: 7px;
                -fx-cursor: hand;
                """;

            String estiloHover = """
                -fx-background-color: #1d4ed8;
                -fx-text-fill: white;
                -fx-font-size: 13px;
                -fx-font-weight: bold;
                -fx-background-radius: 7px;
                -fx-cursor: hand;
                """;

            cadastrar.setStyle(estiloNormal);

            cadastrar.setOnMouseEntered(e ->
                    cadastrar.setStyle(estiloHover)
            );

            cadastrar.setOnMouseExited(e ->
                    cadastrar.setStyle(estiloNormal)
            );

            cancelar.setStyle("""
                -fx-background-color: #e5e7eb;
                -fx-text-fill: #333333;
                -fx-font-size: 13px;
                -fx-background-radius: 7px;
                -fx-cursor: hand;
                """);

            // Impede fechar o diálogo com campos vazios
            cadastrar.addEventFilter(
                    ActionEvent.ACTION,
                    e -> validarCampos(e)
            );
        });
    }

    // Verifica se todos os campos foram preenchidos
    private void validarCampos(ActionEvent evento) {

        if (campoMatricula.getText().isBlank()
                || campoNome.getText().isBlank()
        ) {

            Alert alerta = new Alert(Alert.AlertType.WARNING);

            alerta.setTitle("Campos obrigatórios");
            alerta.setHeaderText("Cadastro incompleto");
            alerta.setContentText(
                    "Preencha todos os campos antes de cadastrar."
            );

            alerta.showAndWait();

            evento.consume();
        }
    }

    // Constrói o objeto correspondente ao tipo escolhido
    private Pessoa criarPessoa() {

        String matricula = campoMatricula.getText().trim();
        String nome = campoNome.getText().trim();

        return new Pessoa(matricula,nome);

    }
}

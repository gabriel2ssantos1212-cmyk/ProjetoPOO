
package interfacegrafica.Telas;

import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Window;

import modelo.itens.*;

public class TelaCadastroItem extends Dialog<ItemLaboratorio> {

    private final TextField campoPatrimonio;
    private final TextField campoDescricao;
    private final ComboBox<String> comboTipo;

    public TelaCadastroItem(Window janelaPrincipal) {

        setTitle("Cadastrar novo item");

        initOwner(janelaPrincipal);
        initModality(Modality.APPLICATION_MODAL);

        // Criação dos campos
        campoPatrimonio = new TextField();
        campoDescricao = new TextField();

        comboTipo = new ComboBox<>();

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
                return criarItem();
            }

            return null;
        });

        configurarBotoes(botaoCadastrar);
    }

    // Configura os campos do formulário
    private void configurarCampos() {

        campoPatrimonio.setPromptText("Digite o patrimônio");
        campoDescricao.setPromptText("Digite a descrição");

        comboTipo.getItems().addAll(
                "Notebook",
                "Projetor",
                "Kit de componentes"
        );

        comboTipo.setPromptText("Selecione o tipo");

        campoPatrimonio.setPrefHeight(42);
        campoDescricao.setPrefHeight(42);
        comboTipo.setPrefHeight(42);

        comboTipo.setMaxWidth(Double.MAX_VALUE);

        String estiloCampo = """
            -fx-background-color: #f8f9fa;
            -fx-border-color: #d5d9df;
            -fx-border-radius: 6px;
            -fx-background-radius: 6px;
            -fx-font-size: 13px;
            """;

        campoPatrimonio.setStyle(estiloCampo);
        campoDescricao.setStyle(estiloCampo);
        comboTipo.setStyle(estiloCampo);
    }

    // Cria a estrutura visual do formulário
    private VBox criarFormulario() {

        Label titulo = new Label("CADASTRAR ITEM");

        titulo.setStyle("""
            -fx-font-size: 22px;
            -fx-font-weight: bold;
            -fx-text-fill: #333333;
            """);

        Label subtitulo = new Label(
                "Preencha os dados do novo item do acervo."
        );

        subtitulo.setStyle("""
            -fx-font-size: 13px;
            -fx-text-fill: #777777;
            """);

        GridPane grade = new GridPane();

        grade.setHgap(15);
        grade.setVgap(18);
        grade.setAlignment(Pos.CENTER);

        adicionarCampo(grade, "Tipo:", comboTipo, 0);
        adicionarCampo(grade, "Patrimônio:", campoPatrimonio, 1);
        adicionarCampo(grade, "Descrição:", campoDescricao, 2);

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

        if (campoPatrimonio.getText().isBlank()
                || campoDescricao.getText().isBlank()
                || comboTipo.getValue() == null) {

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
    private ItemLaboratorio criarItem() {

        String patrimonio = campoPatrimonio.getText().trim();
        String descricao = campoDescricao.getText().trim();

        return switch (comboTipo.getValue()) {

            case "Notebook" ->
                    new Notebook(patrimonio, descricao);

            case "Projetor" ->
                    new Projetor(patrimonio, descricao);

            case "Kit de componentes" ->
                    new KitComponentes(patrimonio, descricao);

            default -> null;
        };
    }
}

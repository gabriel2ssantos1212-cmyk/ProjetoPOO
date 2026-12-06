package interfacegrafica.Telas;

import interfacegrafica.JanelaPrincipal;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import modelo.itens.*;
import modelo.*;
import servico.sistema.ServicoEmprestimos;
import modelo.excecoes.ItemJaEmprestadoException;

public class TelaEmprestimo extends VBox {

    private final ServicoEmprestimos servico;
    private final JanelaPrincipal janela;

    private ComboBox<ItemLaboratorio> comboItens;
    private ComboBox<Pessoa> comboPessoas;

    private Label mensagemResultado;

    public TelaEmprestimo(ServicoEmprestimos servico, JanelaPrincipal janela) {

        this.servico = servico;
        this.janela = janela;

        configurarTela();

        getChildren().add(criarFormulario());
    }

    // Configura a aparência e o posicionamento da tela
    private void configurarTela() {

        setAlignment(Pos.CENTER);
        setPadding(new Insets(30));
        setStyle("-fx-background-color: #f4f6f9;");
    }

    // Cria o formulário inteiro
    private VBox criarFormulario() {

        Label titulo = new Label("REALIZAR EMPRÉSTIMO");

        titulo.setStyle("""
                -fx-font-size: 22px;
                -fx-font-weight: bold;
                -fx-text-fill: #333333;
                """);

        comboItens = criarComboItens();
        comboPessoas = criarComboPessoas();

        Button btnRealizar = criarBotao();

        mensagemResultado = new Label();

        mensagemResultado.setStyle("""
        -fx-font-size: 13px;
        -fx-font-weight: bold;
        -fx-text-fill: #16a34a;
        """);

        VBox formulario = new VBox(18);

        formulario.setAlignment(Pos.CENTER);
        formulario.setPadding(new Insets(30));
        formulario.setMaxWidth(450);

        formulario.setStyle("""
                -fx-background-color: white;
                -fx-background-radius: 12px;
                -fx-border-color: #dddddd;
                -fx-border-radius: 12px;
                """);

        formulario.getChildren().addAll(
                titulo,
                criarCampo("Item", comboItens),
                criarCampo("Usuário", comboPessoas),
                btnRealizar,
                mensagemResultado
        );

        return formulario;
    }

    // Cria a ComboBox de itens
    private ComboBox<ItemLaboratorio> criarComboItens() {

        ComboBox<ItemLaboratorio> combo = new ComboBox<>();

        combo.getItems().addAll(servico.listarItensDisponiveis());

        combo.setPromptText("Selecione um item");
        combo.setMaxWidth(Double.MAX_VALUE);

        estilizarCombo(combo);

        return combo;
    }

    // Cria a ComboBox de pessoas
    private ComboBox<Pessoa> criarComboPessoas() {

        ComboBox<Pessoa> combo = new ComboBox<>();

        combo.getItems().addAll(servico.getListaPessoas());

        combo.setPromptText("Selecione um usuário");
        combo.setMaxWidth(Double.MAX_VALUE);

        estilizarCombo(combo);

        return combo;
    }

    // Cria um campo com seu título
    private VBox criarCampo(String titulo, ComboBox<?> combo) {

        Label label = new Label(titulo);

        label.setStyle("""
                -fx-font-size: 14px;
                -fx-font-weight: bold;
                -fx-text-fill: #444444;
                """);

        VBox campo = new VBox(8, label, combo);

        campo.setMaxWidth(Double.MAX_VALUE);

        return campo;
    }

    // Configura a aparência das ComboBoxes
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

    // Cria e configura o botão
    private Button criarBotao() {

        Button botao = new Button("Realizar empréstimo");

        botao.setMaxWidth(Double.MAX_VALUE);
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

        botao.setOnMouseEntered(event -> botao.setStyle(estiloHover));
        botao.setOnMouseExited(event -> botao.setStyle(estiloNormal));

        botao.setOnAction(event -> realizarEmprestimo());

        return botao;
    }


    // Executa a operação de empréstimo
    private void realizarEmprestimo() {

        ItemLaboratorio item = comboItens.getValue();
        Pessoa pessoa = comboPessoas.getValue();

        if (item == null || pessoa == null) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);

            alerta.setTitle("Campos obrigatórios");
            alerta.setHeaderText("Não foi possível realizar o empréstimo.");
            alerta.setContentText(
                    "Selecione um item e um usuário antes de continuar."
            );

            alerta.showAndWait();
            return;
        }

        try {

            servico.realizarEmprestimo(
                    item.getPatrimonio(),
                    pessoa.getMatricula()
            );

            mensagemResultado.setStyle("-fx-text-fill: #16a34a;");
            mensagemResultado.setText("Empréstimo realizado com sucesso!");

            janela.atualizarRodape();

        } catch (ItemJaEmprestadoException e) {

            Alert alerta = new Alert(Alert.AlertType.WARNING);

            alerta.setTitle("Item indisponível");
            alerta.setHeaderText("Não foi possível realizar o empréstimo.");
            alerta.setContentText(e.getMessage());

            alerta.showAndWait();

        }
    }

}
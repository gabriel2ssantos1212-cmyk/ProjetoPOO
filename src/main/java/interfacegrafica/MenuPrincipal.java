
package interfacegrafica;

import interfacegrafica.Telas.*;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import servico.sistema.ServicoEmprestimos;

import java.io.File;

public class MenuPrincipal extends VBox {

    private final ServicoEmprestimos servico;
    private final JanelaPrincipal janela;

    private final File arquivoAcervo;
    private final File arquivoPessoas;


    public MenuPrincipal(JanelaPrincipal janela,
                         ServicoEmprestimos servico,
                         File arquivoAcervo,
                         File arquivoPessoas) {

        this.servico = servico;
        this.janela = janela;

        this.arquivoAcervo = arquivoAcervo;
        this.arquivoPessoas = arquivoPessoas;

        criarMenu();
    }

    private void criarMenu() {

        Label titulo = new Label("OPERAÇÕES");

        titulo.setStyle("""
            -fx-font-size: 16px;
            -fx-font-weight: bold;
            -fx-text-fill: #263238;
            """);

        Button btnItensAcervo = new Button("Mostrar Acervo");
        Button btnRealizarEmprestimo = new Button("Realizar empréstimo");
        Button btnRegistrarDevolucao = new Button("Registrar devolução");
        Button btnEmprestimosAtivos = new Button("Empréstimos ativos");
        Button btnHistorico = new Button("Histórico de empréstimos");
        Button btnEmprestimosPessoa = new Button("Empréstimos de uma pessoa");
        Button btnCadastrarItem = new Button("Cadastrar novo item");
        Button btnCadastrarPessoa = new Button("Cadastrar nova pessoa");
        Button btnSair = new Button("Sair");

        getChildren().addAll(
                titulo,
                btnItensAcervo,
                btnRealizarEmprestimo,
                btnRegistrarDevolucao,
                btnEmprestimosAtivos,
                btnHistorico,
                btnEmprestimosPessoa,
                btnCadastrarItem,
                btnCadastrarPessoa,
                btnSair
        );

        setSpacing(12);
        setPadding(new Insets(25, 15, 25, 20));
        setPrefWidth(220);

        setStyle("""
            -fx-background-color: #ffffff;
            -fx-border-color: #dddddd;
            -fx-border-width: 0 1 0 0;
            """);

        // Padronização dos botões
        for (javafx.scene.Node elemento : getChildren()) {

            if (elemento instanceof Button botao) {
                estilizarBotao(botao);
            }
        }

        // Eventos
        btnItensAcervo.setOnAction(event ->
                janela.mostrarTela(new TelaAcervo(servico))
        );

        btnRealizarEmprestimo.setOnAction(event ->
                janela.mostrarTela(new TelaEmprestimo(servico,janela))
        );



        btnRegistrarDevolucao.setOnAction(event ->
                janela.mostrarTela(new TelaDevolucao(servico,janela))
        );

        btnEmprestimosAtivos.setOnAction(event ->
                janela.mostrarTela(new TelaEmprestimosAtivos(servico))
        );

        btnHistorico.setOnAction(event ->
                janela.mostrarTela(new TelaHistorico(servico))
        );

        btnEmprestimosPessoa.setOnAction(event ->
                janela.mostrarTela(new TelaEmprestimosPessoa(servico))
        );

        btnCadastrarItem.setOnAction(event -> {

            TelaCadastroItem tela = new TelaCadastroItem(
                    janela.getScene().getWindow()
            );

            tela.showAndWait().ifPresent(item -> {

                servico.cadastrarItem(item,arquivoAcervo);

            });

        });

        btnCadastrarPessoa.setOnAction(event -> {

            TelaCadastroPessoas tela = new TelaCadastroPessoas(
                    janela.getScene().getWindow()
            );

            tela.showAndWait().ifPresent(pessoa -> {

                servico.cadastrarPessoa(pessoa,arquivoPessoas);

            });

        });

        btnSair.setOnAction(event ->

                janela.fecharJanela()

        );

    }

    private void estilizarBotao(Button botao) {

        botao.setPrefWidth(185);
        botao.setPrefHeight(42);
        botao.setMaxWidth(Double.MAX_VALUE);

        botao.setStyle("""
            -fx-font-size: 13px;
            -fx-text-fill: #263238;
            -fx-background-color: #f1f3f5;
            -fx-background-radius: 7px;
            -fx-cursor: hand;
            """);

        // Efeito ao passar o mouse
        botao.setOnMouseEntered(event ->
                botao.setStyle("""
                    -fx-font-size: 13px;
                    -fx-text-fill: white;
                    -fx-background-color: #34495e;
                    -fx-background-radius: 7px;
                    -fx-cursor: hand;
                    """)
        );

        botao.setOnMouseExited(event ->
                botao.setStyle("""
                    -fx-font-size: 13px;
                    -fx-text-fill: #263238;
                    -fx-background-color: #f1f3f5;
                    -fx-background-radius: 7px;
                    -fx-cursor: hand;
                    """)
        );
    }
}

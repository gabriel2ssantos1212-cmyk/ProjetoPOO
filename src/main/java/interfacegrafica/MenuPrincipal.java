package interfacegrafica;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import modelo.itens.ItemLaboratorio;
import servico.sistema.ServicoEmprestimos;

public class MenuPrincipal extends BorderPane {

    private final ServicoEmprestimos servico;
    private JanelaPrincipal janela;

    public MenuPrincipal(JanelaPrincipal janela, ServicoEmprestimos servico) {

        this.servico = servico;
        this.janela = janela;

        // Cria as duas partes principais
        VBox menuLateral = criarMenuLateral();
        GridPane gradeAcervo = criarGradeAcervo();

        // Posiciona cada parte na janela
        setLeft(menuLateral);
        setCenter(gradeAcervo);
    }

    private VBox criarMenuLateral() {

        Label titulo = new Label("OPERAÇÕES");

        Button btnItensDisponiveis = new Button("Itens disponíveis");
        Button btnRealizarEmprestimo = new Button("Realizar empréstimo");
        Button btnRegistrarDevolucao = new Button("Registrar devolução");
        Button btnEmprestimosAtivos = new Button("Empréstimos ativos");
        Button btnHistorico = new Button("Histórico de empréstimos");
        Button btnEmprestimosPessoa = new Button("Empréstimos de uma pessoa");
        Button btnCadastrarItem = new Button("Cadastrar novo item");
        Button btnCadastrarPessoa = new Button("Cadastrar nova pessoa");
        Button btnTotalMultas = new Button("Total de multas");
        Button btnListarUsuarios = new Button("Listar todos os usuários");
        Button btnSair = new Button("Sair");

        VBox menu = new VBox(12);

        menu.getChildren().addAll(
                titulo,
                btnItensDisponiveis,
                btnRealizarEmprestimo,
                btnRegistrarDevolucao,
                btnEmprestimosAtivos,
                btnHistorico,
                btnEmprestimosPessoa,
                btnCadastrarItem,
                btnCadastrarPessoa,
                btnTotalMultas,
                btnListarUsuarios,
                btnSair
        );

        menu.setStyle("-fx-padding: 20px;");

        return menu;
    }

    private GridPane criarGradeAcervo() {

        GridPane grade = new GridPane();

        grade.setHgap(15);
        grade.setVgap(10);
        grade.setStyle("-fx-padding: 20px;");

        // Cabeçalho da grade
        grade.add(new Label("Patrimônio"), 0, 0);
        grade.add(new Label("Tipo"), 1, 0);
        grade.add(new Label("Descrição"), 2, 0);
        grade.add(new Label("Situação"), 3, 0);

        int linhaInicialItens = 1;

        for(ItemLaboratorio item : servico.getListaItens()){

            grade.add(new Label(item.toString()),0,linhaInicialItens);
            linhaInicialItens++;

        }

        // Os itens reais serão adicionados aqui,
        // utilizando os dados fornecidos pelo serviço.

        return grade;
    }
}

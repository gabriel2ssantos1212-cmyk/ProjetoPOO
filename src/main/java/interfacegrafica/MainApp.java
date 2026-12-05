package interfacegrafica;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import modelo.Pessoa;
import modelo.itens.ItemLaboratorio;
import servico.manipuladorestexto.ConversorItensLaboratorio;
import servico.manipuladorestexto.ConversorPessoas;
import servico.sistema.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class MainApp extends Application {

    ServicoEmprestimos servicoEmprestimos;

    public void inicializarSistema(){

        File pessoas = new File("persistencia/pessoas.csv");
        File acervo = new File("persistencia/acervo.csv");

        ConversorPessoas conversorPessoas = new ConversorPessoas();

        ConversorItensLaboratorio conversorItensLaboratorio = new ConversorItensLaboratorio();

        ArrayList<Pessoa> listaPessoas;
        ArrayList<ItemLaboratorio> listaItensLaboratorio;

        try {
            listaPessoas = conversorPessoas.carregar(pessoas);

            listaItensLaboratorio = conversorItensLaboratorio.carregar(acervo);

            System.out.println("Dados carregados com sucesso!");

        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Erro ao carregar os dados: " + e.getMessage());
            return;
        }


        servicoEmprestimos = new ServicoEmprestimos(
                listaItensLaboratorio,
                listaPessoas
        );

    }


    @Override
    public void start(Stage palco) {

        inicializarSistema();

        JanelaPrincipal janela = new JanelaPrincipal(servicoEmprestimos);

        Scene cena = new Scene(janela, 500, 450);

        palco.setTitle("Controle de Empréstimos");
        palco.setScene(cena);
        palco.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
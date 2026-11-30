import conversortexto.*;
import itens.*;
import sistema.ServicoEmprestimos;
import usuarios.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        File pessoas = new File("src/sistema/pessoas.csv");
        File acervo = new File("src/sistema/acervo.csv");

        ConversorPessoas conversorPessoas =
                new ConversorPessoas();

        ConversorItensLaboratorio conversorItensLaboratorio =
                new ConversorItensLaboratorio();

        ArrayList<Pessoa> listaPessoas = new ArrayList<>();
        ArrayList<ItemLaboratorio> listaItensLaboratorio = new ArrayList<>();

        try {

            listaPessoas =
                    conversorPessoas.carregar(pessoas);

            listaItensLaboratorio =
                    conversorItensLaboratorio.carregar(acervo);

            System.out.println("Dados carregados!");

        } catch (IOException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        ServicoEmprestimos servicoEmprestimos = new ServicoEmprestimos(
                listaItensLaboratorio,
                listaPessoas
        );

        servicoEmprestimos.exibirTodosItens();
        servicoEmprestimos.realizarEmprestimo("PAT-1001","202615029001");
        servicoEmprestimos.exibirTodosEmprestimos();

    }
}

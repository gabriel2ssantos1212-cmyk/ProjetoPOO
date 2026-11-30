
import conversortexto.*;
import itens.*;
import sistema.*;
import usuarios.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        File pessoas = new File("src/sistema/pessoas.csv");
        File acervo = new File("src/sistema/acervo.csv");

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

        ServicoEmprestimos servicoEmprestimos = new ServicoEmprestimos(listaItensLaboratorio, listaPessoas);

        System.out.println("===== TESTE DE CARREGAMENTO =====");
        System.out.println("Pessoas carregadas: " + listaPessoas.size());
        System.out.println("Itens carregados: " + listaItensLaboratorio.size());
        System.out.println("=================================");

        Scanner sc = new Scanner(System.in);

        int opcao = -1;

        do {

            System.out.println("\n===== CONTROLE DE EMPRÉSTIMOS =====");
            System.out.println("1 - Listar todos os itens");
            System.out.println("2 - Listar itens disponíveis");
            System.out.println("3 - Realizar empréstimo");
            System.out.println("4 - Registrar devolução");
            System.out.println("5 - Listar empréstimos ativos");
            System.out.println("6 - Listar histórico de empréstimos");
            System.out.println("7 - Consultar empréstimos de uma pessoa");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Digite uma opção numérica válida.");
                continue;
            }

            try {

                switch (opcao) {

                    case 1:
                        servicoEmprestimos.exibirTodosItens();
                        break;

                    case 2:
                        servicoEmprestimos.exibirItensDisponiveis();
                        break;

                    case 3:
                        System.out.print("Informe o patrimônio do item: ");
                        String patrimonioEmprestimo = sc.nextLine();

                        System.out.print("Informe a matrícula da pessoa: ");
                        String matricula = sc.nextLine();

                        servicoEmprestimos.realizarEmprestimo(patrimonioEmprestimo, matricula);

                        System.out.println("Empréstimo realizado com sucesso!");
                        break;

                    case 4:
                        System.out.print("Informe o patrimônio do item: ");
                        String patrimonioDevolucao = sc.nextLine();

                        servicoEmprestimos.registrarDevolucao(patrimonioDevolucao);

                        System.out.println("Devolução registrada com sucesso!");
                        break;

                    case 5:
                        servicoEmprestimos.exibirEmprestimosAtivos();
                        break;

                    case 6:
                        servicoEmprestimos.exibirTodosEmprestimos();
                        break;

                    case 7:
                        System.out.print(
                                "Informe a matrícula da pessoa: "
                        );
                        String matriculaConsulta =
                                sc.nextLine();

                        Pessoa pessoaEncontrada = null;

                        for (Pessoa pessoa : listaPessoas) {
                            if (pessoa.getMatricula().equals(matriculaConsulta.trim())) {
                                pessoaEncontrada = pessoa;
                                break;
                            }
                        }

                        if (pessoaEncontrada == null) {
                            System.out.println("Pessoa não encontrada.");
                        } 
                        else {
                            servicoEmprestimos.exibirEmprestimosPessoa(pessoaEncontrada);
                        }
                        break;

                    case 0:
                        System.out.println("Encerrando o sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (ItemJaEmprestadoException e) {
                System.out.println(e.getMessage());

            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }

        } while (opcao != 0);

        sc.close();
    }
}

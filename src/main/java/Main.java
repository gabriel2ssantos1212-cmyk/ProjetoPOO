
import modelo.Pessoa;
import modelo.itens.ItemLaboratorio;
import modelo.excecoes.ItemJaEmprestadoException;
import servico.sistema.ServicoEmprestimos;
import servico.manipuladorestexto.ConversorItensLaboratorio;
import servico.manipuladorestexto.ConversorPessoas;

import javafx.application.Application;
import ui.JanelaPrincipal;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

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


        ServicoEmprestimos servicoEmprestimos = new ServicoEmprestimos(
                listaItensLaboratorio,
                listaPessoas
                );

        JanelaPrincipal.configurarServico(servicoEmprestimos);

        Application.launch(JanelaPrincipal.class, args);

        Scanner sc = new Scanner(System.in);

        int opcao = -1;

        do {

            System.out.println("\n===== CONTROLE DE EMPRÉSTIMOS =====");
            System.out.println("1 - Listar todos os itens");
            System.out.println("2 - Listar todos os itens disponíveis");
            System.out.println("3 - Realizar empréstimo");
            System.out.println("4 - Registrar devolução");
            System.out.println("5 - Listar empréstimos ativos");
            System.out.println("6 - Listar histórico de empréstimos");
            System.out.println("7 - Consultar empréstimos de uma pessoa");
            System.out.println("8 - Cadastrar novo item");
            System.out.println("9 - Cadastrar nova pessoa");
            System.out.println("10 - Exibir valor total de multas");
            System.out.println("11 - Exibir todos os usuários");
            System.out.println("0 - Sair");
            System.out.print("- Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Digite uma opção numérica válida.");
                continue;
            }

            try {

                switch (opcao) {

                    case 1: {
                        servicoEmprestimos.exibirTodosItens();
                        break;
                    }
                    case 2: {
                        servicoEmprestimos.exibirItensDisponiveis();
                        break;
                    }
                    case 3: {
                        System.out.print("Informe o patrimônio do item: ");
                        String patrimonioEmprestimo = sc.nextLine();

                        System.out.print("Informe a matrícula da pessoa: ");
                        String matricula = sc.nextLine();

                        servicoEmprestimos.realizarEmprestimo(patrimonioEmprestimo, matricula);

                        System.out.println("Empréstimo realizado com sucesso!");
                        break;
                    }
                    case 4: {
                        System.out.print("Informe o patrimônio do item: ");
                        String patrimonioDevolucao = sc.nextLine();

                        servicoEmprestimos.registrarDevolucao(patrimonioDevolucao);

                        System.out.println("Devolução registrada com sucesso!");
                        break;
                    }
                    case 5: {
                        servicoEmprestimos.exibirEmprestimosAtivos();
                        break;
                    }
                    case 6: {
                        servicoEmprestimos.exibirTodosEmprestimos();
                        break;
                    }
                    case 7: {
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
                    }
                    case 8: {
                            System.out.println("\n===== CADASTRAR NOVO ITEM =====");
                            System.out.println("1 - Notebook");
                            System.out.println("2 - Projetor");
                            System.out.println("3 - Kit de componentes");
                            System.out.print("Escolha o tipo: ");

                            int tipoEscolhido;
                            
                            try {
                                tipoEscolhido = Integer.parseInt(sc.nextLine());
                            }  catch (NumberFormatException e) {
                                System.out.println("Digite uma opção numérica válida.");
                                break;
                            }

                            String tipoItem = null;

                            switch (tipoEscolhido) {
                                case 1:
                                    tipoItem = "Notebook";
                                    break;

                                case 2:
                                    tipoItem = "Projetor";
                                    break;

                                case 3:
                                    tipoItem = "Kit de componentes";
                                    break;

                                default:
                                    System.out.println("Tipo inválido.");
                                    break;
                            }

                            if(tipoItem == null){
                                break;
                            }

                            if (tipoEscolhido < 1 || tipoEscolhido > 3) {
                                break;
                            }

                            System.out.print("Informe o patrimônio: ");
                            String novoPatrimonio = sc.nextLine();

                            System.out.print("Informe a descrição: ");
                            String novaDescricao = sc.nextLine();

                            if(novaDescricao.isBlank() || novoPatrimonio.isBlank()){

                                System.out.println("Digite informações válidas!");
                                break;

                            }

                            ItemLaboratorio novoItem = conversorItensLaboratorio.criarItem(
                                    tipoItem, novoPatrimonio, novaDescricao);

                            servicoEmprestimos.cadastrarItem(novoItem, acervo);
                            System.out.println("Item cadastrado com sucesso!");
                            break;
                    }
                    case 9: {
                        System.out.println("\n===== CADASTRAR NOVA PESSOA =====");
                        System.out.print("Digite a matrícula: ");
                        String novaMatricula = sc.nextLine();

                        if(novaMatricula.isBlank()){

                            System.out.println("Digite uma matrícula válida!");
                            break;

                        }

                        System.out.print("Digite o nome: ");
                        String novoNome = sc.nextLine();

                        Pessoa novaPessoa = null;

                        if(novoNome.isBlank()){
                            novaPessoa = conversorPessoas.criarPessoa(novaMatricula);
                        } else {
                            novaPessoa = conversorPessoas.criarPessoa(novaMatricula,novoNome);
                        }

                        servicoEmprestimos.cadastrarPessoa(novaPessoa,pessoas);
                        System.out.println("Pessoa cadastrada com sucesso!");
                        break;
                    }

                    case 10: {

                        double totalMultas = servicoEmprestimos.calcularTotalMultas();
                        System.out.println(
                                "O valor total de multas pendentes no sistema é: R$" + String.format("%.2f",totalMultas)
                        );
                        break;

                    }

                    case 11: {

                        servicoEmprestimos.exibirTodasPessoas();
                        break;

                    }


                    case 0:
                        System.out.println("Encerrando o servico.sistema...");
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

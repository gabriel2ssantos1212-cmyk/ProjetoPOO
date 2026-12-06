package servico.sistema;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import modelo.Emprestimo;
import modelo.itens.ItemLaboratorio;
import modelo.Pessoa;
import modelo.excecoes.ItemJaEmprestadoException;
import servico.manipuladorestexto.EscritorCSV;

public class ServicoEmprestimos {
    private final ArrayList<ItemLaboratorio> listaItens;
    private final ArrayList<Pessoa> listaPessoas;
    private final ArrayList<Emprestimo> listaEmprestimos;

    public ServicoEmprestimos(ArrayList<ItemLaboratorio> listaItens,
                              ArrayList<Pessoa> listaPessoas) {

        if(listaItens == null || listaPessoas == null){
          throw new IllegalArgumentException("As listas de modelo.usuarios.itens e pessoas são obrigatórias.");
        }
        this.listaItens = listaItens;
        this.listaPessoas = listaPessoas;
        this.listaEmprestimos = new ArrayList<>();
    }

    private ItemLaboratorio buscarItem(String patrimonio) {

        if(patrimonio == null || patrimonio.isBlank()) {
            throw new IllegalArgumentException("O patrimônio do item deve ser informado.");
        }

        for(ItemLaboratorio item : listaItens) {
            if(item.getPatrimonio().equals(patrimonio.trim())) {
                return item;
            }
        }

        throw new IllegalArgumentException("Item não encontrado: " + patrimonio);
    }

    private Pessoa buscarPessoa(String matricula) {

        if(matricula == null || matricula.isBlank()) {
            throw new IllegalArgumentException("A matrícula da pessoa deve ser informada.");
        }

        for(Pessoa pessoa : listaPessoas) {

            if(pessoa.getMatricula().equals(matricula.trim())) {
                return pessoa;
            }
        }
        throw new IllegalArgumentException("Pessoa não encontrada: " + matricula);
    }

    private Emprestimo buscarEmprestimo(String patrimonio) {
        for(Emprestimo emprestimo : listaEmprestimos) {

            if(emprestimo.getItemLaboratorio()
                    .getPatrimonio().equals(patrimonio) && !emprestimo.estaDevolvido()){
                return emprestimo;
            }
        }
        return null;
    }

    public void realizarEmprestimo(String patrimonio, String matricula) {

        ItemLaboratorio item = buscarItem(patrimonio);
        Pessoa pessoa = buscarPessoa(matricula);

        if(buscarEmprestimo(item.getPatrimonio()) != null) {
            throw new ItemJaEmprestadoException("O item " + patrimonio + " já está emprestado.");
        }

        Emprestimo emprestimo = new Emprestimo(item, pessoa);
        listaEmprestimos.add(emprestimo);

    }

    public void registrarDevolucao(String patrimonio) {

        ItemLaboratorio item = buscarItem(patrimonio);

        Emprestimo emprestimo = buscarEmprestimo(item.getPatrimonio());

        if(emprestimo == null) {
            throw new IllegalArgumentException("Não existe empréstimo ativo para o item " + patrimonio + ".");
        }

        emprestimo.registrarDevolucao();

    }

    public ArrayList<Emprestimo> listarEmprestimosAtivos() {

        ArrayList<Emprestimo> emprestimosAtivos = new ArrayList<>();

        for(Emprestimo emprestimo : listaEmprestimos) {
            if(!emprestimo.estaDevolvido()) {
                emprestimosAtivos.add(emprestimo);
            }
        }
        return emprestimosAtivos;
    }

    public ArrayList<ItemLaboratorio> listarItensDisponiveis() {

        ArrayList<ItemLaboratorio> itensDisponiveis = new ArrayList<>();

        for(ItemLaboratorio item : listaItens) {
            if(!itemJaEmprestado(item)) {
                itensDisponiveis.add(item);
            }
        }
        return itensDisponiveis;
    }

    public ArrayList<ItemLaboratorio> listarItensEmprestados() {

        ArrayList<ItemLaboratorio> itensEmprestados = new ArrayList<>();

        for(ItemLaboratorio item : listaItens) {
            if(itemJaEmprestado(item)) {
                itensEmprestados.add(item);
            }
        }
        return itensEmprestados;
    }



    public ArrayList<Emprestimo> listarTodosEmprestimos(Pessoa pessoa) {

        if(pessoa == null) {
            throw new IllegalArgumentException("A pessoa informada é obrigatória.");
        }

        ArrayList<Emprestimo> emprestimosPessoa = new ArrayList<>();

        for(Emprestimo emprestimo : listaEmprestimos) {
            if(emprestimo.getPessoaDevedora().equals(pessoa)) {
                emprestimosPessoa.add(emprestimo);
            }
        }

        return emprestimosPessoa;
    }

    public ArrayList<Emprestimo> getListaEmprestimos() {
        return new ArrayList<>(listaEmprestimos);
    }

    public ArrayList<ItemLaboratorio> getListaItens() {
        return new ArrayList<>(listaItens);
    }

    public ArrayList<Pessoa> getListaPessoas() {
        return new ArrayList<>(listaPessoas);
    }

    public boolean itemJaEmprestado(ItemLaboratorio item){

        return buscarEmprestimo(item.getPatrimonio()) != null;

    }

    public void exibirTodosEmprestimos(){

        if(listaEmprestimos.isEmpty()){
            System.out.println("Nenhum Empréstimo registrado..");
            return;
        }

        for(Emprestimo emprestimo : listaEmprestimos){

            System.out.println(emprestimo + "\n");

        }

    }

    public void exibirEmprestimosAtivos(){

        if(listarEmprestimosAtivos().isEmpty()){

            System.out.println("Nenhum Empréstimo Ativo..");
            return;

        }

        for(Emprestimo emprestimo : listarEmprestimosAtivos()){

            System.out.println(emprestimo + "\n");

        }

    }

    public void exibirEmprestimosPessoa(Pessoa pessoa){

        ArrayList<Emprestimo> emprestimosPessoa = listarTodosEmprestimos(pessoa);

        if(emprestimosPessoa.isEmpty()){

            System.out.println("Essa pessoa não possui empréstimos registrados." + "\n");
            return;

        }

        for(Emprestimo emprestimo : emprestimosPessoa){

            System.out.println(emprestimo + "\n");

        }

    }

    public void exibirTodosItens(){

        for(ItemLaboratorio item : listaItens){

            System.out.println(item + "\n");

        }

    }

    public ArrayList<ItemLaboratorio> listarTodosItens() {

        return new ArrayList<>(listaItens);

    }

    public void exibirItensDisponiveis(){

        for(ItemLaboratorio item : listarItensDisponiveis()){

            System.out.println(item + "\n");

        }

    }

    public void exibirTodasPessoas(){

        for(Pessoa pessoa : listaPessoas){

            System.out.println(pessoa + "\n");

        }

    }

    public void cadastrarItem(ItemLaboratorio novoItem, File arquivoItens) {

        if (novoItem == null) {
            throw new IllegalArgumentException("O item informado é obrigatório.");
        }

        for (ItemLaboratorio item : listaItens) {

            if (item.getPatrimonio().trim().equalsIgnoreCase(
                    novoItem.getPatrimonio().trim())
            ) {

                throw new IllegalArgumentException(
                        "Já existe um item cadastrado com o patrimônio " +
                                novoItem.getPatrimonio());
            }
        }

        try {

            listaItens.add(novoItem);
            EscritorCSV.escrever(arquivoItens, novoItem);

        } catch (IOException e) {
            throw new RuntimeException("Erro ao cadastrar item no arquivo CSV.", e);
        }

    }

    public void cadastrarPessoa(Pessoa novaPessoa, File arquivoPessoas) {

        if (novaPessoa == null) {
            throw new IllegalArgumentException("A pessoa informada é obrigatória.");
        }

        for (Pessoa pessoa : listaPessoas) {

            if (pessoa.getMatricula().trim().equalsIgnoreCase(
                    novaPessoa.getMatricula().trim())
            ) {

                throw new IllegalArgumentException(
                        "Já existe uma pessoa cadastrada com a matrícula " +
                                novaPessoa.getMatricula());
            }
        }

        try {

            listaPessoas.add(novaPessoa);
            EscritorCSV.escrever(arquivoPessoas, novaPessoa);

        } catch (IOException e) {
            throw new RuntimeException("Erro ao cadastrar pessoa no arquivo CSV.", e);
        }

    }
    public double calcularTotalMultas() {
        double total = 0.0;

        for (Emprestimo emprestimo : listaEmprestimos) {
            total += emprestimo.getValorMulta();
        }
        return total;
    }

}
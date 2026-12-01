package servico.manipuladorestexto;

import modelo.Pessoa;
import modelo.itens.ItemLaboratorio;

import java.io.File;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.List;

public class EscritorCSV {

    public static void escrever(File arquivo, List<String> linhas)
            throws IOException {

        try (BufferedWriter escritor = new BufferedWriter(
                new FileWriter(arquivo, true))) {

            for (String linha : linhas) {
                escritor.write(linha);
                escritor.newLine();
            }
        }
    }

    public static void escrever(File arquivo, ItemLaboratorio novoItem)
            throws IOException {

        try (BufferedWriter escritor = new BufferedWriter(
                new FileWriter(arquivo, true))) {

            List<String> itemFormatado = List.of(
                    novoItem.getClass().getSimpleName(),
                    novoItem.getPatrimonio(),
                    novoItem.getDescricao()
                    );

            String itemFormatadoLinha = formatarLinha(itemFormatado);

            escritor.write(itemFormatadoLinha);
            escritor.newLine();
        }
    }

    public static void escrever(File arquivo, Pessoa pessoa)
            throws IOException {

        try (BufferedWriter escritor = new BufferedWriter(
                new FileWriter(arquivo, true))) {

            List<String> pessoaFormatada = List.of(
                    pessoa.getMatricula(),
                    pessoa.getNome()
            );

            String pessoaFormatadaLinha = formatarLinha(pessoaFormatada);

            escritor.write(pessoaFormatadaLinha);
            escritor.newLine();
        }
    }

    private static String formatarLinha(List<String> dados) {
        return String.join(";", dados);
    }

}
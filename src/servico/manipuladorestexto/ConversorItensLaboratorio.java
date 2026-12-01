package servico.manipuladorestexto;

import modelo.itens.ItemLaboratorio;
import modelo.itens.KitComponentes;
import modelo.itens.Notebook;
import modelo.itens.Projetor;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class ConversorItensLaboratorio {

    private ItemLaboratorio traduzirItem(String[] registro) {

        switch (registro[0].toUpperCase()) {

            case "NOTEBOOK":
                return new Notebook(registro[1], registro[2]);

            case "PROJETOR":
                return new Projetor(registro[1], registro[2]);

            case "KIT DE COMPONENTES":
                return new KitComponentes(registro[1], registro[2]);

            default:
                throw new IllegalArgumentException(
                        "Tipo desconhecido: " + registro[0]
                );
        }
    }

    public ArrayList<ItemLaboratorio> carregar(File arquivo)
            throws IOException {

        ArrayList<String[]> registros = LeitorCSV.ler(arquivo);
        ArrayList<ItemLaboratorio> itensLaboratorio = new ArrayList<>();

        for (String[] registro : registros) {

            if (registro.length != 3) {
                throw new IllegalArgumentException("Registro fora dos padrões de ItemLaboratorio");
            }

            ItemLaboratorio novoItemLaboratorio = traduzirItem(registro);

            itensLaboratorio.add(novoItemLaboratorio);
        }

        return itensLaboratorio;
    }

    public ItemLaboratorio criarItem(
        String tipo,
        String patrimonio,
        String descricao) {

        String tipoNormalizado = tipo.trim().toUpperCase();

        switch (tipoNormalizado) {

            case "NOTEBOOK":
                return new Notebook(patrimonio, descricao);

            case "PROJETOR":
                return new Projetor(patrimonio, descricao);

            case "KIT DE COMPONENTES":
                return new KitComponentes(patrimonio, descricao);

            default:
                throw new IllegalArgumentException("Tipo de item inválido: " + tipo);
        }
    }
}

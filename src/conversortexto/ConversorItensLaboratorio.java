package conversortexto;

import itens.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

//requer maior atenção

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

    public ArrayList<itens.ItemLaboratorio> carregar(File arquivo)
            throws IOException {

        CsvReader leitor = new CsvReader();

        ArrayList<String[]> registros = leitor.ler(arquivo);
        ArrayList<itens.ItemLaboratorio> itensLaboratorio = new ArrayList<>();

        for (String[] registro : registros) {

            if (registro.length != 3) {
                throw new IllegalArgumentException(
                        "Registro fora dos padrões de ItemLaboratorio"
                );
            }

            ItemLaboratorio novoItemLaboratorio = traduzirItem(registro);

            itensLaboratorio.add(novoItemLaboratorio);
        }

        return itensLaboratorio;
    }
}

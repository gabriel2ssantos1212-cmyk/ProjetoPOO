package conversortexto;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import usuarios.Pessoa;

public class ConversorPessoas {

    public ArrayList<Pessoa> carregar(File arquivo)
            throws IOException {

        LeitorCSV leitor = new LeitorCSV();

        ArrayList<String[]> registros = leitor.ler(arquivo);
        ArrayList<Pessoa> pessoas = new ArrayList<>();

        for (String[] registro : registros) {

            if (registro.length != 2) {
                throw new IllegalArgumentException(
                        "Registro fora dos padrões de Pessoa"
                );
            }

            Pessoa pessoa = new Pessoa(
                    registro[0],
                    registro[1]
            );

            pessoas.add(pessoa);
        }

        return pessoas;
    }
}

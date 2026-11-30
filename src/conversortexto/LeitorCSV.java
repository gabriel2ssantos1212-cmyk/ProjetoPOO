package conversortexto;
import java.io.*;
import java.util.*;

public class LeitorCSV {

    public ArrayList<String[]> ler(File arquivo) throws IOException {

        ArrayList<String[]> registros = new ArrayList<>();

        try (BufferedReader leitor =
                     new BufferedReader(new FileReader(arquivo))) {

            String linha;

            while ((linha = leitor.readLine()) != null) {

                linha = linha.trim();

                if (linha.isEmpty() || linha.startsWith("#")) {
                    continue;
                }

                registros.add(linha.split(";", -1));
            }
        }

        return registros;
    }
}

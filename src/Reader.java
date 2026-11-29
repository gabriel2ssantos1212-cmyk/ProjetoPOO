import java.io.*;
import java.util.*;
public class Reader{
	String[][] Select(File arquivo){
		ArrayList<String> lista = new ArrayList<>();
		try (BufferedReader leitor = new BufferedReader(new FileReader(arquivo))){
            String linha;
            while ((linha = leitor.readLine())!=null){
            if (!linha.startsWith("#") && !linha.startsWith(" ")){
                lista.add(linha);
                }
            }
        } catch (IOException e) {
            System.out.println("Não consegui ler o CSV.");
            System.out.println("Erro: " + e.getMessage());
            System.out.println("Pasta existe? " + arquivo.exists());
            System.out.println("É diretório? " + arquivo.isDirectory());
            System.out.println("CSV existe? " + arquivo.exists());
            }
        String[][] produtos = new String[lista.size()][];
        for (int i = 0; i < produtos.length; i++) {
            produtos[i] = lista.get(i).split(";");
            }
            return produtos;
        }
}

package OBJ2.exercicio.ex8;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class ArmazerArquivo {
    public static void main(String[] args) {
        String caminhoArquivo = "arquivo.txt"; // substitua pelo caminho do seu arquivo
        ArrayList<String> linhas = new ArrayList<>();

        try (BufferedReader leitor = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            while ((linha = leitor.readLine()) != null) {
                linhas.add(linha);
            }

            // Exibe o conteúdo do vetor
            System.out.println("Conteúdo do arquivo armazenado no vetor:");
            for (int i = 0; i < linhas.size(); i++) {
                System.out.println("Linha " + (i + 1) + ": " + linhas.get(i));
            }

        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
    }
}

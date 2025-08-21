
package OBJ2.exercicio.ex9;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class PalavraMaisLonga {
    public static void main(String[] args) {
        String caminhoArquivo = "arquivo.txt"; // Substitua pelo caminho do seu arquivo

        String palavraMaisLonga = "";
        int comprimentoMaior = 0;

        try (BufferedReader leitor = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;

            while ((linha = leitor.readLine()) != null) {
                // Divide a linha em palavras, removendo pontuação
                String[] palavras = linha.split("\\W+");

                for (String palavra : palavras) {
                    if (palavra.length() > comprimentoMaior) {
                        palavraMaisLonga = palavra;
                        comprimentoMaior = palavra.length();
                    }
                }
            }

            if (!palavraMaisLonga.isEmpty()) {
                System.out.println("A palavra mais longa é: " + palavraMaisLonga);
                System.out.println("Comprimento: " + comprimentoMaior);
            } else {
                System.out.println("O arquivo não contém palavras.");
            }

        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
    }
}


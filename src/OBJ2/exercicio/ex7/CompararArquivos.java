package OBJ2.exercicio.ex7;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CompararArquivos {

    public static void main(String[] args) {
        String caminhoArquivo1 = "arquivo1.txt";
        String caminhoArquivo2 = "arquivo2.txt";

        try (
            BufferedReader leitor1 = new BufferedReader(new FileReader(caminhoArquivo1));
            BufferedReader leitor2 = new BufferedReader(new FileReader(caminhoArquivo2));
        ) {
            String linha1, linha2;
            int numeroLinha = 1;

            while ((linha1 = leitor1.readLine()) != null & (linha2 = leitor2.readLine()) != null) {
                int comparacao = linha1.compareTo(linha2);

                if (comparacao < 0) {
                    System.out.println("Na linha " + numeroLinha + ": Arquivo1 vem antes de Arquivo2.");
                    return;
                } else if (comparacao > 0) {
                    System.out.println("Na linha " + numeroLinha + ": Arquivo2 vem antes de Arquivo1.");
                    return;
                }

                numeroLinha++;
            }

            // Se um dos arquivos for maior
            if (linha1 != null) {
                System.out.println("Arquivo2 terminou antes. Arquivo1 vem depois lexicograficamente.");
            } else if (linha2 != null) {
                System.out.println("Arquivo1 terminou antes. Arquivo2 vem depois lexicograficamente.");
            } else {
                System.out.println("Os arquivos são lexicograficamente iguais.");
            }

        } catch (IOException e) {
            System.err.println("Erro ao ler arquivos: " + e.getMessage());
        }
    }
}

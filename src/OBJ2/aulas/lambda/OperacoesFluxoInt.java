package OBJ2.aulas.lambda;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class OperacoesFluxoInt {

    public static void main(String[] args) {
        int vetor[] = {3, 10, 6, 1, 4, 8, 2, 5, 9, 7};

        //Operação terminal
        IntStream.of(vetor).forEach((e) -> System.out.print(e + " "));
        System.out.println("");

        System.out.println("Pares");

        IntStream.of(vetor).forEach((e) -> {
            if (e % 2 == 0) {
                System.out.print(e + " ");
            }
        });
        System.out.println("");

        int max = IntStream.of(vetor).max().getAsInt();
        int min = IntStream.of(vetor).min().getAsInt();
        int soma = IntStream.of(vetor).sum();
        double media = IntStream.of(vetor).average().getAsDouble();

        System.out.printf("Max = %d Min = %d Soma = %d Média = %f\n", max, min, soma, media);

        int somatorio = IntStream.of(vetor).reduce(0, (x, y) -> x + y);

        System.out.println("Somatório: " + somatorio);

        int produtorio = IntStream.of(vetor).reduce(1, (x, y) -> x * y);

        System.out.println("Produtório: " + produtorio);

        // operações intermediárias
        int somatorioPares = IntStream.of(vetor).filter(i -> i % 2 == 0).reduce(0, (x, y) -> x + y);
        System.out.println("Somatorio Pares:");
        System.out.println(somatorioPares + "\n");

        System.out.println("Impares Filtrados Ordenados:");
        IntStream.of(vetor).filter(i -> i % 2 != 0).sorted().forEach((i) -> System.out.print(i + " "));
        System.out.println("\n");

        System.out.println("Impares Dobrados Ordenados:");
        IntStream.of(vetor).filter(i -> i % 2 != 0).map((i) -> i * 2).sorted().forEach((i) -> System.out.print(i + " "));
        System.out.println("\n");

        Integer array[] = {3, 10, 6, 1, 4, 8, 2, 5, 9, 7};
        List imparesDobrados
                = Arrays.stream(array)
                        .filter(i -> i % 2 != 0)
                        .map((i) -> i * 2)
                        .sorted()
                        .collect(Collectors.toList());
        System.out.println("Impares dobrados ordenados" + imparesDobrados);

    }

}

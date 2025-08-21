package exercicios.lista2013.cap2.ex24;

public class Main {
    public static void main(String[] args) {
        Data data1 = new Data(15, 10, 2024);
        Data data2 = new Data(29, 11, 2023);

        // Exibindo as duas datas
        System.out.println("Data 1: ");
        data1.exibirData();

        System.out.println("Data 2: ");
        data2.exibirData();

        // Duplicando os valores de data2 em data1
        data2.duplicaData(data1);

        // Exibindo data1 após a duplicação
        System.out.println("\nApós duplicar data1 em data2:");
        data2.exibirData();
    }
}

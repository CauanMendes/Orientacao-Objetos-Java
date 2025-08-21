
package exercicios.lista2013.cap2.ex30;

public class Main {
    public static void main(String[] args) {
        
            Data data1 = new Data(29, 2, 2024); // Ano bissexto
            data1.exibirData();
            
            Data data2 = new Data(29, 2, 2023); // Ano não é bissexto
            data2.exibirData();


    }
}

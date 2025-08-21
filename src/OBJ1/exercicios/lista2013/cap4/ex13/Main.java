package exercicios.lista2013.cap4.ex13;

public class Main {
    public static void main(String[] args) {
        NumeroComplexo c1 = new NumeroComplexo();
        NumeroComplexo c2 = new NumeroComplexo(2);
        NumeroComplexo c3 = new NumeroComplexo(3, 4);
        
        System.out.println(c1.eIgual(0, 0));

        c3.multiplicacao(5, -2);
        
        c3.divisao(2, -1);
        
        c2.soma(4, 3);
        
        c2.subtracao(1, 3);

    }
}

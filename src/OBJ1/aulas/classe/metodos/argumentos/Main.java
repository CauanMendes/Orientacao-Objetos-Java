
package aulas.classe.metodos.argumentos;

public class Main {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();
        
        double aux = calc.somatorio(13.25, 5.0);
        System.out.println(aux);
        
        double[] vetor = new double[5];
        vetor[0] = 11.0;
        vetor[1] = 41.0;
        vetor[2] = 16.0;
        vetor[3] = 21.0;
        vetor[4] = 13.0;
        
        aux = calc.somatorio(vetor);
        System.out.println(aux);
    }
}


package aulas.classe.metodos.argumentos;


public class Calculadora {
    public double somatorio(double... vetor){
        double resultado = 0.0;
        
        for(int i = 0; i < vetor.length; i++){
            resultado += vetor[i];
        }
        return resultado;
    }
}

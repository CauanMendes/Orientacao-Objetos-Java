package aulas.variavel.composta;

import java.util.Arrays;

public class ArrayUnidD {
    public static void main(String[] args) {
        int[] vetor;
        vetor = new int[5];
        vetor = new int[25];//perde a alocação anterior (linha 9)
        
        final int TAMANHO = 5;
        vetor =  new int[TAMANHO];
        
        vetor[0] = 5;
        vetor[1] = 2;
        vetor[2] = -2;
        vetor[3] = 3;
        vetor[4] = 4;
        
        System.out.println("Indice\tValor");
        
        for(int i = 0; i < vetor.length; i++){
            System.out.println(i + "\t " + vetor[i]);
        }
        
        System.out.println("===========");
        
        //forech
        
        System.out.println("Valor");
        for(int v : vetor){
            System.out.println(v);
        }
        
        System.out.println("===========");
        
        System.out.println("Operador Array.soma(vetor) : " + OperadorArray.soma(vetor));
        
        System.out.println("===========");
        
        OperadorArray.preencher(vetor, 30);
        
         System.out.println("Valor");
        for(int v : vetor){
            System.out.println(v);
        }
        
        Arrays.fill(vetor, 2);
        
         System.out.println("Valor");
        for(int v : vetor){
            System.out.println(v);
        }
        
        System.out.println("===========");
        
        Ponto p = new Ponto(13.0, 13.0);
        System.out.println(p); // implicito metodo toString

        
        
        Ponto[] pontos = new Ponto[5];
        
        System.out.println(pontos[1]);
        
        pontos[3] = p;// p e pontos[3] possuem/apontam para o mesmo objeto (referência) da classe Ponto
        
        pontos[3].setX(0.25);
        pontos[3].setY(0.25);
        
        pontos[2] = new Ponto(5.0, 5.0);
        
        for(int i = 0; i < pontos.length; i++){
            System.out.println(i + " " + pontos[i]);
        }
    }
}

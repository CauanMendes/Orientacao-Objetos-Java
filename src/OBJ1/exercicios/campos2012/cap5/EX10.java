package exercicios.campos2012.cap5;

import java.util.Scanner;

public class EX10 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        
        int num = 0;
        int somaprimo = 0;
        int somapar = 0;
        
        for(int i = 0; i < 10; i++){
        
            System.out.print("Informe número: ");
            num = console.nextInt();
            
            if(num % 2 == 0){
                somapar += num;
            }
            
            if(num == 2){
                somaprimo += num;
            }
            
            for(int j = 2;j <= Math.sqrt(num); j++){
                if(num % j != 0){
                    somaprimo += num;
                    break;
                    
                }
            }
            
        }
        
        System.out.println("A soma dos números Pares: "+somapar);
        System.out.println("A soma dos números Primos: "+somaprimo);
    }
    
}
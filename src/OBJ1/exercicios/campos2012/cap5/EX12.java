package exercicios.campos2012.cap5;

import java.util.Scanner;
public class EX12 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        
        int num = 0;
        int qtdprimo = 0;
        
        for(int i = 0; i < 10; i++){
        
            System.out.print("Informe número: ");
            num = console.nextInt();
            
            if(num == 2){
                qtdprimo++;
            }
            
            for(int j = 2;j <= Math.sqrt(num); j++){
                if(num % j != 0){
                    qtdprimo++;
                    break;
                    
                }
            }
            
        }
        
        System.out.println("Foram digitados 10 números dentre eles "+qtdprimo+" são primos.");
        
    }
    
}
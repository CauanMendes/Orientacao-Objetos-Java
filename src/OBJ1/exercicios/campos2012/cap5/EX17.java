package exercicios.campos2012.cap5;

import java.util.Scanner;
public class EX17 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        
        int canal = 0;
        int pessoas = 0;
        int totalPessoas = 0;
        double canal4 = 0.0, canal5 = 0.0, canal7 = 0.0, canal12 = 0.0;
        double porcanal4 = 0.0, porcanal5 = 0.0, porcanal7 = 0.0, porcanal12 = 0.0;
        boolean loop = true;
        
        while(loop){
            
            System.out.print("Número do canal que está assistindo (4, 5, 7, 12): ");
            canal = console.nextInt();
            
             if(canal == 0){
                loop = false;
                break;
            }
            
            
            System.out.print("Número de pessoas assistindo: ");
            pessoas = console.nextInt();
            
           
            totalPessoas += pessoas;
            
            if(canal == 4){
                canal4 += pessoas;
            }
            if(canal == 5){
                canal5 += pessoas;
            }
            if(canal == 7){
                canal7 += pessoas;
            }
            if(canal == 12){
                canal12 += pessoas;
            }
            
            
        }
        
        porcanal4 = (canal4 / totalPessoas) * 100;
        porcanal5 = (canal5 / totalPessoas) * 100;
        porcanal7 = (canal7 / totalPessoas) * 100;
        porcanal12 = (canal12 / totalPessoas) * 100;
        
        System.out.printf("O porcentagem de pessoas no canal 4 é: %.1f%\n", porcanal4);
        System.out.printf("O porcentagem de pessoas no canal 5 é: %.1f%\n", porcanal5);
        System.out.printf("O porcentagem de pessoas no canal 7 é: %.1f%\n", porcanal7);
        System.out.printf("O porcentagem de pessoas no canal 12 é: %.1f%\n", porcanal12);
        
        
        
    }
    
}
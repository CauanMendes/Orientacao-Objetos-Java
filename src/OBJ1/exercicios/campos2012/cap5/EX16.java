package exercicios.campos2012.cap5;

import java.util.Scanner;
public class EX16 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        
        int idade = 0;
        boolean loop = true;
        int somaidade = 0, qtdidade = 0, mediaidade = 0;
        
        System.out.println("Digite 0 para encerrar o programa!");
        
        while(loop){
            System.out.print("Informe a idade: ");
            idade = console.nextInt();
            
            if(idade == 0){
                loop = false;
                break;
            }
            
            qtdidade++;
            somaidade += idade;
            
        }
        
        mediaidade = somaidade / qtdidade;
        
        System.out.println("A média das idade é: "+ mediaidade);
        
        
        
    }
    
}
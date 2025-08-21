package exercicios.campos2012.cap5;

import java.util.Scanner;
public class EX13 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        
        int idade = 0;
        double peso = 0.0;
        int qtd1a10 = 0, qtd11a20 = 0, qtd21a30 = 0, qtd31Mais = 0;
        double soma1a10 = 0.0, soma11a20 = 0.0, soma21a30 = 0.0, soma31Mais = 0.0;
        double med1a10 = 0.0, med11a20 = 0.0, med21a30 = 0.0, med31Mais = 0.0;
        
        for(int i = 0; i < 15; i++){
        
            System.out.print("Informe Idade: ");
            idade = console.nextInt();
           
            System.out.print("Informe Peso: ");
            peso = console.nextDouble();
            
            if(idade >= 1 && idade <= 10){
                soma1a10 += peso;
                qtd1a10++;
            }
            if(idade >= 11 && idade <= 20){
                soma11a20 += peso;
                qtd11a20++;
            }
            if(idade >= 21 && idade <= 30){
                soma21a30 += peso;
                qtd21a30++;
            }
            if(idade >= 31){
                soma31Mais += peso;
                qtd31Mais++;
            }
        }
        
        med1a10 = soma1a10 / qtd1a10;
        med11a20 = soma11a20 / qtd11a20;
        med21a30 = soma21a30 / qtd21a30;
        med31Mais = soma31Mais / qtd31Mais;
        
        System.out.println("A média de peso entre pessoas com 1 a 10 anos é: "+med1a10);
        System.out.println("A média de peso entre pessoas com 11 a 10 anos é: "+med11a20);
        System.out.println("A média de peso entre pessoas com 21 a 30 anos é: "+med21a30);
        System.out.println("A média de peso das pessoas com mais de 31 anos é: "+med31Mais);
    }
    
}
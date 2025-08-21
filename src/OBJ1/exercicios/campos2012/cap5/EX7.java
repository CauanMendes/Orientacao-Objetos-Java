package exercicios.campos2012.cap5;

import java.util.Scanner;

public class EX7 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        
        int idade = 0;
        double alt = 0.0, peso = 0.0;
        int qtd50 = 0, qtd10a20 = 0;
        double medalt10a20 = 0.0, menor40kg = 0.0, somaalt = 0.0, media40kg = 0.0;
        
        for(int i = 0; i < 5; i++){
        
            System.out.print("Informe Idade: ");
            idade = console.nextInt();
            System.out.print("Informe Altura: ");
            alt = console.nextDouble();
            System.out.print("Informe Peso: ");
            peso = console.nextDouble();
            
            if(idade > 50){
                qtd50++;
            }
            if(idade > 10 && idade < 20){
                qtd10a20++;
                somaalt += alt;
            }
            if(peso < 40){
                menor40kg++;
            }
            
        }
        
        medalt10a20 = somaalt / qtd10a20;
        media40kg = (menor40kg / 5) * 100;
        
        System.out.println("O quantidade de pessoas com mais de 50 anos é "+qtd50);
        System.out.println("A média da altura das pessoas entre 10 e 20 é: "+medalt10a20);
        System.out.println("A porcentagem média das pessoas com menos de 40kg é: "+ media40kg);
        
    }
}
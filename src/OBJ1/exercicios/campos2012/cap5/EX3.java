package exercicios.campos2012.cap5;

import java.util.Scanner;

public class EX3 {
    public static void main(String[] args) {
        int idade;
        double faixa1 = 0.0, faixa2 = 0.0, faixa3 = 0.0, faixa4 = 0.0, faixa5 = 0.0, porcent1 = 0.0, porcent2 = 0.0;
        
        Scanner console;
        console =  new Scanner(System.in);
        
        
        
        for(int i = 0;i < 8; i++){
            System.out.print("Informe a idade: ");
            idade = console.nextInt();
            
            if(idade <= 15){
                faixa1++;
            }
            else if(idade <= 30){
                faixa2++;
            }
            else if(idade <= 45){
                faixa3++;
            }
            else if(idade <= 60){
                faixa4++;
            }
            else if(idade > 60){
                faixa5++;
            }
        }
        
        porcent1 = faixa1 / 8;
        porcent2 = faixa5 / 8;
        
        System.out.println("A primeira faixa etária é: "+ faixa1);
        System.out.println("A Segundo faixa etária é: "+ faixa2);
        System.out.println("A Terceira faixa etária é: "+ faixa3);
        System.out.println("A Quarta faixa etária é: "+ faixa4);
        System.out.println("A Quinta faixa etária é: "+ faixa5);
        System.out.println("A porcentagem da primeira faixa etária é: "+ porcent1 +"%");
        System.out.println("A porcentagem da quinta faixa etária é: "+ porcent2 +"%");
        
        
    }
}

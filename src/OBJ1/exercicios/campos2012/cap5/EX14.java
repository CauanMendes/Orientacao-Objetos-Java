package exercicios.campos2012.cap5;

import java.util.Scanner;
public class EX14 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        
        int idade = 0;
        int opniao = 0;
        int idadeotimo = 0;
        int qtdotimo = 0;
        int qtdregular = 0;
        int mediaidadeotimo = 0;
        double qtdbom = 0.0;
        double porcentbom = 0.0;
        
        for(int i = 0; i < 15; i++){
            System.out.print("Informe a Idade: ");
            idade = console.nextInt();
            System.out.println("Informe sua Opinião(ótimo — 3; bom — 2; regular — 1;): ");
            opniao = console.nextInt();
            
            if(opniao == 3){
                qtdotimo++;
                idadeotimo += idade;
            }
            if(opniao == 1){
                qtdregular++;
            }
            if(opniao == 2){
                qtdbom++;
            }
        }
        mediaidadeotimo = idadeotimo / qtdotimo;
        porcentbom = (qtdbom / 15) * 100;
        
        System.out.println("Porcentagem de pessoas que escolheram bom: "+ porcentbom);
        System.out.println("Idade média das pessoas que escolheram ótimo: "+ mediaidadeotimo);
        System.out.println("Quantidade de pessoas que escolheram regular: "+qtdregular);
    }
    
}
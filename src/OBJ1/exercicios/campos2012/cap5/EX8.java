package exercicios.campos2012.cap5;

import java.util.Scanner;

public class EX8 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        
        int idade = 0;
        double alt = 0.0, peso = 0.0;
        char cabelo = '-', olho = '-';
        int idadeSup50Menor60kg = 0;
        double mediaIdadeIfer150 = 0.0, somaIdadeInfer50 = 0.0, qtdIdadeInfer50 = 0.0;
        double porcenMediaOlhoAzul = 0.0, qtdOlhoAzul = 0.0;
        int qtdCabeloRuivo = 0;
        
        
        for(int i = 0; i < 6; i++){
        
            System.out.print("Informe Idade: ");
            idade = console.nextInt();
            
            System.out.print("Informe Altura: ");
            alt = console.nextDouble();
            
            System.out.print("Informe Peso: ");
            peso = console.nextDouble();
            
            console.nextLine();
            
            System.out.print("Informe a cor do cabelo (P — preto; C — castanho; L — louro; e R — ruivo): ");
            cabelo = console.nextLine().charAt(0);
            
            System.out.print("Informe a cor dos olhos (A — azul; P — preto; V — verde; e C — castanho): ");
            olho = console.nextLine().charAt(0);
            
            if(idade > 50 && peso < 60.0){
                idadeSup50Menor60kg++;
            }
            if(alt < 1.50){
                qtdIdadeInfer50++;
                somaIdadeInfer50 += idade;
            }
            if(olho == 'a' || olho == 'A'){
               qtdOlhoAzul++;
            }
            if((cabelo == 'r' || cabelo == 'R') && (olho != 'a' && olho != 'A')){
                qtdCabeloRuivo++;
            }
        }
        
        mediaIdadeIfer150 = somaIdadeInfer50 / qtdIdadeInfer50;
        porcenMediaOlhoAzul = (qtdOlhoAzul / 6) * 100;
        System.out.println("Tem "+idadeSup50Menor60kg+" pessoas com a idade superior a 50 e pesando menos de 60kg.");
        System.out.println("A média de idade das pessoas menores de 1.50 é: "+mediaIdadeIfer150);
        System.out.printf("A porcentagem de pessoas com olhos azuis é: %.2f%%\n", porcenMediaOlhoAzul);
        System.out.println("Tem " + qtdCabeloRuivo + " pessoas com cabelo ruivo sem olho azul.");
        
    }

}
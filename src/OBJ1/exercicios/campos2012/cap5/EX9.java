package exercicios.campos2012.cap5;

import java.util.Scanner;

public class EX9 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        
        int idade = 0;
        double alt = 0.0, peso = 0.0;
        double mediaIdade = 0.0, somaIdade = 0.0;
        int qtdSup90kgAltInf150 = 0;
        double idade10e30 = 0.0;
        double altSup190 = 0.0;
        double media10e30PorSup190 = 0.0;
        
        for(int i = 0; i < 10; i++){
        
            System.out.print("Informe Idade: ");
            idade = console.nextInt();
            
            System.out.print("Informe Altura: ");
            alt = console.nextDouble();
            
            System.out.print("Informe Peso: ");
            peso = console.nextDouble();
            
            somaIdade += idade;
            
            if(peso > 90 && alt < 1.50){
                qtdSup90kgAltInf150++;
            }
            
            if(alt > 1.90){
                altSup190++;
                if(idade > 10 && idade < 30){
                    idade10e30++;
                }
            }
            
            
            
            
        }
        
        mediaIdade = somaIdade / 10;
        
        media10e30PorSup190 = (idade10e30 / altSup190) * 100;
        
        
        System.out.println("A media das Idade é: "+ mediaIdade);
        System.out.println("Quantidade de pessoas com peso acima de 90kg e altura inferior a 1.50M é: "+qtdSup90kgAltInf150);
        System.out.println("Porcentagem das pessoas entre 10 a 30 anos entre pessoas que medem 1.90M é: "+ media10e30PorSup190 + "%");
        
    }
}
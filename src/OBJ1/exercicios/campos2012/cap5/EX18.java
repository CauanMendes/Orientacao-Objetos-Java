
package exercicios.campos2012.cap5;

import java.util.Scanner;

public class EX18 {
    public static void main(String[] args) {
        
        int idade;
        char sexo;
        double salario;
        double contador = 0.0;
        double soma_salario = 0.0;
        
        int menoridade = 1000;
        int maioridade = -1;
        
        int idade_menor_salario = 0;
        char sexo_menor_salario = '-';
        double menor_salario = 100000000.0;
        
        int qtdef200 = 0;
        
        Scanner console;
        console = new Scanner(System.in);
        
        boolean coleta = true;
        
        while(coleta == true){
            
            System.out.println("Informe sua idade: ");
            idade = console.nextInt();
            
            if(idade < 0){
                coleta = false;
            }
            else{
                System.out.println("Informe o sexo: ");
                // OBTER UM CHAR
                sexo = console.next().charAt(0);
                
                
                System.out.println("Informe seu salário: ");
                salario = console.nextDouble();
                
                contador++;
                
                soma_salario += salario;
                
                if(menoridade > idade){
                    menoridade = idade;
                }
                
                if(maioridade < idade){
                    maioridade = idade;
                }
                
                if((sexo == 'F' || sexo == 'f') && salario <= 200.0){
                    qtdef200++;
                }
                
                if(menor_salario > salario){
                    
                    menor_salario = salario;
                    
                    sexo_menor_salario = sexo;
                    idade_menor_salario = idade;
                }
            }
        }
        
        double media = soma_salario / contador;
        
        System.out.println("A média dos sários são: "+ media);
        System.out.println("A menor idade é "+menoridade);
        System.out.println("A maior idade é "+maioridade);
        System.out.println("Tem "+ qtdef200+" Mulhers que recebem menos que 200,00");
        System.out.println("A idade "+ idade_menor_salario + " e o sexo "+ sexo_menor_salario + " possui o menor salário");
        
    }
}

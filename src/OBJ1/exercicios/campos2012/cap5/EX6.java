package exercicios.campos2012.cap5;

import java.util.Scanner;

public class EX6 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        
        char cod;
        double valor;
        int comprarVista = 0;
        int comprarPrazo = 0;
        double valorTotal = 0.0, totalVista = 0.0, totalPrazo = 0.0;
        
        for(int i = 0; i < 15; i++){
            System.out.print("Inforte o codigo (V - À Vìsta ou P - A Prazo): ");
            cod = console.nextLine().charAt(0);
            System.out.print("Informe o valor da compra: ");
            valor = console.nextDouble();
            
            console.nextLine();
            
            if(cod == 'V' || cod == 'v'){
                comprarVista++;
                totalVista += valor;
            } else if(cod == 'P' || cod == 'p'){
                comprarPrazo++;
                totalPrazo += valor;
            } else {
                System.out.println("Código inválido!");
                i--;
            }
        }
        
        valorTotal = totalPrazo + totalVista;
        
        System.out.println("O total de contas à vista: "+comprarVista);
        System.out.println("O total de contas a prazo: "+comprarPrazo);
        System.out.println("O total das compras: "+valorTotal);
        System.out.println("A primeira parcela das contas a prazo: "+ totalPrazo / 3);
        
    }
}
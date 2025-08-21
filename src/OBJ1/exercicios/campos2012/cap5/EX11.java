package exercicios.campos2012.cap5;

import java.util.Scanner;
public class EX11 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        
        double valorCarro = 0.0, valorFinal = 0.0;
        int parcelas = 6;
        double valorParcelas = 0.0, porcentagemAcresc = 0.03;
        
        System.out.print("Digite o valor do carro: ");
        valorCarro = console.nextDouble();
        
         for(int i = 0; i < 10; i++){
             
             valorFinal = valorCarro * (1 + porcentagemAcresc);
             valorParcelas = valorFinal / parcelas;
             System.out.printf("Valor Parcela: %.2f \tQuantidade Parcelas: %d\t\tValor Final: %.2f\n", valorParcelas, parcelas, valorFinal);
             parcelas += 6;
             porcentagemAcresc += 0.03;
             
         }
        
         System.out.println("Valor à Vista: "+ valorCarro * 0.8);
        
    }

}
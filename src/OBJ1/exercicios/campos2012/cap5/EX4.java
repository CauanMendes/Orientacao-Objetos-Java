package exercicios.campos2012.cap5;

import java.util.Scanner;

public class EX4 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        
        System.out.print("Digite um número: ");
        int num = console.nextInt();
        
        for(int i = 0; i <= 10; i++){
            System.out.println(num + " x " + i + " = " + (num*i));
        }
    }
}

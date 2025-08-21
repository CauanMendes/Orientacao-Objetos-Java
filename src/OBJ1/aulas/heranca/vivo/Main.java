/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aulas.heranca.vivo;

/**
 *
 * @author aluno
 */
public class Main {
    public static void main(String[] args) {
        SerVivo sv1 = new SerVivo(true);
        SerVivo sv2 = new SerVivo(false);
        System.out.println(sv1.toString());
        System.out.println(sv2.toString());
        
        Animal jacare = new Animal();
        Vegetal iris = new Vegetal("IFSP Araraquara");
        
        System.out.println(jacare.toString());
        System.out.println(iris.toString());
        
        SerVivo sv = iris;
        
        System.out.println(sv.definicao());
    }
}

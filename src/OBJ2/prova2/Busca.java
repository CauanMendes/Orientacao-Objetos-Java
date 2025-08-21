package OBJ2.prova2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Busca {
    public static void main(String[] args) {
//        NumeroInteiroPositivo ex1 = new NumeroInteiroPositivo(12);
//        NumeroInteiroPositivo ex2 = new NumeroInteiroPositivo(12);
//        System.out.println(ex1);
//        
//        try{
//            ex1.setValor(0);
//        }catch(Exception ex){
//            ex.printStackTrace();
//        }
//        
//        System.out.println("--------------------");
//        System.out.println(ex1);

        
        List<NumeroInteiroPositivo> lista1 = new ArrayList<>();
        List<NumeroInteiroPositivo> resultado = Collections.synchronizedList(lista1);

        Thread thread1 = new Thread(() -> {
            for(int i = 1; i <= 100; i++){
                NumeroInteiroPositivo ex1 = new NumeroInteiroPositivo(i);
                if(ex1.isAbundante()){
                    resultado.add(ex1);
                    System.out.println("P1: " + resultado);
                }
            }
        });
        Thread thread2 = new Thread(() -> {
            for(int i = 101; i <= 200; i++){
                NumeroInteiroPositivo ex2 = new NumeroInteiroPositivo(i);
                if(ex2.isAbundante()){
                    resultado.add(ex2);
                    System.out.println("P2: " + resultado);
                }
            }
        });
        Thread thread3 = new Thread(() -> {
            for(int i = 201; i <= 300; i++){
                NumeroInteiroPositivo ex3 = new NumeroInteiroPositivo(i);
                if(ex3.isAbundante()){
                    resultado.add(ex3);
                    System.out.println("P1: " + resultado);
                }
            }
        });
        Thread thread4 = new Thread(() -> {
            for(int i = 301; i <= 400; i++){
                NumeroInteiroPositivo ex4 = new NumeroInteiroPositivo(i);
                if(ex4.isAbundante()){
                    resultado.add(ex4);
                    System.out.println("P1: " + resultado);
                }
            }
        });
        Thread thread5 = new Thread(() -> {
            for(int i = 401; i <= 500; i++){
                NumeroInteiroPositivo ex5 = new NumeroInteiroPositivo(i);
                if(ex5.isAbundante()){
                    resultado.add(ex5);
                    System.out.println("P5: " + resultado);
                }
            }
        });
        
        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
        thread5.start();

         try {
            Thread.sleep(15000);
            
        } catch(InterruptedException ex) {
            ex.printStackTrace();
        }
         
        resultado.stream().filter((v) -> v.getValor() % 2 == 0).sorted().forEach((v) -> System.out.println(v.getValor()));
        
    }
}

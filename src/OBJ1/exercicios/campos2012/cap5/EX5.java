package exercicios.campos2012.cap5;

public class EX5 {
    public static void main(String[] args) {
        
        for(int i = 1; i <= 10; i++){
            System.out.printf("\nTabuada do %d\n", i);
            for(int j = 0;j <= 10; j++){
                System.out.println(i + "x" + j + "=" + (i*j));
            }
        }
    }
}

package exercicios.teixeira2012.cap6.ex1;

public class Main {
 public static void main(String[] args) {
        
        Triatleta triatleta = new Triatleta("Felipe");

        
        System.out.println("Atleta: " + triatleta.getNome());
        triatleta.nadar();
        triatleta.correr();
        triatleta.pedalar();
    }
}

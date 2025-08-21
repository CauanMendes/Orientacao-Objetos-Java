
package OBJ2.exercicio.ex4;

public class PalavraRegex {

    public static void main(String[] args) {
        String regex = "^[A-Z][a-z]+";
        
        String p1 = "Cauan";
        String p2 = "cauan";
        
        System.out.println(p1 + "|" + regex + " | " + p1.matches(regex));
        System.out.println(p2 + "|" + regex + " | " + p2.matches(regex));
    }
    
}

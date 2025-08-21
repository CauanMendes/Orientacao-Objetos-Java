
package OBJ2.exercicio.ex6;

public class ExpressaoMatRegex {

    public static void main(String[] args) {
        String regex = "^[\\d+\\-*/().]+$";
        
        String p1 = "5 + 3";
        String p2 = "7 = a";
        
        p1 = p1.replaceAll(" ", "");
        p2 = p2.replaceAll(" ", "");
        
        System.out.println(p1 + "|" + regex + " | " + p1.matches(regex));
        System.out.println(p2 + "|" + regex + " | " + p2.matches(regex));
    }
    
}

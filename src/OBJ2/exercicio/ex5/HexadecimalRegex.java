
package OBJ2.exercicio.ex5;

public class HexadecimalRegex {

    public static void main(String[] args) {
        String regex = "^[A-Fa-f\\d]+$";
        
        String p1 = "F2h7c";
        String p2 = "3dF47";
        
        System.out.println(p1 + "|" + regex + " | " + p1.matches(regex));
        System.out.println(p2 + "|" + regex + " | " + p2.matches(regex));
    }
    
}

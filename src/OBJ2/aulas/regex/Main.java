package OBJ2.aulas.regex;

public class Main {
    public static void main(String[] args) {
        String str;
        String regex;
        
        str = "442423423";
        regex = "\\d";
        
        System.out.println(str + "|" + regex + " | " + str.matches(regex));
    }
}

package aulas.string;

public class Main {
    public static void main(String[] args) {
        String str1 = "hello";
        String str2 = new String("Hello");
        
        System.out.println(str1);
        System.out.println(str2);
        System.out.println(str1 == str2);
        
        System.out.println("----------------------");
        
        System.out.println(str1.equals(str2));
        System.out.println(str1.equalsIgnoreCase(str2));
        
        String str4 = "Instituto Federal de São Paulo (IFSP)";
        
        System.out.println(str4);
        System.out.println(str4.charAt(3));
        
        for(int i = 0; i < str4.length(); i++){
            System.out.println(str4.charAt(i));
        }
        
       String str5 = str4.toLowerCase();
        System.out.println(str5);
        
        System.out.println("----------------------");
        
        System.out.println(str4);
        System.out.println(str4.startsWith("Inst"));
    }
}


package OBJ2.aulas.arquivos;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;


public class Exemplo5 {
    public static void main(String[] args) {
         
        Pessoa p = new Pessoa("Cauan", "543.434.634-32");
        Pessoa p2 = new Pessoa("Ana", "111.223.222-11");
        
        System.out.println(p);
        System.out.println(p2);
         
         
         try {
             
             FileOutputStream arq = new FileOutputStream("Arquivo3.ser");
              
             ObjectOutputStream stream = new ObjectOutputStream(arq);
             
             stream.writeObject(p);
             stream.writeObject(p2);
            
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        
    }
}


package OBJ2.aulas.arquivos;

import java.io.*;

public class Exemplo4 {
    
    public static void main(String[] args) {
        File arq = new File("./Arquivo2.txt");
        
        try{
        
            FileReader reader = new FileReader(arq);
            
            BufferedReader buffer = new BufferedReader(reader);
            
            while ( buffer.ready()){
                String linha = buffer.readLine();
                
                System.out.println(linha);
            }
            
            reader.close();
        
        }catch(IOException ex) {
            System.out.println(ex.getMessage());
        }
        
    }
}

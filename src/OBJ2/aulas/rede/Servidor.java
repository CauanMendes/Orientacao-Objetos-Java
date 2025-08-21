
package OBJ2.aulas.rede;

import java.io.*;
import java.net.*;

public class Servidor {
    public static void main(String[] args) throws Exception{
        
        String ip = "10.105.68.21";
        int porta = 12345;
        InetAddress endereco = InetAddress.getByName(ip);
        
        ServerSocket servidor = new ServerSocket(porta, 10, endereco);
        
        Socket conexao;
        System.out.println("Servidor inicializado: " + servidor);
        conexao = servidor.accept();
        System.out.println("Conexão realizada com sucesso: " + conexao);
        
        

        ObjectOutputStream output = new ObjectOutputStream(conexao.getOutputStream());
        
        output.flush();
        
        ObjectInputStream input = new ObjectInputStream(conexao.getInputStream());
        
        String mensagem;
        
        mensagem = "Olá cliente!";
        output.writeObject(mensagem);
        output.flush();
        System.out.println("Mensagem enviada: " + mensagem);
        
        mensagem = (String) input.readObject();
        
        System.out.println("Mensagem recebida: " + mensagem);
        
        input.close();
        output.close();
        conexao.close();
        
    }
}

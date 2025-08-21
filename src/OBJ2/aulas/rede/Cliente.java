
package OBJ2.aulas.rede;

import java.io.*;
import java.net.*;

public class Cliente {
    public static void main(String[] args)throws Exception {
        
        String ip = "10.105.68.22";
        int porta = 12345;
        InetAddress endereco = InetAddress.getByName(ip);
        
        Socket conexao = new Socket(endereco, porta);
        System.out.println("Conexão Realizada com Sucesso: " + conexao);
        
        
        ObjectOutputStream output = new ObjectOutputStream(conexao.getOutputStream());
        
        output.flush();
        
        ObjectInputStream input = new ObjectInputStream(conexao.getInputStream());
        
        String mensagem;
        mensagem = (String) input.readObject();
        
        System.out.println("Mensagem recebida: " + mensagem);
        
        mensagem = "Olá Servidor, Cauan!";
        output.writeObject(mensagem);
        output.flush();
        System.out.println("Mensagem enviada: " + mensagem);
        
        input.close();
        output.close();
        conexao.close();
    }
}

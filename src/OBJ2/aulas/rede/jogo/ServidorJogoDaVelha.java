package OBJ2.aulas.rede.jogo;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorJogoDaVelha {
    public static void main(String[] args) throws Exception {
        
        ServerSocket servidor;
        servidor = new ServerSocket( Config.getPorta(), 2, InetAddress.getByName(Config.getIp() ) );
        System.out.println("Servidor JogoDaVelha Inicializado ( " + servidor + " ).\n");
        
        
        Socket jogadorX;        
        System.out.println( "Esperando por Conexão (Jogador X)." );
        jogadorX =  servidor.accept();
        System.out.println( "Conexão Recebida: " + jogadorX.toString() + ":" + jogadorX.getPort() + "\n" );
        
        ObjectOutputStream entradaJogadorX;
        entradaJogadorX = new ObjectOutputStream( jogadorX.getOutputStream() );
        entradaJogadorX.flush();        
        
        entradaJogadorX.writeObject("X;true");
        entradaJogadorX.flush();
        
        ObjectInputStream saidaJogadorX;
        saidaJogadorX = new ObjectInputStream( jogadorX.getInputStream() );
        
        
        // JOGADOR BOLINHA
        
         Socket jogador0;        
        System.out.println( "Esperando por Conexão (Jogador 0)." );
        jogador0 =  servidor.accept();
        System.out.println( "Conexão Recebida: " + jogador0.toString() + ":" + jogador0.getPort() + "\n" );
        
        ObjectOutputStream entradaJogador0;
        entradaJogador0 = new ObjectOutputStream( jogador0.getOutputStream() );
        entradaJogador0.flush();        
        
        entradaJogador0.writeObject("O;false");
        entradaJogador0.flush();
        
        ObjectInputStream saidaJogador0;
        saidaJogador0 = new ObjectInputStream( jogador0.getInputStream() );
        
        Thread thread1 = new Thread(new GerenciadorDeJogadas(saidaJogadorX, entradaJogador0));
        Thread thread2 = new Thread(new GerenciadorDeJogadas(saidaJogador0, entradaJogadorX));
        
        thread1.start();
        thread2.start();
        
                        
    }
}
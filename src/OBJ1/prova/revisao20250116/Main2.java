package prova.revisao20250116;

public class Main2 {
    public static void main(String[] args) {
        
        JogoDaVelha jogo = new JogoDaVelha();
        jogo.imprimir();
        
        jogo.jogar(1, 1, 'x');
        jogo.imprimir();
        
        jogo.jogar(2, 1, 'x');
        jogo.imprimir();
        
        jogo.jogar(3, 1, 'x');
        jogo.imprimir();
        
        System.out.println( jogo.ganhador() );
        
    }
}
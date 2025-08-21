
package exercicios.lista2013.cap9.ex19;

public class Main {
    public static void main(String[] args) {
        LampadaDeNatal ln = new LampadaDeNatal(Cor.VERMELHO);
        
        LampadaIncandescente li = new LampadaIncandescente();
        
        li.ligar();
        li.desligar();
        
        ln.ligar();
        ln.desligar();
    }
}

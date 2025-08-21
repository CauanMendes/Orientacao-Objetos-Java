package exercicios.lista2013.cap4.ex19;
import exercicios.lista2013.cap2.ex19.Ponto2D;

public class Main {
    public static void main(String[] args) {
        Ponto2D p1 = new Ponto2D(3,4);
        Ponto2D p2 = new Ponto2D(1,2);
        
        Linha2D l1 = new Linha2D(p1, p2);
        Linha2D l2 = new Linha2D();
        Linha2D l3 = new Linha2D(p1);
        Linha2D l4 = new Linha2D(3,4,1,2);
        
        l1.showLinha();
        l2.showLinha();
        l3.showLinha();
        l4.showLinha();
    }
}

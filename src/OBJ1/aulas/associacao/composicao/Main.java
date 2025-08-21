package aulas.associacao.composicao;

public class Main {
    public static void main(String[] args) {
        Roda rDE = new Roda();
        
        Carro uno = new Carro();
        Carro ferrari = new Carro();
        
        uno.setDiantEsq(rDE);
        ferrari.setDiantEsq(rDE);
    }
}

package exercicios.lista2013.cap12.ex10;

public class Main {
    public static void main(String[] args) {
        ConjuntoDePalavras conjunto = new ConjuntoDePalavras();
        
        conjunto.adicionar("maverick");
        conjunto.adicionar("c14");
        
        conjunto.remover("c14");
        
        System.out.println(conjunto);
    }
}
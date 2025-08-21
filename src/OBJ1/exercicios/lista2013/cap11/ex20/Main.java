
package exercicios.lista2013.cap11.ex20;

public class Main {
    public static void main(String[] args) {
        StringDNA dna = new StringDNA("attcghh");
        
        System.out.println(dna);
        System.out.println(dna.quantosA());
        System.out.println(dna.posicaoCaracter(0));
        System.out.println(dna.tamanho());
    }
}

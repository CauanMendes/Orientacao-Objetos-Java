package aq3031713p1;

public class Main1 {
    public static void main(String[] args) {
        Pessoa cauan = new Pessoa("Cauan Mendes", 19, 76.4, 1.84);
        cauan.imprimirPessoa();
        cauan.imprimirStatus();
        
        Pessoa mario = new Pessoa("Mario Popolim", 38, 73.6, 1.75);
        
        System.out.println(mario.EMaisVelho(cauan));
        
        cauan.setIdade(20);
        cauan.setPeso(85.5);
        
        cauan.imprimirPessoa();
        cauan.imprimirStatus();
    }
}

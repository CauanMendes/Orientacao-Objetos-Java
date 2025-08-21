package OBJ2.aulas.generico;

import OBJ2.aulas.colecoes.Pessoa;

public class ExemploB {
    public static void main(String[] args) {
        
        Integer vetorInteiros[] = {1, 5, 10};
        Double vetorDouble[] = {1.2, 5.6, 4.7};
        String vetorString[] = {"roxo", "verde", "azul"};
        
        Pessoa vetorPessoas[] = {new Pessoa("João", 23), new Pessoa("Maria", 32), new Pessoa("Carlos", 18)};
        
        ClasseB objB = new ClasseB();
        
        objB.imprimirVetor(vetorInteiros);
        objB.imprimirVetor(vetorDouble);
        objB.imprimirVetor(vetorString);
        objB.imprimirVetor(vetorPessoas);
        
        System.out.println("-----------");
        
        Pessoa maisVelho = objB.maximo(vetorPessoas[0], vetorPessoas[1], vetorPessoas[2]);
        
        System.out.println(maisVelho);
    }
        
       
}

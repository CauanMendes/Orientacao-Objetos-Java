package OBJ2.aulas.generico;

public class ExemploA {
    public static void main(String[] args) {
        Integer vetorInteiros[] = {1, 5, 10};
        double vetorDouble[] = {1.2, 5.6, 4.7};
        String vetorString[] = {"roxo", "verde", "azul"};
        
        ClasseA objA = new ClasseA();
        
        objA.imprimirVetor(vetorInteiros);
        objA.imprimirVetor(vetorDouble);
        objA.imprimirVetor(vetorString);
    }
}

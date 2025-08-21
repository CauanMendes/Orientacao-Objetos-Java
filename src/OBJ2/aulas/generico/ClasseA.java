package OBJ2.aulas.generico;

public class ClasseA {
    public void imprimirVetor(Integer vetor[]){
        for(Integer v : vetor){
            System.out.println(v);
        }
        System.out.println("\n");
    }
    public void imprimirVetor(double vetor[]){
        for(double v : vetor){
            System.out.println(v);
        }
        System.out.println("\n");
    }
    public void imprimirVetor(String vetor[]){
        for(String v : vetor){
            System.out.println(v);
        }
        System.out.println("\n");
    }
}

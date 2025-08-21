
package aulas.classe.modificadores.finalizador;

public class Ponto {
    
    private double x, y;
    
    //Na construção (aloca memória) do obj
    public Ponto(){
        
    }
    // chamado quando a JVM libera espaços de memória alocados mas não referenciados
    public void finalize(){
        
    }
}

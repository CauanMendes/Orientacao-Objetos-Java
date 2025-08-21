package OBJ2.aulas.excecoes;

public class Exemplo4 {
    public static void main(String[] args) {
        
        String[] vetor = new String[5];

        vetor[0] = "IFSP";
                
        try {
        
            System.out.println( vetor[0] );
            System.out.println( vetor[0].toLowerCase() );

            System.out.println( vetor[1] );
//            System.out.println( vetor[1].toUpperCase() ); // gera a exceção NullPointerException
        
            System.out.println( vetor[4] );

//            System.out.println( vetor[5] ); // gera a exceção ArrayIndexOutOfBoundsException
            
        } catch( NullPointerException ex1 ) {
            System.out.println("Ocorreu uma exceção NullPointerException.");
        } catch( ArrayIndexOutOfBoundsException ex2 ) {
            System.out.println( ex2.getMessage() );
            ex2.printStackTrace();
        } finally {
            System.out.println("bloco finally foi executado.");
        }
        
        
        
        System.out.println( vetor[0] );
        
    }
}
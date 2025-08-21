package prova.revisao20250116;

public class Main1 {
    public static void main(String[] args) {
        
        ObjetoBidimensional[] conjunto = new ObjetoBidimensional[5];
        
        for( ObjetoBidimensional obj : conjunto ) {
            System.out.println( obj  );
        }
        
        System.out.println("---");
        
        conjunto[ 0 ] = new Circulo( 
                new Ponto2D(5.0, 8.0), // A
                new Ponto2D(10.0, 8.0) // B
        );
        
        conjunto[ 0 ].getPontoB().setX(15.0);
        conjunto[ 0 ].setPontoB( new Ponto2D(15.0, 8.0) );
        
        Ponto2D a = new Ponto2D(1, 1);
        Ponto2D b = new Ponto2D(8, 5);
        conjunto[ 3 ] = new Retangulo(a, b);
        
        for( int i = 0; i < conjunto.length; i++ ) {
            if( conjunto[ i ] != null ) {
                System.out.println( conjunto );
            }
        }
        
    }
}
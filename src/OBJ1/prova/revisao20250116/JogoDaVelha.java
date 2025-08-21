package prova.revisao20250116;

public class JogoDaVelha {
    
    private int[][] tabuleiro;

    public JogoDaVelha() {
        tabuleiro = new int[3][3];
        reiniciar();
    }
        
    // linha e coluna esta entre [1, 3]
    // marcador esta entre ['o', 'x']
    public boolean jogar(int linha, int coluna, char marcador) {
        linha -= 1;
        coluna -= 1;
        
        if( tabuleiro[linha][coluna] != -1 ) {
            return false;
        }
        
        int aux = -1;
        switch (marcador) {
            case 'o':
                aux = 0;
                break;
            case 'x':
                aux = 1;
                break;
        }
        
        if( aux != 0 && aux != 1 ) {
            return false;
        }
        
        tabuleiro[linha][coluna] = aux;
        return true;
        
    }
    
    public int ganhador() {
        
        if( tabuleiro[0][0] != -1 &&
                tabuleiro[0][0] == tabuleiro[1][1] && 
                tabuleiro[1][1] == tabuleiro[2][2] ) {
            return tabuleiro[0][0];
        }
        
        for( int i = 0; i < 3; i++ ) {
            
            if( tabuleiro[i][0] != -1 &&
                    tabuleiro[i][0] == tabuleiro[i][1] && 
                    tabuleiro[i][1] == tabuleiro[i][2] ) {
                return tabuleiro[i][0];
            }
            
            if( tabuleiro[0][i] != -1 &&
                    tabuleiro[0][i] == tabuleiro[1][i] && 
                    tabuleiro[1][i] == tabuleiro[2][i] ) {
                return tabuleiro[0][i];
            }
            
        }
                
        return -1;
    }
    
    public void reiniciar() {
        for(int l = 0; l < 3; l++) {
            for(int c = 0; c < 3; c++) {
                tabuleiro[l][c] = -1;
            }
        }
    }

    public void imprimir() {
        for(int l = 0; l < 3; l++) {
            
            for(int c = 0; c < 3; c++) {
               
                char aux = ' ';
                switch (tabuleiro[l][c]) {
                    case 0:
                        aux = 'o';
                        break;
                    case 1:
                        aux = 'x';
                        break;
                }
                
                System.out.print( aux +  "\t");
                if( c != 2 ) {
                    System.out.print(" | ");
                }
            }
            
            if( l != 2 ) { 
                System.out.println("\n__ __ __ __ __ __ __ __ __");
            }
            
        }
        System.out.print("\n\n\n");
    }

}
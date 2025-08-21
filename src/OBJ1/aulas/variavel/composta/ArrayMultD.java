package aulas.variavel.composta;

public class ArrayMultD {
    public static void main(String[] args) {
        int[][] b;
        b = new int[2][];
        
        b[0] = new int[5];
        b[1] = new int[3];
        
        System.out.println("b.length" + b.length);
        System.out.println("b.length[0]" + b[0].length);
        System.out.println("b.length[1]" + b[1].length);
        
        for(int i = 0; i < b.length; i++ ){
            for(int j = 0; j < b[i].length; j++){
                System.out.print(b[i][j] + "\t");
            }
            System.out.print("\n");
        }
        
        System.out.println("==============");
        
        int[][][] mat3D = new int[4][6][3];
        
        mat3D[3][0][0] = 256;
        mat3D[2][5][1] = 1024;
        
        for(int k = 0; k < mat3D[0][0].length; k++){
            System.out.println("Camada Profundidade "+ k);
        }
        
        System.out.println("==============");
        
        for(int k = 0; k < mat3D[0].length; k++){
            System.out.println("Camada Coluna "+ k);
        }
        
        System.out.println("==============");
        
        for(int k = 0; k < mat3D.length; k++){
            System.out.println("Camada Linha "+ k);
        }
        
        System.out.println("==============");
        
        for(int k = 0; k < mat3D[0][0].length; k++){
            System.out.println("Camada k "+ k);
            for(int i = 0; i < mat3D.length; i++){
                for(int j = 0; j < mat3D[0].length; j++){
                    System.out.print(mat3D[i][j][k] + "\t");
                }
                System.out.println("\n");
            }
            System.out.println("\n\n");
        }
    }
}

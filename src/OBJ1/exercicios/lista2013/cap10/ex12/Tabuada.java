package exercicios.lista2013.cap10.ex12;

public class Tabuada {
    public static void main(String[] args) {
        
    
    int[][][][][] array;
   
    array = new int[10][10][10][10][10];

    for(int i = 0; i < array.length; i++){
        for(int j = 0; j < array[0].length; j++){
            for(int k = 0; k < array[0][0].length; k++){
                for(int n = 0; n < array[0][0][0].length; n++){
                    for(int b = 0; b < array[0][0][0][0].length; b++){
                        array[i][j][k][n][b] = i * j * k * n * b;
                    }
                }
            }
        }
    }
    
        System.out.println("Array[6][5][2][1][4]: " + array[6][5][2][1][4]);

    
    }
}

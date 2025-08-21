package exercicios.lista2013.cap10.ex16;

import exercicios.lista2013.cap10.ex10.*;

public class MatrizDeDoubles {
    
    private double[][] matriz;

    public MatrizDeDoubles(int linhas, int colunas) {
        matriz = new double[linhas][colunas];
        preencherMatriz();
    }
    
    private void preencherMatriz(){
        for(int i = 0; i < matriz.length; i++){
            for(int j = 0; j < matriz[0].length; j++){
                matriz[i][j] = 0;
            }
        }
    }
    
    public void showMatriz(){
        for(int i = 0; i < matriz.length; i++){
            for(int j = 0; j < matriz[0].length; j++){
                System.out.print(matriz[i][j]+ "\t");
            }
            System.out.println("");
        }
    }
    
    public void setDouble(int linhas, int colunas, double valor){
        if(matriz.length > linhas){
            if(matriz[0].length > colunas){
                matriz[linhas][colunas] = valor;
                System.out.println("Alterado com Sucesso;");
                return;
            }
        }
        System.out.println("Posição Inválida;");
    }
    public double getDouble(int linhas, int colunas){
        if(matriz.length > linhas){
            if(matriz[0].length > colunas){
                return matriz[linhas][colunas];
            }
        }
        System.out.println("Posição Inválida;");
        return 0.0;

    }
    
    public boolean eIgual(MatrizDeDoubles matrizSecond){
        if(matriz.length != matrizSecond.matriz.length){
            return false;
        }
        if(matriz[0].length != matrizSecond.matriz[0].length){
            return false;
        }
        for(int i = 0; i < matriz.length; i++){
            for(int j = 0; j < matriz[0].length; j++){
                if(matriz[i][j] != matrizSecond.matriz[i][j]){
                    return false;
                }
            }
        }
        return true;
    }
}

package exercicios.lista2013.cap10.ex10;

public class Main {
    public static void main(String[] args) {
        MatrizDeDoubles ma = new MatrizDeDoubles(5, 3);
        ma.showMatriz();
        ma.setDouble(4, 2, 15.3);
        ma.setDouble(0, 1, 13.25);
        ma.showMatriz();
        System.out.println("getDouble(0, 2): "+ ma.getDouble(0, 1));
        

    }
}

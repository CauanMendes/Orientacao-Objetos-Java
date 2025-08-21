
package OBJ2.exercicio.reposicao2903;

public class Main {
    public static void main(String[] args) {
        Matriz m = new Matriz(2, 1.5);
        m.setElemento(0, 1, 3.0);
        m.adicionar(1.0);
        System.out.println(m);
        System.out.println("Determinante: " + m.determinante());
        System.out.println("Maior elemento: " + m.maiorElemento());
        System.out.println("Menor elemento: " + m.menorElemento());
        m.multiplicar(2);
        System.out.println(m);
        m.dividir(2);
        System.out.println(m);
        m.subtrair(1);
        System.out.println(m);
    }
}

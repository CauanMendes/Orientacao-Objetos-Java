
package OBJ2.exercicio.ex1;

public class NumeroImpar {
        public static void verificarPar(int numero) throws Exception {
        if (numero % 2 != 0) {
            throw new Exception("Número ímpar detectado: " + numero);
        }
        System.out.println("Número par: " + numero);
    }

    public static void main(String[] args) {
        try {
            verificarPar(4); // Teste com número par
            verificarPar(7); // Teste com número ímpar (vai lançar exceção)
        } catch (Exception e) {
            System.out.println("Exceção capturada: " + e.getMessage());
        }
    }
}

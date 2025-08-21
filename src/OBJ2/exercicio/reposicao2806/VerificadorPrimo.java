package OBJ2.exercicio.reposicao2806;

public class VerificadorPrimo {

    // Interface funcional personalizada
    @FunctionalInterface
    interface Verificador {
        boolean verificar(int numero);
    }

    public static void main(String[] args) {
        // Expressão lambda para verificar se um número é primo
        Verificador ehPrimo = (n) -> {
            if (n <= 1) return false;
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) return false;
            }
            return true;
        };

        // Testar alguns números
        int[] numeros = {1, 2, 3, 4, 5, 10, 13, 17, 20, 23};

        for (int numero : numeros) {
            if (ehPrimo.verificar(numero)) {
                System.out.println(numero + " é primo.");
            } else {
                System.out.println(numero + " não é primo.");
            }
        }
    }
}

package OBJ2.exercicio.reposicao2903;

public class Matriz {
    private double[][] matriz;
    private int tamanho;

    // Construtor com valor inicial
    public Matriz(int tamanho, double valorInicial) {
        if (tamanho != 2 && tamanho != 3) {
            throw new IllegalArgumentException("A matriz deve ser 2x2 ou 3x3.");
        }

        this.tamanho = tamanho;
        matriz = new double[tamanho][tamanho];

        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                matriz[i][j] = valorInicial;
            }
        }
    }

    // Construtor sem valor inicial (valor padrão 0.00)
    public Matriz(int tamanho) {
        this(tamanho, 0.00);
    }

    // Obter elemento da matriz
    public double getElemento(int linha, int coluna) {
        validarIndices(linha, coluna);
        return matriz[linha][coluna];
    }

    // Alterar elemento da matriz
    public void setElemento(int linha, int coluna, double valor) {
        validarIndices(linha, coluna);
        matriz[linha][coluna] = valor;
    }

    // Adicionar valor a todos os elementos
    public void adicionar(double valor) {
        operarTodos((v) -> v + valor);
    }

    // Subtrair valor de todos os elementos
    public void subtrair(double valor) {
        operarTodos((v) -> v - valor);
    }

    // Multiplicar todos os elementos por um valor
    public void multiplicar(double valor) {
        operarTodos((v) -> v * valor);
    }

    // Dividir todos os elementos por um valor
    public void dividir(double valor) {
        if (valor == 0) {
            throw new ArithmeticException("Divisão por zero.");
        }
        operarTodos((v) -> v / valor);
    }

    // Encontrar o maior número da matriz
    public double maiorElemento() {
        double max = matriz[0][0];
        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                if (matriz[i][j] > max) {
                    max = matriz[i][j];
                }
            }
        }
        return max;
    }

    // Encontrar o menor número da matriz
    public double menorElemento() {
        double min = matriz[0][0];
        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                if (matriz[i][j] < min) {
                    min = matriz[i][j];
                }
            }
        }
        return min;
    }

    // Calcular determinante da matriz
    public double determinante() {
        if (tamanho == 2) {
            return (matriz[0][0] * matriz[1][1]) - (matriz[0][1] * matriz[1][0]);
        } else {
            return (matriz[0][0] * matriz[1][1] * matriz[2][2]) +
                   (matriz[0][1] * matriz[1][2] * matriz[2][0]) +
                   (matriz[0][2] * matriz[1][0] * matriz[2][1]) -
                   (matriz[0][0] * matriz[1][2] * matriz[2][1]) -
                   (matriz[0][1] * matriz[1][0] * matriz[2][2]) -
                   (matriz[0][2] * matriz[1][1] * matriz[2][0]);
        }
    }

    // Override do toString para impressão formatada
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Matriz " + tamanho + "x" + tamanho + ":\n");
        for (int i = 0; i < tamanho; i++) {
            sb.append("[ ");
            for (int j = 0; j < tamanho; j++) {
                sb.append(String.format("%.2f ", matriz[i][j]));
            }
            sb.append("]\n");
        }
        return sb.toString();
    }

    // Método privado para validar os índices
    private void validarIndices(int linha, int coluna) {
        if (linha < 0 || linha >= tamanho || coluna < 0 || coluna >= tamanho) {
            throw new IndexOutOfBoundsException("Índices fora dos limites da matriz.");
        }
    }

    // Interface funcional para operações em todos os elementos
    private interface Operacao {
        double aplicar(double valor);
    }

    // Aplicar operação a todos os elementos
    private void operarTodos(Operacao op) {
        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                matriz[i][j] = op.aplicar(matriz[i][j]);
            }
        }
    }
}

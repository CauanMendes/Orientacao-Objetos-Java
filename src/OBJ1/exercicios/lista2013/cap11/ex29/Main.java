
package exercicios.lista2013.cap11.ex29;

public class Main {
    public static void main(String[] args) {
        String textoOriginal = "CauanMendes";
        String textoCodificado = CodigoMorse.codificar(textoOriginal);
        System.out.println("Texto original: " + textoOriginal);
        System.out.println("Codificado: " + textoCodificado);

        String textoDecodificado = CodigoMorse.decodificar(textoCodificado);
        System.out.println("Decodificado: " + textoDecodificado);

        String morseInvalido = ".- ... ---- ---- ...";
        System.out.println("Decodificação de código inválido: " + CodigoMorse.decodificar(morseInvalido));
    }
}

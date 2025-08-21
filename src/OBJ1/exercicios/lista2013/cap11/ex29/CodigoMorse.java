
package exercicios.lista2013.cap11.ex29;

public class CodigoMorse {

    public static String codificar(String input) {
        String resultado = "";

        for (char c : input.toUpperCase().toCharArray()) {
            String morse = (c == 'A') ? ".-" :
                           (c == 'B') ? "-..." :
                           (c == 'C') ? "-.-." :
                           (c == 'D') ? "-.." :
                           (c == 'E') ? "." :
                           (c == 'F') ? "..-." :
                           (c == 'G') ? "--." :
                           (c == 'H') ? "...." :
                           (c == 'I') ? ".." :
                           (c == 'J') ? ".---" :
                           (c == 'K') ? "-.-" :
                           (c == 'L') ? ".-.." :
                           (c == 'M') ? "--" :
                           (c == 'N') ? "-." :
                           (c == 'O') ? "---" :
                           (c == 'P') ? ".--." :
                           (c == 'Q') ? "--.-" :
                           (c == 'R') ? ".-." :
                           (c == 'S') ? "..." :
                           (c == 'T') ? "-" :
                           (c == 'U') ? "..-" :
                           (c == 'V') ? "...-" :
                           (c == 'W') ? ".--" :
                           (c == 'X') ? "-..-" :
                           (c == 'Y') ? "-.--" :
                           (c == 'Z') ? "--.." :
                           (c == '.') ? ".-.-.-" :
                           (c == ',') ? "--..--" : null;

            if (morse != null) {
                resultado += morse + " ";
            }
        }

        return resultado.trim();
    }

    public static String decodificar(String input) {
        String resultado = "";
        String[] codigos = input.split(" ");

        for (String codigo : codigos) {
            char caractere = (codigo.equals(".-")) ? 'A' :
                             (codigo.equals("-...")) ? 'B' :
                             (codigo.equals("-.-.")) ? 'C' :
                             (codigo.equals("-..")) ? 'D' :
                             (codigo.equals(".")) ? 'E' :
                             (codigo.equals("..-.")) ? 'F' :
                             (codigo.equals("--.")) ? 'G' :
                             (codigo.equals("....")) ? 'H' :
                             (codigo.equals("..")) ? 'I' :
                             (codigo.equals(".---")) ? 'J' :
                             (codigo.equals("-.-")) ? 'K' :
                             (codigo.equals(".-..")) ? 'L' :
                             (codigo.equals("--")) ? 'M' :
                             (codigo.equals("-.")) ? 'N' :
                             (codigo.equals("---")) ? 'O' :
                             (codigo.equals(".--.")) ? 'P' :
                             (codigo.equals("--.-")) ? 'Q' :
                             (codigo.equals(".-.")) ? 'R' :
                             (codigo.equals("...")) ? 'S' :
                             (codigo.equals("-")) ? 'T' :
                             (codigo.equals("..-")) ? 'U' :
                             (codigo.equals("...-")) ? 'V' :
                             (codigo.equals(".--")) ? 'W' :
                             (codigo.equals("-..-")) ? 'X' :
                             (codigo.equals("-.--")) ? 'Y' :
                             (codigo.equals("--..")) ? 'Z' :
                             (codigo.equals(".-.-.-")) ? '.' :
                             (codigo.equals("--..--")) ? ',' : '?';

            resultado += caractere;
        }

        return resultado.toString();
    }
}

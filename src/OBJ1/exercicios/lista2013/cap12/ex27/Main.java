
package exercicios.lista2013.cap12.ex27;

public class Main {
    public static void main(String[] args) {
        MaquinaDeKaraoke mk = new MaquinaDeKaraoke();
        
        mk.addMusica("Lets GO");
        mk.addMusica("Lets GO 2");
        mk.addMusica("Lets GO 3");
        mk.addMusica("Lets GO 4");
        mk.addMusica("Lets GO 5");
        
        mk.tocouMusica();
        
        mk.adiar("Lets GO 2");
        mk.antecipar("Lets GO 5");
        
        System.out.println(mk);
    }
}

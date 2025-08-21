package exercicios.lista2013.cap8.ex19;
import java.time.LocalDate;

public class LivroBiblioteca extends Livro{
    
    private int numExemplar;
    private int codCatalogo;


    public LivroBiblioteca(String titulo, String genero, int anoPubli, String autor, int numExemplar, int codCatalogo) {
        super(titulo, genero, anoPubli, autor);
        setNumExemplar(numExemplar);
        setCodCatalogo(codCatalogo);
    }
    
    
    private void setNumExemplar(int numExemplar) {
        this.numExemplar = numExemplar;
    }

    public void setCodCatalogo(int codCatalogo) {
        this.codCatalogo = codCatalogo;
    }

    public int getCodCatalogo() {
        return codCatalogo;
    }
    

   
    public int getNumExemplar() {
        return numExemplar;
    }
   
}

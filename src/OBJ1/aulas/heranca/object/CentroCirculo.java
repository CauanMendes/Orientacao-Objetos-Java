package aulas.heranca.object;

public class CentroCirculo extends Ponto{

    public CentroCirculo(double x, double y) {
        super(x, y);
    }
    public CentroCirculo(){}
   @Override
   public String toString(){
       String resultado;
       
       resultado = "O centro do circulo é (" + getX() + ", " + getY() + ")";
       return resultado;
   }
}

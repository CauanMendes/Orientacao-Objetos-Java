package aulas.heranca.object;

public class Ponto {
    
    private double x, y;
    
    public Ponto(){
        this(0, 0);
    }
    
    public Ponto(double x, double y){
        setX(x);
        setY(y);
    }
    
    @Override
    public String toString(){
        String resultado = "(" + getX() + ", " + getY() + ")";
        
        String aux = super.toString();
        
        System.out.println(aux);
        
        int indice = aux.lastIndexOf("@") + 1;
        
        String endereco = aux.substring(indice);
        
        resultado += "O endereço de memória é: " + endereco;
        return resultado;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }
    
    
    
}

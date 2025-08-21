package aulas.classe.metodos.sobrecarga;

public class Ponto {
    
    private double x, y;
    private boolean xPositivo, yPositivo;
    
    
    //Exemplos de SobreCarga
    public Ponto(String c, double v){
        if(c.equals("x")){
            setX(v);
            setY(0.0);
        }
        else if(c.equals("y")){
            setY(v);
            setX(0.0);
        }
        else{
            setY(0.0);
            setX(0.0);
        }
    }
    
    public Ponto(){
        //setX(0.0);
        //setY(0.0);
        //Chamando o construtor Principal
        this(0.0, 0.0);
    }
    
    public Ponto(double x, double y) {
        //Construtor Prinipal
        setX(x);
        setY(y);
    }

    public boolean isXPositivo() {
        return xPositivo;
    }

    public boolean isYPositivo() {
        return yPositivo;
    }

    public double getX() {
        return x;
        
    }

    public double getY() {
        return y;
    }

    public void setX(double x) {
        this.x = x;
        setXPositivo(x >= 0);
    }

    public void setY(double y) {
        this.y = y;
        setYPositivo(y >= 0);
    }
    
        public void setX() {
        setX(0.0);
    }

    public void setY() {
        setY(0.0);
    }

    private void setXPositivo(boolean xPositivo) {
        this.xPositivo = xPositivo;
    }

    private void setYPositivo(boolean yPositivo) {
        this.yPositivo = yPositivo;
    }
   
}

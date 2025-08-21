
package exercicios.lista2013.cap9.ex14;

public class Quadrado implements ObjetoGeometrico {
    
    private Ponto2D baixoDir, cimaEsq;
    
    public Quadrado(Ponto2D bd, Ponto2D ce){
        setBaixoDir(bd);
        setCimaEsq(ce);
    }

    private Ponto2D getBaixoDir() {
        return baixoDir;
    }

    private void setBaixoDir(Ponto2D baixoDir) {
        this.baixoDir = baixoDir;
    }

    private Ponto2D getCimaEsq() {
        return cimaEsq;
    }

    private void setCimaEsq(Ponto2D cimaEsq) {
        this.cimaEsq = cimaEsq;
    }
    
    
    @Override
    public Ponto2D centro(){
        double coordX = (baixoDir.getX()+cimaEsq.getX())/2.;
        double coordY = (baixoDir.getY()+cimaEsq.getY())/2.;
        return new Ponto2D(coordX,coordY);
    }
    
    @Override
    public double calculaPerimetro(){
        double lado = Math.abs(baixoDir.getX() - cimaEsq.getX());
        return lado*4;
    }
    
    @Override
    public double calculaArea(){
        double lado = Math.abs(baixoDir.getX() - cimaEsq.getX());
        return lado*lado;
    }
    
    @Override
    public String toString(){
        return "Quadrado com cantos "+baixoDir+ " e "+cimaEsq;
    }
}

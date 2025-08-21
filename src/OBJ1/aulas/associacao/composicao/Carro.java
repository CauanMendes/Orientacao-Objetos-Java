package aulas.associacao.composicao;

public class Carro {
    
    private Roda diantEsq, diantDir, trasEsq, trasDir;

    public Carro() {
        
        diantEsq = new Roda();
        diantDir = new Roda();
        trasEsq = new Roda();
        trasDir = new Roda();
        
    }
    
    public Roda getDiantEsq(){
        return diantEsq;
    }
    public Roda getDiantDir(){
        return diantDir;
    }
    public Roda getTrasEsq(){
        return trasEsq;
    }
    public Roda getTrasDir(){
        return trasDir;
    }

    public void setDiantEsq(Roda r){
        diantEsq = r;
    }
    public void setDiantDir(Roda r){
        diantDir = r;
    }
    public void setTrasEsq(Roda r){
        trasEsq = r;
    }
    public void setTrasDir(Roda r){
        trasDir = r;
    }
}

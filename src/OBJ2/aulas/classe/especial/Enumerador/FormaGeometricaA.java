package OBJ2.aulas.classe.especial.Enumerador;

public class FormaGeometricaA {
    public enum Cor {
        VERMELHO, AZUL, BRANCO, VERDE, PRETO
    };
    
    private Cor corPreenchimento;
    private Cor corBorda;

    public FormaGeometricaA(Cor corPreenchimento, Cor corBorda) {
        setCorBorda(corBorda);
        setCorPreenchimento(corPreenchimento);
    }
    
    

    public Cor getCorPreenchimento() {
        return corPreenchimento;
    }

    public void setCorPreenchimento(Cor corPreenchimento) {
        this.corPreenchimento = corPreenchimento;
    }

    public Cor getCorBorda() {
        return corBorda;
    }

    public void setCorBorda(Cor corBorda) {
        this.corBorda = corBorda;
    }
    
}

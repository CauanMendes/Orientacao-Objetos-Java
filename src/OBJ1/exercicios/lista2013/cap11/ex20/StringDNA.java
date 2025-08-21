
package exercicios.lista2013.cap11.ex20;

public class StringDNA {
    private String dna;

    public StringDNA(String dna) {
        setDna(dna);
    }

    public String getDna() {
        return dna;
    }

    public void setDna(String dna) {
        String result = "";
        dna = dna.toUpperCase();
        for(int i = 0; i < dna.length(); i++){
            if(dna.charAt(i) == 'A'){
                result += 'A';
            }
            if(dna.charAt(i) == 'C'){
                result += 'C';
            }
            if(dna.charAt(i) == 'T'){
                result += 'T';
            }
            if(dna.charAt(i) == 'G'){
                result += 'G';
            }
        }
        
        this.dna = result;
    }
    
    public int quantosG(){
        int result = 0;
        for(int i = 0; i < dna.length(); i++){
            if(dna.charAt(i) == 'G'){
                result ++;
            }
        }
        return result;
    }
    
       public int quantosA(){
        int result = 0;
        for(int i = 0; i < dna.length(); i++){
            if(dna.charAt(i) == 'A'){
                result ++;
            }
        }
        return result;
    }
       
       public int quantosT(){
        int result = 0;
        for(int i = 0; i < dna.length(); i++){
            if(dna.charAt(i) == 'T'){
                result ++;
            }
        }
        return result;
    }
       
       public int quantosC(){
        int result = 0;
        for(int i = 0; i < dna.length(); i++){
            if(dna.charAt(i) == 'C'){
                result ++;
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return "DNA: " + dna;
    }
    
    public char posicaoCaracter(int num){
        return dna.charAt(num);
    }
    
    public int tamanho(){
        return dna.length();
    }
}

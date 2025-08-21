
package ex2;

import ex1.*;

public class Livro implements Comparable<Livro>{
    
    public enum LivroGenero {
        RELIGIOSO, CONTO, ROMANCE, DIDATICO, INFANTIL, POESIA, BIOGRAFIAS, AUTOAJUDA
    };
    
    private String nome;
    private int ano;
    private double valor;
    private LivroGenero genero;

    public Livro(String nome, int ano, double valor, LivroGenero genero) {
        setNome(nome);
        setAno(ano);
        setValor(valor);
        setGenero(genero);
    }

    public String getNome() {
        return nome;
    }

    private void setNome(String nome) {
        if(nome != null){
            this.nome = nome;
        }else{
            throw new ErroSimples("Nome não pode ser null");
        }
        
    }

    public int getAno() {
        return ano;
    }

    private void setAno(int ano) {
        if(ano >= 0){
            this.ano = ano;
        }else{
            throw new ErroSimples("Ano não pode ser menor que zero");
        }
        
    }

    public double getValor() {
        return valor;
    }

    private void setValor(double valor) {
        if(valor >= 0){
          this.valor = valor;  
        }else{
            throw new ErroSimples("Valor não pode ser menor que zero");
        }
        
    }

    public LivroGenero getGenero() {
        return genero;
    }

    private void setGenero(LivroGenero genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Livro( " + "Nome: " + getNome() + ", Ano: " + getAno() + ", Valor: " + getValor() + ", Gênero: " + getGenero() + " )";
    }

    @Override
    public int compareTo(Livro t) {
        return getNome().compareTo(t.getNome());
    }
    
    
    
    
}

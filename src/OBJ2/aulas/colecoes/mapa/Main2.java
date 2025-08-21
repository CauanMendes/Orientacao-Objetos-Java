package OBJ2.aulas.colecoes.mapa;

import OBJ2.aulas.colecoes.Pessoa;
import java.util.HashMap;
import java.util.Map;

public class Main2 {
    public static void main(String[] args) {
        Map<String, Pessoa> funcionarios = new HashMap();
        
        funcionarios.put("444.555.556-42", new Pessoa("João", 21));
        funcionarios.put("444.554.556-42", new Pessoa("Maria", 32));
    }
}

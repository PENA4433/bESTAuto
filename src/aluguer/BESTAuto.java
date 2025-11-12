package aluguer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Classe que representa o sistema
 */
public class BESTAuto {
   private Map<String, Estacao> estacoes;
    private Map<String, Modelo> modelos;
    private Map<String, Viatura> viaturas;

    public BESTAuto() {
this.estacoes = new HashMap<>();
        this.modelos = new HashMap<>();
        this.viaturas = new HashMap<>();
    }
    

    // usar put para inserir por chave (id / matricula)
    public void putEstacao(String id, Estacao estacao) {
        this.estacoes.put(id, estacao);
    }

    public void putModelo(String id, Modelo modelo) {
        this.modelos.put(id, modelo);
    }

    public void putViatura(String matricula, Viatura viatura) {
        this.viaturas.put(matricula, viatura);
    }

    // getters por chave
    public Estacao getEstacao(String id) {
        return this.estacoes.get(id);
    }

    public Modelo getModelo(String id) {
        return this.modelos.get(id);
    }

    public Viatura getViatura(String matricula) {
        return this.viaturas.get(matricula);
    }
    public List<Estacao> getEstacoes() {
        return new ArrayList<>(estacoes.values());
    }

    public List<Modelo> getModelos() {
        return new ArrayList<>(modelos.values());
    }

    public List<Viatura> getViaturas() {
        return new ArrayList<>(viaturas.values());
    }
}
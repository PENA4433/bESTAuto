package aluguer;
public class Modelo {
    private String id;
    private String modelo;
    private Categoria categoria;
    private String marca;
    private String lotacao;
    private String bagagem;
    private String preco;


    public Modelo(String id, String modelo, Categoria categoria, String marca, String lotacao, String bagagem, String preco) {
        this.id = id;
        this.modelo = modelo;
        this.categoria = categoria;
        this.marca = marca;
        this.lotacao = lotacao;
        this.bagagem = bagagem;
        this.preco = preco;
    }

    public String getId() {
        return id;
    }

    public String getModelo() {
        return modelo;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public String getMarca() {
        return marca;
    }

    public String getLotacao() {
        return lotacao;
    }

    public String getBagagem() {
        return bagagem;
    }

    public String getPreco() {
        return preco;
    }
}


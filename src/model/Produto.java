package model;
public class Produto {
    private int id;
    private String nome;
    private double preco;
    private int codigo;

    public Produto() {
    }

    public Produto(int id, String nome, double preco, int codigo) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.codigo = codigo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setQuantidade(int quantidade) {
        this.codigo = quantidade;
    }

    @Override
    public String toString() {
        return "Produto [id =" + id + ", nome =" + nome + ", preço =" + preco + ", codigo =" + codigo + "]";
    }
}

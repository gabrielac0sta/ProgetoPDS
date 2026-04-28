package model;
public class Produto {
    private int id;
    private String nome;
    private double preco;
    private int codigo;
    private int qtd;

    public Produto() {
    }

    public Produto(int id, String nome, double preco, int codigo, int Qtd) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.codigo = codigo;
        this.qtd = qtd;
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

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    
    public int getQtd() {
        return qtd;
    }

    public void setQtd(int Qtd) {
        this.qtd = Qtd;
    }

    @Override
    public String toString() {
        return "Produto [id =" + id + ", nome =" + nome + ", preço =" + preco + ", codigo =" + codigo + ", quantidade:" + qtd + "]";
    }
}

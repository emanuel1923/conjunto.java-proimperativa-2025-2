public class Produto {
    private String descricao;
    private int quantidadeEstoque;
    private double preco;
    private String fornecedor;
    private String categoria;
    private int quantidadeMinima;

    public Produto(String descricao, int quantidadeEstoque, double preco, String fornecedor, String categoria, int quantidadeMinima) {
        this.descricao = descricao;
        this.quantidadeEstoque = quantidadeEstoque;
        this.preco = preco;
        this.fornecedor = fornecedor;
        this.categoria = categoria;
        this.quantidadeMinima = quantidadeMinima;
    }

    public String getDescricao() { return descricao; }
    public int getQuantidadeEstoque() { return quantidadeEstoque; }
    public double getPreco() { return preco; }
    public String getFornecedor() { return fornecedor; }
    public String getCategoria() { return categoria; }
    public int getQuantidadeMinima() { return quantidadeMinima; }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    @Override
    public String toString() {
        return String.format(
            "| %-15s | %-10d | R$ %-7.2f | %-12s | %-12s | Min: %-3d |",
            descricao, quantidadeEstoque, preco, fornecedor, categoria, quantidadeMinima
        );
    }
}
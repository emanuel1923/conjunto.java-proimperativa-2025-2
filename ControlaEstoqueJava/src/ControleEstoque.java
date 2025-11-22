import java.util.ArrayList;
import java.util.List;

public class ControleEstoque {
    private List<Produto> listaProdutos;

    public ControleEstoque() {
        this.listaProdutos = new ArrayList<>();
    }
    
    public void adicionarProduto(Produto produto) {
        listaProdutos.add(produto);
        System.out.println("✅ Produto '" + produto.getDescricao() + "' adicionado com sucesso.");
    }
    
    public Produto buscarProduto(String nome) {
        for (Produto p : listaProdutos) {
            if (p.getDescricao().equalsIgnoreCase(nome)) {
                return p;
            }
        }
        return null;
    }

    public void realizarEntrada(String nomeProduto, int quantidade) {
        Produto p = buscarProduto(nomeProduto);
        if (p != null) {
            p.setQuantidadeEstoque(p.getQuantidadeEstoque() + quantidade);
            System.out.println("📦 Entrada de " + quantidade + " unidades de " + nomeProduto + " registrada.");
        } else {
            System.out.println("❌ Produto não encontrado.");
        }
    }

    public void realizarSaida(String nomeProduto, int quantidade) {
        Produto p = buscarProduto(nomeProduto);
        if (p != null) {
            if (p.getQuantidadeEstoque() >= quantidade) {
                p.setQuantidadeEstoque(p.getQuantidadeEstoque() - quantidade);
                System.out.println("🚚 Saída de " + quantidade + " unidades de " + nomeProduto + " registrada.");
            } else {
                System.out.println("⚠ ERRO: Estoque insuficiente. Disponível: " + p.getQuantidadeEstoque());
            }
        } else {
            System.out.println("❌ Produto não encontrado.");
        }
    }

    public void exibirEstoqueAtual(List<Produto> produtos) {
        if (produtos.isEmpty()) {
            System.out.println("Estoque vazio ou filtro não retornou resultados.");
            return;
        }
        System.out.println("\n--------------------------------------------------------------------------------------------------");
        System.out.println("| Descrição       | Estoque    | Preço R$  | Fornecedor   | Categoria    | Mín: |");
        System.out.println("--------------------------------------------------------------------------------------------------");
        for (Produto p : produtos) {
            System.out.println(p.toString());
        }
        System.out.println("--------------------------------------------------------------------------------------------------");
    }
    
    public void exibirEstoqueAtual() {
        exibirEstoqueAtual(this.listaProdutos);
    }

    public void verificarEstoqueMinimo() {
        System.out.println("\n--- ALERTAS DE ESTOQUE MÍNIMO (Ponto de Pedido) ---");
        boolean alerta = false;
        for (Produto p : listaProdutos) {
            if (p.getQuantidadeEstoque() <= p.getQuantidadeMinima()) {
                System.out.println("⚠ ATENÇÃO: " + p.getDescricao() + " (" + p.getCategoria() + ") precisa de reposição! Estoque atual: " + p.getQuantidadeEstoque() + " (Mínimo: " + p.getQuantidadeMinima() + ")");
                alerta = true;
            }
        }
        if (!alerta) {
            System.out.println("✅ Nenhum produto está abaixo do nível de estoque mínimo.");
        }
    }

    public List<Produto> filtrarPorFornecedor(String fornecedor) {
        List<Produto> filtrados = new ArrayList<>();
        for (Produto p : listaProdutos) {
            if (p.getFornecedor().equalsIgnoreCase(fornecedor)) {
                filtrados.add(p);
            }
        }
        return filtrados;
    }
    
    public List<Produto> filtrarPorCategoria(String categoria) {
        List<Produto> filtrados = new ArrayList<>();
        for (Produto p : listaProdutos) {
            if (p.getCategoria().equalsIgnoreCase(categoria)) {
                filtrados.add(p);
            }
        }
        return filtrados;
    }

    public double calcularOTBPorCategoria(String categoria) {
        double valorTotalEmEstoque = 0;
        for (Produto p : listaProdutos) {
            if (p.getCategoria().equalsIgnoreCase(categoria)) {
                valorTotalEmEstoque += p.getQuantidadeEstoque() * p.getPreco();
            }
        }
        return valorTotalEmEstoque;
    }
}
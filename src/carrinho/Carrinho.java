package carrinho;

import produto.Produto;

import java.util.HashSet;
import java.util.Set;

public class Carrinho {
    private Set<Produto> produtos;

    public Carrinho() {
        produtos = new HashSet<>();
    }

    public Set<Produto> getProdutos() {
        return produtos;
    }

    public void addToCart(Produto produto) {
        produtos.add(produto);
    }

    public void removeFromCart(Produto produto) {
        if (!produtos.contains(produto)) return;
        produtos.remove(produto);
    }

    public double totalCost() {
        return produtos.stream().map(p -> p.getPrice() * p.getQuantidade())
                .reduce(0.0, Double::sum);
    }
}

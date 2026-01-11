package factory;

import produto.*;

import java.util.Map;
import java.util.function.Supplier;

public class ProdutoFactory {
    private static Map<String, Supplier<Produto>> PRODUTOS = Map.of(
            "1", Televisao::new,
            "2", Radio::new,
            "3", Videogame::new,
            "4", Celular::new,
            "5", Tablet::new
    );

    public static Produto criar(String opcao) {
        Supplier<Produto> myProduto = PRODUTOS.get(opcao);
        if (myProduto == null) throw new IllegalArgumentException("Produto inválido");
        return myProduto.get();
    }
}

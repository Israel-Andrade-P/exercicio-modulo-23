import carrinho.Carrinho;
import factory.ProdutoFactory;
import produto.Produto;

void main() {
    Scanner sc = new Scanner(System.in);
    System.out.println("Olá! Muito bem vindo!");
    Carrinho carrinho = new Carrinho();
    while (true) {
        System.out.println("""
                O que deseja adicionar ao carrinho?
                1 - Televisão
                2 - Rádio
                3 - Videogame
                4 - Celular
                5 - Tablet
                0 - Finalizar
                """);
        String input = sc.nextLine();
        if (input.equals("0")) break;
        System.out.println("Quantidade: ");
        int quantity = Integer.parseInt(sc.nextLine());
        try {
            Produto produto = ProdutoFactory.criar(input);
            produto.setQuantidade(quantity);
            carrinho.addToCart(produto);
            System.out.println("Produto adicionado!");
        }catch (IllegalArgumentException exp) {
            System.out.println("ERRO! " + exp.getMessage());
        }
    }

    for (Produto produto : carrinho.getProdutos()) {
        System.out.printf("Nome: %s\nPreço: %.2f\nQuantidade: %d\n", produto.getName(), produto.getPrice(), produto.getQuantidade());
    }

    System.out.printf("Total a pagar: R$%.2f\n", carrinho.totalCost());
}

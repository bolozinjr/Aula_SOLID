package LSP;

public class Main {
    public static void main(String[] args) {
        Produto pizza = new Pizza("Pizza de Calabresa", 79.00);
        Produto hamburguer = new Hamburguer("X-Egg",  39.50);
        Produto bebida = new Bebida("Suco de Laranja", 9.00);

        pizza.exibirProduto();
        System.out.println();

        hamburguer.exibirProduto();
        System.out.println();

        bebida.exibirProduto();
    }
}

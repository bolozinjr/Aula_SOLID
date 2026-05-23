package LSP;

public class Produto {
    protected String nome;
    protected Double preco;

    public Produto(String nome, Double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public void exibirProduto() {
        System.out.println("Produto: " + nome);
        System.out.println("Preco: " + preco);
    }
}

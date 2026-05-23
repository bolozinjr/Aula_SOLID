package OCP;

public class Main{
    public static void main(String[] args) {
        Pagamento cartao = new PagamentoViaCartao();
        Pagamento pix = new PagamentoViaPix();
        Pagamento dinheiro = new PagamentoDinheiro();

        cartao.pagar(25);
        pix.pagar(49.90);
        dinheiro.pagar(85);
    }
}
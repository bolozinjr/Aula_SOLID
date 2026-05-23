package OCP;

public class PagamentoViaPix implements Pagamento {
    
    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento via PIX concluído : R$ " + valor);
    }
}
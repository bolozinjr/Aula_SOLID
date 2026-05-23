package OCP;

public class PagamentoViaCartao implements Pagamento {
    
    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento via cartao concluído : R$ " + valor);
    }
}
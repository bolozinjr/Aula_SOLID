package OCP;

public class PagamentoDinheiro implements Pagamento {
    
    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento em dinheiro concluído : R$ " + valor);
    }
}
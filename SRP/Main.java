public class Main{
    public static void main(String[] args) {
        Pedido pedido = new Pedido("Marcos", "Pizza de Calabresa", 59.90);

        PedidoRepository repository = new PedidoRepository();
        PedidoRelatorio relatorio = new PedidoRelatorio();

        repository.salvar(pedido);
        relatorio.exibir(pedido);
    }
}
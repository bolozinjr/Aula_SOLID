package ISP;

public class Atendente implements GerenciarPedido, Notificacao{
    @Override
    public void gerenciarPedido() {
        System.out.println("Atendente gerenciando o pedido.");
    }

    public void enviarNotificacao() {
        System.out.println("Atendente enviando notificacao ao cliente.");
    }
}
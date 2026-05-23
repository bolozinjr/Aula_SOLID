package ISP;

public class Main {
    public static void main(String[] args) {
        Administrador administrador = new Administrador();
        Atendente atendente = new Atendente();
        Entregador entregador = new Entregador();

        administrador.gerarRelatorio();
        administrador.gerenciarPedido();

        atendente.gerenciarPedido();
        atendente.enviarNotificacao();

        entregador.gerenciarEntrega();
    }
}
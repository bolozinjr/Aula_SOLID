package ISP;

public class Administrador implements Relatorio, GerenciarPedido {
    
    @Override
    public void gerarRelatorio() {
        System.out.println("Administrador gerando o relatório.");
    }

    public void gerenciarPedido() {
        System.out.println("Administrador gerenciando os pedidos.");
    }
    
}

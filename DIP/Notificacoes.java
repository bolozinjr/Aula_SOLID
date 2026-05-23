package DIP;

public class Notificacoes {

    private Notificador notificador;

    public Notificacoes(Notificador notificador) {
        this.notificador = notificador;
    }

    public void notificar (String mensagem) {
        notificador.enviar(mensagem);
    }
}

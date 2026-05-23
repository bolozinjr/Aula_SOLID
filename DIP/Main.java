package DIP;

public class Main {

    public static void main(String[] args) {

        Notificador email = new EnvioEmail();
        Notificacoes emails = new Notificacoes(email);
        emails.notificar("O seu pedido saiu para entrega!");

        Notificador sms = new EnvioSMS();
        Notificacoes SMS = new Notificacoes(sms);
        SMS.notificar("O Seu pedido foi entregue!");

        Notificador whatsapp = new EnvioWhatsApp();
        Notificacoes Whats = new Notificacoes(whatsapp);
        Whats.notificar("O seu pagamento foi aprovado!");
    }
}
package DIP;

public class EnvioEmail implements Notificador {

    @Override
    public void enviar(String mensagem){
        System.out.println("Email enviado: " + mensagem);
    }    
}

import java.util.List;

public class ProcessadorNotif {
    public void processar(List<Notificavel> notificaveis) {
        for (Notificavel n : notificaveis) {
            n.notificarCliente(); 
        }
    }
}


import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Criação de serviços
        Instalacao servicoInstalacao = new Instalacao(1, "Cliente A", "Dados A", "Equipamento A");
        Manutencao servicoManutencao = new Manutencao(2, "Cliente B", "Dados B", "Defeito B");

        // Lista de serviços
        List<Servico> servicos = Arrays.asList(servicoInstalacao, servicoManutencao);

        // Processamento dos serviços
        Processador processador = new Processador();
        processador.processar(servicos);

        // Lista de serviços notificáveis
        List<Notificavel> notificaveis = Arrays.asList(servicoInstalacao, servicoManutencao);

        // Processamento das notificações
        ProcessadorNotif processadorNotif = new ProcessadorNotif();
        processadorNotif.processar(notificaveis);
    }
}


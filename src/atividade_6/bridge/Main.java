package atividade_6.bridge;

public class Main {
    public static void main(String[] args) {
        Notificacao notifacaoSimples = new NotificacaoSimples(new Whatsapp());
        Notificacao notifacaoCobranca = new NotificacaoCobranca(new SMS());
        Notificacao notifacaoUrgente = new NotificacaoUrgente(new Email());

        notifacaoSimples.enviar("Art", "Olá! tudo bem?");
        notifacaoCobranca.enviar("Igris", "Fatura Disponível!");
        notifacaoUrgente.enviar("Yamal", "Verifique sua Conta!");
    }
}

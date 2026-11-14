package atividade_6.bridge;

public class NotificacaoUrgente extends Notificacao{
    public NotificacaoUrgente(CanalEnvio canal) {
        super(canal);
    }

    @Override
    public void enviar(String destinatario, String mensagem) {
        canal.enviar(destinatario, mensagem);
    }
}

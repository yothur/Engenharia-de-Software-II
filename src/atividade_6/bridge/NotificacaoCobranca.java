package atividade_6.bridge;

public class NotificacaoCobranca extends Notificacao{
    public NotificacaoCobranca(CanalEnvio canal) {
        super(canal);
    }

    @Override
    public void enviar(String destinatario, String mensagem) {
        canal.enviar(destinatario, mensagem);
    }
}

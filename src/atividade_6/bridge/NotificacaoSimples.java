package atividade_6.bridge;

public class NotificacaoSimples extends Notificacao{

    public NotificacaoSimples(CanalEnvio canal) {
        super(canal);
    }

    @Override
    public void enviar(String destinatario, String mensagem) {
        canal.enviar(destinatario, mensagem);
    }
}

package atividade_6.bridge;

public abstract class Notificacao {
    protected CanalEnvio canal;

    public Notificacao(CanalEnvio canal){
        this.canal = canal;
    }
    public abstract void enviar(String destinatario, String mensagem);
}

package atividade_6.bridge;

public class Email implements CanalEnvio{
    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.printf("Email para %s: %s\n", destinatario, mensagem);
    }
}

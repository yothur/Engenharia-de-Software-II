package atividade_6.bridge;

public class SMS implements CanalEnvio{
    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.printf("SMS para %s: %s\n", destinatario, mensagem);
    }
}

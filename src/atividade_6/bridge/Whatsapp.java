package atividade_6.bridge;

public class Whatsapp implements CanalEnvio{
    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.printf("WhatsApp para %s: %s\n", destinatario, mensagem);
    }
}

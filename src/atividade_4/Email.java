package atividade_4;

public class Email implements Notificacao{
    @Override
    public String enviar(String mensagem) {
        return "Enviando..." + mensagem;
    }
}

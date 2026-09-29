package atividade_4;

public class Push implements Notificacao{
    @Override
    public String enviar(String mensagem) {
        return "Enviando..." + mensagem;
    }
}

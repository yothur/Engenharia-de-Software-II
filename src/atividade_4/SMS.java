package atividade_4;

public class SMS implements Notificacao{
    @Override
    public String enviar(String mensagem) {
        return "Enviando..." + mensagem;
    }
}

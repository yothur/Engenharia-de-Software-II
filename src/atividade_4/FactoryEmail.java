package atividade_4;

public class FactoryEmail extends FactoryNotificacao{
    @Override
    public Notificacao create() {
        return new Email();
    }

}

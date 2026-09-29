package atividade_4;

public class FactorySMS extends FactoryNotificacao{
    @Override
    public Notificacao create() {
        return new Push();
    }

}

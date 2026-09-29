package padroes_de_projeto.padrao_factory;

public class FactoryNavio extends FactoryTransporte{
    @Override
    public Transporte create() {
        return new Navio();
    }
}

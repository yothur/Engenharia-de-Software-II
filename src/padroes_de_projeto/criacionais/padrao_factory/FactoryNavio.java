package padroes_de_projeto.criacionais.padrao_factory;

public class FactoryNavio extends FactoryTransporte{
    @Override
    public Transporte create() {
        return new Navio();
    }
}

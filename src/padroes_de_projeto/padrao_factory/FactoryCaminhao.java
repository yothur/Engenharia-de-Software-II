package padroes_de_projeto.padrao_factory;

public class FactoryCaminhao extends FactoryTransporte{
    @Override
    public Transporte create() {
        return new Caminhao();
    }
}

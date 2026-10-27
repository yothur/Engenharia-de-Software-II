package padroes_de_projeto.criacionais.padrao_factory;

public class FactoryCaminhao extends FactoryTransporte{
    @Override
    public Transporte create() {
        return new Caminhao();
    }
}

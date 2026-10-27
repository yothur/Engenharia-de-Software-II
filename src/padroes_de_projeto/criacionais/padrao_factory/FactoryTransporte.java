package padroes_de_projeto.criacionais.padrao_factory;

public abstract class FactoryTransporte {
    public abstract Transporte create();
}
//se não existir precisaria criar um metodo pra cada item

// poderia fazer só com interface também

// mas é interessante aqui, pois não obriga a usar tudo, mas o metodo não pode ser abstrato nesse caso
package padroes_de_projeto.estruturais.decorator.model;

import padroes_de_projeto.estruturais.decorator.interfaces.Veiculo;

public class Carro implements Veiculo {
    @Override
    public String descricao() {
        return "Carro esportivo";
    }

    @Override
    public int velocidade() {
        return 180;
    }

    @Override
    public double preco() {
        return 80000;
    }
}

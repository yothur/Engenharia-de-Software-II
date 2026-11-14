package padroes_de_projeto.estruturais.decorator.upgrades;

import padroes_de_projeto.estruturais.decorator.abstraction.UpgradeDecorator;
import padroes_de_projeto.estruturais.decorator.interfaces.Veiculo;

public class Blindagem extends UpgradeDecorator {
    public Blindagem(Veiculo veiculo) {
        super(veiculo);
    }

    @Override
    public int velocidade() {
        return super.velocidade() - 50;
    }

    @Override
    public double preco() {
        return super.preco() + 10000;
    }
}
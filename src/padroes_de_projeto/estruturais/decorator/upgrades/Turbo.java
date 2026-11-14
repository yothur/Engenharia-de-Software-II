package padroes_de_projeto.estruturais.decorator.upgrades;

import padroes_de_projeto.estruturais.decorator.abstraction.UpgradeDecorator;
import padroes_de_projeto.estruturais.decorator.interfaces.Veiculo;

public class Turbo extends UpgradeDecorator {
    public Turbo(Veiculo veiculo) {
        super(veiculo);
    }

    @Override
    public int velocidade() {
        return super.velocidade() + 120;
    }
}
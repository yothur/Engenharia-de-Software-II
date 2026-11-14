package padroes_de_projeto.estruturais.decorator.upgrades;

import padroes_de_projeto.estruturais.decorator.abstraction.UpgradeDecorator;
import padroes_de_projeto.estruturais.decorator.interfaces.Veiculo;

public class Limitador extends UpgradeDecorator {

    public Limitador(Veiculo veiculo) {
        super(veiculo);
    }

    @Override
    public int velocidade() {
        if(super.velocidade() > 200) {
            return 200;
        }
        return super.velocidade();
    }
}
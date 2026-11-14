package atividade_6.decorator.upgrades;

import atividade_6.decorator.Arma;
import atividade_6.decorator.UpgradeDecorator;

public class Pingente extends UpgradeDecorator {
    public Pingente(Arma arma) {
        super(arma);
    }

    @Override
    public String getDescricao() {
        return arma.getDescricao() + " + Pingente";
    }
}

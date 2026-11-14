package atividade_6.decorator.upgrades;

import atividade_6.decorator.Arma;
import atividade_6.decorator.UpgradeDecorator;

public class Skin extends UpgradeDecorator {
    public Skin(Arma arma) {
        super(arma);
    }

    @Override
    public String getDescricao() {
        return arma.getDescricao() + " + Skin";
    }
}

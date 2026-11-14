package atividade_6.decorator.upgrades;

import atividade_6.decorator.Arma;
import atividade_6.decorator.UpgradeDecorator;

public class PenteEstendido extends UpgradeDecorator {
    public PenteEstendido(Arma arma) {
        super(arma);
    }

    @Override
    public String getDescricao() {
        return arma.getDescricao() + " + Pente Estendido";
    }
}

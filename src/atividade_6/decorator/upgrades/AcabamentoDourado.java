package atividade_6.decorator.upgrades;

import atividade_6.decorator.Arma;
import atividade_6.decorator.UpgradeDecorator;

public class AcabamentoDourado extends UpgradeDecorator {
    public AcabamentoDourado(Arma arma) {
        super(arma);
    }

    @Override
    public String getDescricao() {
        return arma.getDescricao() + " + Acabamento Dourado";
    }
}

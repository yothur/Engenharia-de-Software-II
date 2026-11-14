package atividade_6.decorator.upgrades;

import atividade_6.decorator.Arma;
import atividade_6.decorator.UpgradeDecorator;

public class Silenciador extends UpgradeDecorator {

    public Silenciador(Arma arma) {
        super(arma);

        if (arma.getTipo().equals("Bazuca")){
            throw new IllegalArgumentException("Upgrade Invalido para Bazuca");
        }

    }

    @Override
    public String getDescricao() {
        return arma.getDescricao() + " + Silenciador";
    }
}

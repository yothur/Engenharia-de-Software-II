package atividade_6.decorator.upgrades;

import atividade_6.decorator.Arma;
import atividade_6.decorator.UpgradeDecorator;

public class Nome extends UpgradeDecorator {

    private String nome;

    public Nome(Arma arma, String nome) {
        super(arma);
        this.nome = nome;
    }

    @Override
    public String getDescricao() {
        return arma.getDescricao() + "+ Nome: " + this.nome;
    }
}

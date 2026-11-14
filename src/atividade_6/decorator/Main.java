package atividade_6.decorator;

import atividade_6.decorator.upgrades.Mira;
import atividade_6.decorator.upgrades.Nome;
import atividade_6.decorator.upgrades.PinturaCromada;
import atividade_6.decorator.upgrades.Silenciador;

public class Main {
    public static void main(String[] args) {

        Arma arma1 = new Pistola();

        arma1 = new Mira(arma1);
        arma1 = new Silenciador(arma1);
        arma1 = new PinturaCromada(arma1);
        arma1 = new Nome(arma1, "Art001");

        System.out.println(arma1.getDescricao());

        System.out.println("-=-=-=-=-=-=-=-=-=-");

        try {
            Arma arma2 = new Bazuca();
        }catch (IllegalArgumentException e ){
            System.out.println(e.getMessage());
        }
    }
}

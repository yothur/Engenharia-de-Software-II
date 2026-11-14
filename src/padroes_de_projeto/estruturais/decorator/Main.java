package padroes_de_projeto.estruturais.decorator;

import padroes_de_projeto.estruturais.decorator.interfaces.Veiculo;
import padroes_de_projeto.estruturais.decorator.model.Carro;
import padroes_de_projeto.estruturais.decorator.upgrades.Blindagem;
import padroes_de_projeto.estruturais.decorator.upgrades.Limitador;
import padroes_de_projeto.estruturais.decorator.upgrades.Turbo;

public class Main {
    public static void main(String[] args) {

        Veiculo carro = new Carro();
        carro = new Turbo(carro);
        carro = new Turbo(carro);
        carro = new Blindagem(carro);

        carro = new Limitador(carro);
        System.out.println(carro.velocidade());
        System.out.println(carro.preco());


    }
}
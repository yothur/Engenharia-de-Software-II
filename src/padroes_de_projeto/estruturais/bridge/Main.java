package padroes_de_projeto.estruturais.bridge;

import padroes_de_projeto.estruturais.bridge.model.Geladeira;
import padroes_de_projeto.estruturais.bridge.model.Sim;
import padroes_de_projeto.estruturais.bridge.services.BarraStatus;
import padroes_de_projeto.estruturais.bridge.services.Celular;

public class Main {
    public static void main(String[] args) {
        Sim sim = new Sim();

        Geladeira geladeira = new Geladeira(new Celular());
        geladeira.verificar(sim);

        geladeira.trocarCanal(new BarraStatus());
        geladeira.verificar(sim);
    }
}

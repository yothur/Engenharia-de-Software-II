package padroes_de_projeto.estruturais.bridge.services;

import padroes_de_projeto.estruturais.bridge.interfaces.CanalDeNotificacao;
import padroes_de_projeto.estruturais.bridge.model.Sim;

public class AlertaTela implements CanalDeNotificacao {
    @Override
    public void notificar(Sim sim, String necessidade) {
        sim.mostrarAviso(necessidade);
    }
}
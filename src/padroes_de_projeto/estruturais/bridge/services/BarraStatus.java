package padroes_de_projeto.estruturais.bridge.services;

import padroes_de_projeto.estruturais.bridge.interfaces.CanalDeNotificacao;
import padroes_de_projeto.estruturais.bridge.model.Sim;

public class BarraStatus implements CanalDeNotificacao {
    @Override
    public void notificar(Sim sim, String necessidade) {
        sim.atualizarBarra(necessidade);
    }
}
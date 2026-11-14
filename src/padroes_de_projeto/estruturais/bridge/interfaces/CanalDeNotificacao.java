package padroes_de_projeto.estruturais.bridge.interfaces;

import padroes_de_projeto.estruturais.bridge.model.Sim;

public interface CanalDeNotificacao {
    void notificar(Sim sim, String necessidade);
}

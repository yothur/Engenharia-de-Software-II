package padroes_de_projeto.estruturais.bridge.abstraction;

import padroes_de_projeto.estruturais.bridge.interfaces.CanalDeNotificacao;
import padroes_de_projeto.estruturais.bridge.model.Sim;

public abstract class ObjetoDaCasa {
    protected CanalDeNotificacao canal;

    public ObjetoDaCasa(CanalDeNotificacao canal) {
        this.canal = canal;
    }

    public void trocarCanal(CanalDeNotificacao novoCanal) {
        this.canal = novoCanal;
    }

    public abstract void verificar(Sim sim);
}

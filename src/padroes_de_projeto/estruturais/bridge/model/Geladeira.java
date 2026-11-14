package padroes_de_projeto.estruturais.bridge.model;

import padroes_de_projeto.estruturais.bridge.abstraction.ObjetoDaCasa;
import padroes_de_projeto.estruturais.bridge.interfaces.CanalDeNotificacao;

public class Geladeira extends ObjetoDaCasa {
    public Geladeira(CanalDeNotificacao canal) {
        super(canal);
    }

    @Override
    public void verificar(Sim sim) {
        canal.notificar(sim, "FOME");
    }
}

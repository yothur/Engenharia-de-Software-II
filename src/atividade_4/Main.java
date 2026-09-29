package atividade_4;

import padroes_de_projeto.padrao_factory.Caminhao;

public class Main {
    public static void main(String[] args) {

        Notificacao notificacaoEmail = new FactoryEmail().create();
        Notificacao notificacaoSMS = new FactorySMS().create();
        Notificacao notificacaoPush = new FactoryPush().create();

        System.out.println(notificacaoEmail.enviar("IDK"));
        System.out.println(notificacaoSMS.enviar("Oiii"));
        System.out.println(notificacaoPush.enviar("eaeee"));

    }
}

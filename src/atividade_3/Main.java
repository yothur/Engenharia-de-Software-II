package atividade_3;

public class Main {
    public static void main(String[] args) {

        // Padrão de Criação - Singleton

        LogService logService = LogService.getInstance();

        logService.registrarLog("I am Aatrox");
        logService.registrarLog("I am The World Ender");

    }
}

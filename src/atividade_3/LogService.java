package atividade_3;

public class LogService {

    private static LogService INSTANCE;

    private LogService() { // se o construtor não for privado, é possivel fazer uma instancia (new) e não estará utilizando o padrão
        System.out.println("Abrindo conexão com o banco...");
    }

    public static LogService getInstance() {
        if (INSTANCE == null){
            INSTANCE = new LogService();
        }
        return INSTANCE;
    }

    public void registrarLog(String log){
        System.out.println("LOG: " + log);
    }
}

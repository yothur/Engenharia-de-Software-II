package padroes_de_projeto.criacionais.padrao_singleton;

public class ConexaoBanco {

    private static ConexaoBanco INSTANCE;

    private ConexaoBanco() {
        System.out.println("Abrindo conexão com o banco...");
    }

    public static ConexaoBanco getInstance() {
        if (INSTANCE == null){
            INSTANCE = new ConexaoBanco();
        }
        return INSTANCE;
    }
}

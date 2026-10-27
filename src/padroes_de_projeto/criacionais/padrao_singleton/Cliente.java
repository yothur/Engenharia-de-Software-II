package padroes_de_projeto.criacionais.padrao_singleton;

public class Cliente {

    void initConexaoBanco() {
        ConexaoBanco instance = ConexaoBanco.getInstance();
    }
}

package padroes_de_projeto.criacionais.padrao_singleton;

public class Main {
    public static void main(String[] args) {


        // Padrão de Criação - Singleton
        // usado quando um objeto precisa apenas de uma instância para evitar redundância de codígo

        ConexaoBanco conexaoBancoPrincipal = ConexaoBanco.getInstance();
        ConexaoBanco conexaoBancoCliente = ConexaoBanco.getInstance();
        ConexaoBanco conexaoBancoAgencia = ConexaoBanco.getInstance();


        Cliente cliente = new Cliente();
        cliente.initConexaoBanco();
    }
}

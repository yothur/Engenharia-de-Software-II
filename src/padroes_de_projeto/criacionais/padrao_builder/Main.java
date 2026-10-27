package padroes_de_projeto.criacionais.padrao_builder;

public class Main {
    public static void main(String[] args) {

        Produto abacaxi = new Produto.Builder()
                .nome("Abacaxi")
                .build();
    }

}

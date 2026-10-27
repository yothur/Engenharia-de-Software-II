package padroes_de_projeto.criacionais.padrao_factory;

public class Main {
    public static void main(String[] args) {

        //Transporte caminhao = new Caminhao();
        //Transporte navio = new Navio();

        Transporte transporte = new FactoryCaminhao().create();

        if (transporte instanceof Caminhao){
            //código que manipula esse objeto
        }


    }
}

package atividade_5;

public class Main {
    public static void main(String[] args) {

        GabineteService service = new GabineteService();

        USB usb = new USB();
        service.realizarConexao(usb);

        System.out.println("-=-=-=-=-=-=");

        C entradaC = new C();
        TecladoAdapter adapter = new TecladoAdapter(entradaC);
        service.realizarConexao(adapter);
    }
}
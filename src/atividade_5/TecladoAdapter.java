package atividade_5;

public class TecladoAdapter implements Gabinete{

    private C entradaC;

    public TecladoAdapter(C entradaC) {
        this.entradaC = entradaC;
    }

    @Override
    public void conectarTeclado() {
        System.out.println("Convertendo USB-C para USB...");
        entradaC.conectar();
    }
}

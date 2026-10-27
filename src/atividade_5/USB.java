package atividade_5;

public class USB implements Gabinete{

    public void conectar() {
        System.out.println("Conectando dispositivo USB...");
    }

    @Override
    public void conectarTeclado() {
        conectar();
    }
}

package padroes_de_projeto.criacionais.atividade_5;

public class Main {
    public static void main(String[] args) {
        Computador computadorGamer = new ComputadorGamer().criar();
        Computador computadorNormal = new ComputadorNormal().criar();

        System.out.println(computadorGamer);
        System.out.println(computadorNormal);
    }
}

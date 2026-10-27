package padroes_de_projeto.criacionais.atividade_5;

public class ComputadorGamer {
    public Computador criar(){
        return new Computador.Builder()
            .placaMae("Gigabyte B550 Gaming X V2")
            .MemoriaRAM("MEMORIA DE 16GB ASGARD")
            .processador("Ryzen 5500")
            .placaDeVideo("RX 7600")
            .fonte("ATX 750w")
            .gabinete("Pichau")
            .cooler("Rise Mode Black 240mm ARGB")
            .build();
    }

}

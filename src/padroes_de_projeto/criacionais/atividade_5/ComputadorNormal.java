package padroes_de_projeto.criacionais.atividade_5;

public class ComputadorNormal {
    public Computador criar(){
        return new Computador.Builder()
            .placaMae("ASUS prime H610M-E D4")
            .MemoriaRAM("4gb ram")
            .processador("intel i3")
            .fonte("Corsair CV450 450w")
            .gabinete("HP ATX")
            .cooler("AMD Socket 754")
            .build();
    }
}

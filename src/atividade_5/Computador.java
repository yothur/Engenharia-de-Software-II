package atividade_5;

import padroes_de_projeto.padrao_builder.Produto;

public class Computador {
    private String placaMae;
    private String memoriaRAM;
    private String cooler;
    private String processador;
    private String placaDeVideo;
    private String unidadeDeArmazenamento;
    private String fonte;
    private String gabinete;

    public Computador (Builder builder) {
        this.placaMae = builder.placaMae;
        this.memoriaRAM = builder.memoriaRAM;
        this.cooler = builder.cooler;
        this.processador = builder.processador;
        this.placaDeVideo = builder.placaDeVideo;
        this.unidadeDeArmazenamento = builder.unidadeDeArmazenamento;
        this.fonte = builder.fonte;
        this.gabinete = builder.gabinete;

    }

    public static class Builder {
        private String placaMae;
        private String memoriaRAM;
        private String cooler;
        private String processador;
        private String placaDeVideo;
        private String unidadeDeArmazenamento;
        private String fonte;
        private String gabinete;

        public Builder placaMae (String placaMae){
            this.placaMae = placaMae;
            return this;
        }
        public Builder MemoriaRAM (String memoriaRAM){
            this.memoriaRAM = memoriaRAM;
            return this;
        }
        public Builder cooler (String cooler){
            this.cooler = cooler;
            return this;
        }
        public Builder processador (String processador){
            this.processador = processador;
            return this;
        }
        public Builder placaDeVideo (String placaDeVideo){
            this.placaDeVideo = placaDeVideo;
            return this;
        }
        public Builder unidadeDeArmazenamento (String unidadeDeArmazenamento){
            this.unidadeDeArmazenamento = unidadeDeArmazenamento;
            return this;
        }
        public Builder fonte (String fonte){
            this.fonte = fonte;
            return this;
        }
        public Builder gabinete (String gabinete){
            this.gabinete = gabinete;
            return this;
        }
        public Computador build(){
            return new Computador(this);
        }
    }

    @Override
    public String toString() {
        return "Computador{" +
                "placaMae='" + placaMae + '\'' +
                ", memoriaRAM='" + memoriaRAM + '\'' +
                ", cooler='" + cooler + '\'' +
                ", processador='" + processador + '\'' +
                ", placaDeVideo='" + placaDeVideo + '\'' +
                ", unidadeDeArmazenamento='" + unidadeDeArmazenamento + '\'' +
                ", fonte='" + fonte + '\'' +
                ", gabinete='" + gabinete + '\'' +
                '}';
    }
}

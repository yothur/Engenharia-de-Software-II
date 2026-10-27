package padroes_de_projeto.criacionais.padrao_prototype;

import java.util.List;

public class Carro implements Cloneable{

    private String modelo;
    private String cor;
    private String motor;
    private List<String> acessorios;
    private boolean automatico;
    private Categoria categoria;

    public Carro copiar() {
        Carro carro = new Carro();
        carro.modelo = this.modelo;
        carro.cor = this.cor;
        carro.acessorios = this.acessorios;
        carro.automatico = automatico;
        Categoria categoria = new Categoria();
        categoria.setNome(this.categoria.getNome());
        categoria.setNivel(this.categoria.getNivel());

        carro.categoria = categoria;

        return carro;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        try {
            return (Carro) super.clone();
        }catch (CloneNotSupportedException ex ){
            throw new AssertionError();
        }
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public List<String> getAcessorios() {
        return acessorios;
    }

    public void setAcessorios(List<String> acessorios) {
        this.acessorios = acessorios;
    }

    public boolean isAutomatico() {
        return automatico;
    }

    public void setAutomatico(boolean automatico) {
        this.automatico = automatico;
    }

    public String getMotor() {
        return motor;
    }

    public void setMotor(String motor) {
        this.motor = motor;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Carro{" +
                "modelo='" + modelo + '\'' +
                ", cor='" + cor + '\'' +
                ", motor='" + motor + '\'' +
                ", acessorios=" + acessorios +
                ", automatico=" + automatico +
                ", categoria=" + categoria +
                '}';
    }

}

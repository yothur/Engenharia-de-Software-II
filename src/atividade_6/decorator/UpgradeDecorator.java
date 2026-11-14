package atividade_6.decorator;

public abstract class UpgradeDecorator implements Arma{
    protected Arma arma;

    public UpgradeDecorator(Arma arma){
        this.arma = arma;
    }
    public String getTipo(){
        return arma.getTipo();
    }
}

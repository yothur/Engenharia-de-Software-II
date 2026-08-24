package atividade_2.core;

public class Calculadora implements ICalculadora{

    @Override
    public double somar(double a, double b) {
        return a + b;
    }

    @Override
    public double subtrair(double a, double b) {
        return a - b;
    }

    @Override
    public double multiplicar(double a, double b) {
        return a * b;
    }

    @Override
    public double dividir(double a, double b) {
        if (b != 0){
            return a / b;
        }
        return 0;
    }

    @Override
    public double elevacao(double a, double b) {
        return Math.pow(a, b);
    }
}

package atividade_2.core;

public class Main {
    public static void main(String[] args) {


        Calculadora calculadora = new Calculadora();


        System.out.println(calculadora.elevacao(3, 4));
        System.out.println( calculadora.dividir(3, 0));
        System.out.println( calculadora.multiplicar(3, 5));
        System.out.println( calculadora.dividir(3, 2));

    }
}

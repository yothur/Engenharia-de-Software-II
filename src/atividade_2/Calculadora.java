package atividade_2;

import javax.swing.*;

public class Calculadora {
    public static void main(String[] args) {
        calculadora();
    }

    public static void calculadora(){
        while (true){
            String op = JOptionPane.showInputDialog("1-SOMAR\n2-SUBTRAIR\n3-MULTIPLICAR\n4-DIVIDIR\n9-SAIR\n");
            if (op.equals("9")){
                break;
            }
            if (!op.equals("1") && !op.equals("2") && !op.equals("3") && !op.equals("4")){
                JOptionPane.showMessageDialog(null, "Opção Inválida");
                continue;
            }

            double num1 = Double.parseDouble(JOptionPane.showInputDialog("Digite o Primeiro valor:"));
            double num2 = Double.parseDouble(JOptionPane.showInputDialog("Digite o Segundo valor:"));

            switch (op){
                case "1" -> JOptionPane.showMessageDialog(null, "Resultado: " + (num1 + num2));
                case "2" -> JOptionPane.showMessageDialog(null, "Resultado: " + (num1 - num2));
                case "3" -> JOptionPane.showMessageDialog(null, "Resultado: " + (num1 * num2));
                case "4" -> {
                    if (num2 == 0){
                        JOptionPane.showMessageDialog(null, "Divisão por 0!");
                    }else{
                        JOptionPane.showMessageDialog(null, "Resultado: " + (num1  / num2));
                    }
                }
            }
        }
    }
}

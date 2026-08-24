package atividade_2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;



public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Questão 1

        List<Integer> numeros = new ArrayList<>();

        for (int i = 0; i < 8; i++) {
            System.out.printf("\nDigite o %d° valor: ", i+1);
            numeros.add(sc.nextInt());
        }
        List<Integer> novosNumeros = new ArrayList<>();
        novosNumeros.add(numeros.getFirst());

        for (int i = 1; i < numeros.size(); i++) {
            if (numeros.get(i) != numeros.get(i-1)){
                novosNumeros.add(numeros.get(i));
            }
        }

        System.out.println(novosNumeros);

        // Questão 2

        List<Integer> numeros2 = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            System.out.printf("\nDigite o %d° valor: ", i+1);
            numeros2.add(sc.nextInt());
        }

        System.out.println("Digite a quantidade de rotações: ");
        int rot = sc.nextInt() % numeros2.size();

        for (int i = 0; i < rot; i++) {
            int aux = numeros2.removeLast();
            numeros2.addFirst(aux);
        }

        System.out.println(numeros2);

        // Questão 3

        int[] bubbleSort = new int[]{10,9,4,3,2,6,7};

        int aux;

        for (int i = 0; i < bubbleSort.length; i++) {
            for (int j = 0; j < bubbleSort.length; j++) {
                aux = bubbleSort[j];
                bubbleSort[j] = bubbleSort[i];
                bubbleSort[i] = aux;

            }
        }

        for (int i = 0; i < bubbleSort.length; i++) {
            System.out.printf("%d, ", bubbleSort[i]);
        }


    }
}


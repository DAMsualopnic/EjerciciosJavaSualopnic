package org.example;

/*
Escribe unha aplicación que solicite o tamaño dun array enteiro
e o encha con valores ficticios.

Imprime o contido do vector nunha liña,
separando os elementos cun espazo.
Non se pode colocar un espazo despois do último elemento.
 */

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner in = new Scanner(System.in);

        System.out.println("Cuántos valores desea?");
        int num = in.nextInt();

        int[] numeros = new int[num];

        for (int i=0; i < numeros.length; i++){
            numeros[i]=(int) (Math.random()*10);
        }

        for (int i =0; i <numeros.length; i++){
            System.out.print(numeros[i]);
            if (i < numeros.length-1){
                System.out.print("-");
            }
        }
    }
}

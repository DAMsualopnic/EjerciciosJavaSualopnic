package org.example;


import java.util.Scanner;

public class Main {
    static void main() {
        Scanner in = new Scanner(System.in);

        System.out.println("Cantas veces queres que tire o dado? ");
        int lonxitude = in.nextInt(); // A lonxitude de array para gardar ese número de tiradas

        int[] tiradasDado = new int[lonxitude];
        //Recorro o array gardando en cada casilla un numero entre 1 y 6.
        for (int i=0; i<tiradasDado.length; i++){
            tiradasDado[i] = (int)(Math.random()*6+1);
        }

        System.out.println("Números xerados: ");

        for (int i=0; i<tiradasDado.length; i++){
            System.out.print(tiradasDado[i]);
            if (i < tiradasDado.length-1)
                System.out.print(" - ");
        }
    }
}

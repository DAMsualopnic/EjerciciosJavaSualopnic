package org.example;


import java.util.Arrays;

public class Main {

    private static void encher(int[] vector){
        for (int i=0; i < vector.length; i++){
            vector[i]=i;
        }
    }


    private static void barallar(int[] vector){
        int destino, temporal;
        for (int i=0; i < vector.length; i++){
            destino= (int)(Math.random()*vector.length);
            temporal=vector[destino];
            vector[destino]=vector[i];
            vector[i]=temporal;
        }
    }


    private static int contarDescolocados(int[] vector){
        int contador=0;
        for (int i=0; i < vector.length; i++) {
            if (vector[i] != i)
                contador++;
        }
        return contador;
    }

    public static void main(String[] args){
        final int MAX = 10;
        int[] vector = new int[10];

        encher(vector);

        System.out.println("Vector orixinal: "+ Arrays.toString(vector));

        barallar(vector);

        int descolocados=contarDescolocados(vector);

        System.out.println("Vector descolocado: "+Arrays.toString(vector));
        System.out.println("Valores descolocados: "+descolocados);
    }
}

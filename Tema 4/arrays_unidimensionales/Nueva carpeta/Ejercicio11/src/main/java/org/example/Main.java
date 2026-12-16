package org.example;

/*
11) Nun evento deportivo, hai dúas quendas de oito corredores cada unha. Cada vez
que un corredor chega á liña de meta, rexístrase o seu número de dorsal.
a. Simula a serie imprimindo na pantalla os dorsais dos corredores segundo a
súa orde de chegada.
b. Unha vez completadas as dúas series, o obxectivo é obter a lista dos oito
corredores que correrán na final.
c. Crear dous vectores de valores double e éncheas con valores constantes
que representen tempos de dúas carreiras. A partir destes vectores, escribe
un algoritmo que seleccione os oito mellores tempos para correr na final.



En los arrays guardamos los dorsales.
 */
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        final int MAX = 8;
        int[] serie1 = new int[MAX]; // corredores con dorsales 1-8
        int[] serie2 = new int[MAX]; // corredores con dorsales 9-16
        int[] serieFinal = new int[MAX];


        xerarSerie(serie1,1,8);
        xerarSerie(serie2,9,16);
        xerarFinal(serie1,serie2,serieFinal);

        System.out.println("Resultados primeira serie: "+Arrays.toString(serie1));
        System.out.println("Resultados segunda serie: "+Arrays.toString(serie2));
        System.out.println("Pasan á final: "+Arrays.toString(serieFinal));



    }


    private static void xerarSerie(int[] serie, int min, int max){
        boolean[] repetido = new boolean[max + 1];
        for (int i=0; i < serie.length; i++){
            do {
                // Para xerar valores nun rango uso a expresion
                // Math.random() * (Max-Min+1)+Min;
                serie[i] = (int) (Math.random()*(max-min+1)+min);
            } while (repetido[serie[i]]);
            repetido[serie[i]] = true; // Se activa para que non se volva a xerar
        }
    }

    private static void xerarFinal(int[]serie1, int[]serie2, int[]serieFinal){
        int pos = 0;
        for (int i=0; i < serieFinal.length/2; i++){
            serieFinal[pos++] = serie1[i];
            serieFinal[pos++] = serie2[i];

        }
    }
}

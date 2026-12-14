package org.example;


public class Main {
    public static void main(String[] args) {
        int[] notas = new int[30];

        encherArray(notas);

        System.out.println("A media é: "+mediaNotas(notas));
        System.out.println("A mellor nota é: "+mellorNota(notas));
        System.out.println("A peor nota é: "+peorNota(notas));
        System.out.println("A nota máis frecuente é: "+notaMaisFrecuente(notas));
    }



    public static void encherArray(int[] notas){
        for (int i=0; i < notas.length;i++){
            notas[i] = (int) (Math.random()*10+1);
            System.out.print(notas[i]+" ");
        }
    }

    public static double mediaNotas(int[] notas){
        double media;
        int suma=0;
        for (int i =0; i < notas.length;i++){
            suma +=notas[i];
        }
        media = (double) suma/notas.length;
        return media;
    }

    public static int mellorNota(int[] notas){
        int notaMaxima =0;
        for (int i =0; i < notas.length;i++){
            if (notas[i]> notaMaxima){
                notaMaxima =notas[i];
            }
        }
        return notaMaxima;
    }

    public static int peorNota(int[] notas) {
        int notaMinima = 10;
        for (int i = 0; i < notas.length; i++) {
            if (notas[i]<notaMinima){
                notaMinima=notas[i];
            }
        }
        return notaMinima;
    }

    public static int notaMaisFrecuente(int[] notas){
        int [] frecuencias = new int[10];
        for (int nota : notas){
            frecuencias[nota - 1]++;
        }
        int maxFrecuencia = 0;
        int notaMaisFrecuente = 0;

        for (int i = 0; i < frecuencias.length; i++) {
            if (frecuencias[i] > maxFrecuencia){
                maxFrecuencia = frecuencias[i];
                notaMaisFrecuente = i + 1;
            }
        }
        return notaMaisFrecuente;
    }
}

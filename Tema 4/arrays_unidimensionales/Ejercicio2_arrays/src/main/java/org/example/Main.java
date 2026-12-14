package org.example;



public class Main {
    static void main() {
        final int MAX=5;
        int[] numeros = new int[MAX];
        int suma=0;
        double media;

        for (int i=0; i < numeros.length; i++){
            numeros[i] = (int) (Math.random()*10+1);
            suma += numeros[i];
            System.out.print(numeros[i]+" ");
        }

        media = (double)suma/numeros.length;
        System.out.println("\nMedia: "+media);
        for (int i=0; i < numeros.length; i++){
            if (numeros[i] > media){
                System.out.println(i+ ": "+numeros[i]);
            }
        }
    }
}

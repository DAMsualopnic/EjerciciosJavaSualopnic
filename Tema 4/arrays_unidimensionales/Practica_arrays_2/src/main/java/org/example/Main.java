package org.example;

/*
Crea un array de 10 números enteros y rellénalo
con valores aleatorios comprendidos entre 1 y 50, ambos incluidos.
Una vez rellenado, muestra todos sus elementos por pantalla.
 */

public class Main {
    static void main() {

        int[] numeros = new int[10];

        for (int i=0; i < numeros.length; i++){
            numeros[i]=(int)(Math.random()*50)+1;
        }

        for (int i=0; i < numeros.length; i++){
            System.out.print(numeros[i]+" ");
        }
    }
}

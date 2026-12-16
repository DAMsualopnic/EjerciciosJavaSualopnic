package org.example;


import java.util.Scanner;
import java.util.SortedMap;

public class Main {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Teclée un número binario: ");
        int binario = in.nextInt();

        while (!comprobarBinario(binario)){
            System.out.println("Error");
            System.out.print("Teclée un número binario: ");
            binario = in.nextInt();
        }

        if (comprobarBinario(binario)){
            System.out.println(convertirBinario(binario));
        }

    }

    public static boolean comprobarBinario(int binario){
        boolean eBinario = true;
        int dec;

        while (binario > 0 && eBinario){
            dec = binario%10;
            if (dec !=0 && dec !=1){
                eBinario=false;
            }
            binario /=10;
        }
        return eBinario;
    }

    public static int convertirBinario(int binario){
        int dec,exponente=0, numero =0;


        while (binario > 0){
            dec = binario%10;
            numero+=dec* (int) Math.pow(2,exponente);
            binario /=10;
            exponente++;
        }
        return numero;
    }
}

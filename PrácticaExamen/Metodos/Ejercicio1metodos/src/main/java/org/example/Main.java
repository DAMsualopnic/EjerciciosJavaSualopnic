package org.example;

import javax.swing.plaf.PanelUI;
import java.util.Scanner;


public class Main {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Teclée número binario: ");
        int binario = in.nextInt();

        while (!comprobarBinario(binario)){
            System.out.println("Número no válido teclée otro: ");
            binario = in.nextInt();
        }
        System.out.println(pasarBinario(binario));


    }

    public static int pasarBinario(int binario){
        int digito;
        int numero=0,exponente=0;
        while (binario > 0){
            digito = binario%10;
            numero += digito * (int)Math.pow(2,exponente);

            binario/=10;
            exponente++;
        }
        return numero;
    }

    public static boolean comprobarBinario(int binario){
        boolean eBinario = true;
        int digito;

        while (binario > 0 && eBinario){
            digito = binario%10;

            if (digito != 0 && digito != 1){
                eBinario = false;
            }
            binario /=10;

        }
        return eBinario;
    }
}

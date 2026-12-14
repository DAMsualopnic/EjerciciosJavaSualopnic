package org.example;


public class Main {
    static void main() {

    }

    public static double[] calcularFrecuencia(String texto){
        double[] probabilidade= new double[26];
        int[] conta = new int[26];
        int contadorLetras = 0;

        texto = texto.toLowerCase();

        for (int i=0; i < texto.length(); i++){
            if (Character.isLetter(texto.charAt(i))){
                conta[texto.charAt(i)-'a']++;
                contadorLetras++;
            }
        }

        for (int i = 0; i < probabilidade.length; i++){
            probabilidade[i]= conta.length
        }
    }
}

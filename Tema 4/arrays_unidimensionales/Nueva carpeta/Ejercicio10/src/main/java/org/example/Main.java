package org.example;

/*
10) Axuda a un xogador de dados a decidir cal dos dous seguintes eventos é máis
probable:
a. Tira un dado cinco veces seguidas e obtén cinco números iguais.
b. Lanza dous dados á vez e obtén dous catros.
 */
public class Main {

    public static void main(String[] args) {

        final int REPETICIONES = 10_000_000;

        Dado dado1 = new Dado();
        Dado dado2 = new Dado();

        int contadorA = 0, contadorB = 0;

        for (int i = 0; i < REPETICIONES; i++) {

            if (sucesoA(dado1)) {
                contadorA++;
            }

            if (sucesoB(dado1, dado2)) {
                contadorB++;
            }
        }

        System.out.println("Suceso A: " + contadorA);
        System.out.println("Suceso B: " + contadorB);

        if (contadorA > contadorB) {
            System.out.println("El suceso A es más probable");
        } else if (contadorB > contadorA) {
            System.out.println("El suceso B es más probable");
        } else {
            System.out.println("Ambos sucesos han ocurrido las mismas veces");
        }
    }

    public static boolean sucesoA(Dado dado) {

        dado.lanzar();
        int primero = dado.getValor();

        for (int i = 1; i < 5; i++) {
            dado.lanzar();

            if (dado.getValor() != primero) {
                return false;
            }
        }

        return true;
    }

    public static boolean sucesoB(Dado dado1, Dado dado2) {

        dado1.lanzar();
        dado2.lanzar();

        return dado1.getValor() == 4 &&
                dado2.getValor() == 4;
    }
}

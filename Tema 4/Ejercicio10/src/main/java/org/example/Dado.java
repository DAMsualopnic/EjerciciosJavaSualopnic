package org.example;

import java.util.Random;

public class Dado {

    private int valor;
    private Random r = new Random();

    public Dado() {
        valor = 0;
    }

    public void lanzar() {
        valor = r.nextInt(6) + 1;
    }

    public int getValor() {
        return valor;
    }
}

package com.example;

public class Main {
    public static void main(String[] args) {

        /*
        Rectangulo rect1 = new Rectangulo(1915,300,"rojo");
        rect1.draw(0,0);

        Rectangulo rect2 = new Rectangulo(1915,500,"amarillo");
        rect2.draw(0,300);

        Rectangulo rect3 = new Rectangulo(1915,300,"rojo");
        rect3.draw(0,800);
         */



        Cuadrado cuad1 = new Cuadrado(638,"gris");
        cuad1.draw(638,300);

        Rectangulo rec2 = new Rectangulo(120,220,"verde");
        rec2.draw(1050,50);

        Cuadrado cuad2 = new Cuadrado(120,"azul");
        cuad2.draw(1050,450);

        Triangulo tri1 = new Triangulo(300,750,"rojo");
        tri1.draw(960,0);

        Rectangulo rec1 = new Rectangulo(120,180,"azul");
        rec1.draw(750,758);
    }


    Vagon myVagon1 = new Vagon(/* PesoSenCarga*/1300, /*PesoMaximo*/,3000
    )

}


package org.example;


import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.println("Diga tres lados:");
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();

        while (!comprobarTriangulo(a,b,c)){
            System.out.println("Estos lados no forman un triángulo");
            System.out.println("Diga tres lados:");
            a = in.nextInt();
            b = in.nextInt();
            c = in.nextInt();
        }

        if (eEquilatero(a,b,c)) {
            System.out.println("Es equilátero");
        } else
            if (eIsosceles(a,b,c)){
                System.out.println("Es Isósceles");
            } else
                if (eEscaleno(a,b,c)){
                    System.out.println("Es Escaleno");
                }


    }

    public static boolean comprobarTriangulo(int a, int b, int c){
        boolean eTriangulo;
        if (a+b>c && a+c>b && b+c>a){
            eTriangulo = true;
        } else eTriangulo = false;

        return eTriangulo;
    }

    public static boolean eEquilatero(int a, int b, int c){
        return (a==b & a==c);
    }

    public static boolean eIsosceles(int a, int b, int c){
        return (a==b || a==c || b==c);
    }

    public static boolean eEscaleno(int a, int b, int c){
        return (a != b & a !=c & b != c);
    }

}

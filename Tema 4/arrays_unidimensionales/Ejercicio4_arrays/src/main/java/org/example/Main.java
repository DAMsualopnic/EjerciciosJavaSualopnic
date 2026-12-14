package org.example;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Persoa[] persoas = new Persoa[100];

        pedirPersoas(persoas);

        mostrarPersoas(persoas);

    }


    private static void pedirPersoas(Persoa[] arrayPersoas){
        Scanner in = new Scanner(System.in);
        System.out.println("Datos");
        System.out.println("-------");
        System.out.println("Nome (ENTER para rematar): ");
        String nome = in.nextLine();

        int contaPersoas = 0;

        while (!nome.equals("")){
            System.out.print("Apelidos: ");
            String apelidos = in.nextLine();
            in.nextLine(); //Limpar o buffer do teclado
            System.out.println("DNI: ");
            String dni = in.nextLine();
            in.nextLine();
            arrayPersoas[contaPersoas] = new Persoa(nome, apelidos, dni);
            contaPersoas++;

            System.out.print("Nome (ENTER para rematar): ");
            nome = in.nextLine();
        }
        System.out.println("\n\nForon introducidos "+contaPersoas+" persoas.");
    }


    private static void mostrarPersoas(Persoa[] arrayPersoas){
        System.out.println("Datos das persoas introducidas:");
        System.out.println("-------------------------------");
        for (int i = 0; i < arrayPersoas.length; i++){
            if (arrayPersoas[i] != null){
                System.out.println(arrayPersoas[i]);

                /*Se non se fixo o override de toString() sería:
                  arrayPersoas[i].mostrarDatos()*/
            }
        }
    }
}

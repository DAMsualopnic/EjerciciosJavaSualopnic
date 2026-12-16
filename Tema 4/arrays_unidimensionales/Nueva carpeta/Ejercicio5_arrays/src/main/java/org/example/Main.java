package org.example;


import java.util.Scanner;

public class Main {
    static void main() {
        Grupo grupo = new Grupo("1º DAM V");

        Scanner in =new Scanner(System.in);

        int opcion = mostrarMenu();

        while (opcion !=4){
            switch (opcion){
                case 1->{
                    //Lóxica para matricular alumnado
                    System.out.println("\n\nNome do/a alumno/a:");
                    String nome = in.nextLine();
                    System.out.print("ID do/a alumno/a");
                    int id = in.nextInt();
                    in.nextLine(); //Limpar o buffer do teclado
                    Alumnado alumno = new Alumnado(id,nome);
                    grupo.matricular(alumno);
                }
                case 2 ->{
                    //Lóxica para eliminar alumnado
                    System.out.println("\n\nID do/a alumno/a a eliminar:");
                    int idEliminar = in.nextInt();
                    grupo.eliminar(idEliminar);
                }
                case 3->{
                    //Lóxica para listar alumnado
                    grupo.listarAlumnado();
                }
                case 4 ->{
                    //Saír
                }
                default -> System.out.println("Opción non válida");
            }
            opcion = mostrarMenu();
        }

    }



    private static int mostrarMenu(){
        Scanner in = new Scanner(System.in);
        System.out.println("\n\nXestión de grupos do alumnado");
        System.out.println("************************");
        System.out.println("1. Matricular alumno");
        System.out.println("2. Eliminar alumno");
        System.out.println("3. Listar alumnado");
        System.out.println("4. Saír");
        System.out.println("Seleccione una opcion: ");
        int opcion = in.nextInt();

        return opcion;
    }
}

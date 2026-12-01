package org.example;


public class Main {
    static void main() {
    }


    /**
     * Comprobar se é vogal
     * @param letra
     * @return
     */
    public boolean eVogal(char letra){
        boolean resultado;

        if (letra == 'a'|| letra =='A'||
                letra =='e'|| letra =='E'||
                letra =='i'|| letra =='I'||
                letra =='o'|| letra =='O'||
                letra =='u'|| letra =='U'){
            resultado = true;
        }else
            resultado = false;

        return resultado;
    }


    public boolean eConsoante(char letra){
        boolean resultado;

        if (letra >='A' && letra <='Z' ||
                letra >='a' && letra <='z' && (letra == 'a'|| letra =='A'||
                letra =='e'|| letra =='E'||
                letra =='i'|| letra =='I'||
                letra =='o'|| letra =='O'||
                letra =='u'|| letra =='U')){
            resultado = true;
        }else
            resultado = false;
        return resultado;
    }

    public boolean eNumero(char letra){
        boolean resultado;

        if (letra >=0 && letra <=9){
            resultado = true;
        } else
            resultado = false;

        return resultado;
    }

    public static boolean esSimbolo(char letra) {
        return !((letra >= 'a' && letra <= 'z') ||
                (letra >= 'A' && letra <= 'Z') ||
                (letra >= '0' && letra <= '9') ||
                letra == ' ');
    }
}

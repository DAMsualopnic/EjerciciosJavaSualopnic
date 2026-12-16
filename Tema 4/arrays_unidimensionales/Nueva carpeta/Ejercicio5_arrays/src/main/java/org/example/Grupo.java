package org.example;

public class Grupo {
    private String nomeGrupo;
    private Alumnado [] arrayAlumnado = new  Alumnado[30];


    public Grupo(String nomeGrupo) {
        this.nomeGrupo=nomeGrupo;
    }


    public String getNomeGrupo(){
        return nomeGrupo;
    }

    public void setNomeGrupo(String nomeGrupo){
        this.nomeGrupo=nomeGrupo;
    }

    public void matricular(Alumnado alumno){
        boolean matriculado=false;
        for (int i=0; i < arrayAlumnado.length && !matriculado; i++){
            if (arrayAlumnado[i] == null){
                arrayAlumnado[i] = alumno;
                System.out.println("Alumno/a "+ alumno.getNome() +" matriculado/a no grupo "+nomeGrupo);
                matriculado=true;
            }
        }
        if (!matriculado)
            System.out.println("\n\nNon se pode matricular o/a alumno/a " + alumno.getNome() +": grupo "+nomeGrupo);
    }

    public boolean estaMatriculado(int idAlumnado){
        //Lóxica para comprobar se o alumnado está matriculado
        boolean matriculado = false;
        for (int i = 0; i < arrayAlumnado.length; i++){
            if (arrayAlumnado[i] != null && arrayAlumnado[i].getId() == idAlumnado){
                matriculado=true;
            }
        }
        return matriculado;
    }

    public void eliminar(int idAlumnado){
        if (!estaMatriculado(idAlumnado)){
            System.out.println("\n\nNon se pode eliminar o/a alumno/a con ID "+ idAlumnado
                    + ": non está matriculado/a no grupo");
        } else
            for (int i = 0; i < arrayAlumnado.length; i++){
                if (arrayAlumnado[i] != null && arrayAlumnado[i].getId() == idAlumnado){
                    System.out.println("\n\nAlumno/a "+arrayAlumnado[i].getNome()+ " eliminado/a do grupo "+nomeGrupo);
                    arrayAlumnado[i]=null;
                }
            }
    }


    public void listarAlumnado(){
        System.out.println("\n\nAlumnado do grupo "+ nomeGrupo + ":");
        for (int i = 0; i< arrayAlumnado.length;i++){
            if (arrayAlumnado[i] != null){
                System.out.println("ID: " + arrayAlumnado[i].getId() +
                        ", Nome: " +arrayAlumnado[i].getNome()) ;
            }
        }
    }
}

package org.example;

public class Persoa {

    //Constantes

    /**
     * Sexo por defecto
     */
    private final static char SEXO_DEF ='H';


    /**
     * Peso de las personas por debajo, peso ideal y por encima.
     */
    public static final int INFRAPESO = -1;
    public static final int PESO_IDEAL = 0;
    public static final int SUPRAPESO = 1;


    //Atributos
    /**
     * Nome da persoa
     */
    private String nome;

    /**
     * Idade da persoa
     */
    private int idade;

    /**
     * Sexo da persoa, H home M muller
     */
    private char sexo;

    /**
     * DNI da persoa
     */
    private String dni;

    /**
     * Peso da persoa
     */
    private double peso;

    /**
     * Altura da persoa
     */
    private double altura;


    /**
     * Constructor por defecto
     */
    public Persoa(){
        this.nome="";
        this.idade=0;
        this.sexo= SEXO_DEF;
        this.peso=0;
        this.altura=0;
        xerarDni();
    }

    public Persoa(String nome,int idade,char sexo){
        this(nome,idade,sexo,0,0);
    }
    public Persoa(String nome,int idade)


    public void setNome(String nome){
        this.nome = nome;
    }
    public String getNome(String nome){
        return this.nome;
    }

    public int




}

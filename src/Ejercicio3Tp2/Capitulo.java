package Ejercicio3Tp2;

import java.util.Scanner;
public class Capitulo {
    private String titulo;
    private String descripcion;
    private boolean flag;
    private byte calificacion;

    public Capitulo (String titulo, String descripcion){
        this.titulo = titulo;
        this.descripcion = descripcion;
        flag = false;
        calificacion = -1;
    }
    public Capitulo (){
        this("TituloX","NULL");
    }
    public boolean getFlag(){
        return this.flag;
    }
    public void setCalificacion(byte calificacion) {
        this.calificacion = calificacion;
    }
    public byte getCalificacion(){
        return calificacion;
    }
}

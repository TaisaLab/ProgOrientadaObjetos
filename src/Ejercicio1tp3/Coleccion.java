package Ejercicio1tp3;

import java.util.HashSet;

public class Coleccion<T> {

    protected HashSet<T> elemento;

    public Coleccion() {
        elemento = new HashSet<>();
    }

    public void add (T elemento){
        this.elemento.add(elemento);
    }

    public void eliminarElemento(T elemento) {
        this.elemento.remove(elemento);
    }

    public boolean contieneElemento(T elemento) {
        return this.elemento.contains(elemento);
    }

    public void mostrarElementos() {
        System.out.println("Elementos de la colección:");
        System.out.println(elemento);
    }

    public int size(){
        return elemento.size();
    }
    public void vaciar() {
        elemento.clear();
    }

}

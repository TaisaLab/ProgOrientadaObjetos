package Ejercicio1tp3;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class ColeccionControlada<T> extends Coleccion<T> {

    List<String> lectura;
    List<String> escritura;

    public ColeccionControlada() {
        super();
        lectura = new ArrayList<>();
        escritura = new ArrayList<>();
    }

    public void add(T elemento) {
        super.add(elemento);
        LocalDateTime fechaHoraActual = LocalDateTime.now();
        escritura.add("ESCRITURA ECHA EL" + fechaHoraActual);
    }

    public void eliminarElemento(T elemento) {
        super.eliminarElemento(elemento);
        LocalDateTime fechaHoraActual = LocalDateTime.now();
        escritura.add("ESCRITURA ECHA EL" + fechaHoraActual);
    }

    public boolean contieneElemento(T elemento) {
        LocalDateTime fechaHoraActual = LocalDateTime.now();
        lectura.add("LECTURA ECHA EL" + fechaHoraActual);
        return super.contieneElemento(elemento);
    }

    public void mostrarElementos() {
        LocalDateTime fechaHoraActual = LocalDateTime.now();
        lectura.add("LECTURA ECHA EL" + fechaHoraActual);
        super.mostrarElementos();
    }
    public int size(){
        LocalDateTime fechaHoraActual = LocalDateTime.now();
        lectura.add("LECTURA ECHA EL" + fechaHoraActual);
        return super.size();
    }

    public void vaciar() {
        super.vaciar();
        LocalDateTime fechaHoraActual = LocalDateTime.now();
        escritura.add("ESCRITURA ECHA EL" + fechaHoraActual);
    }

    public void cantidadLecturas (){
        System.out.println(" Cantidad de lecturas =" + lectura.size());
        for (int i=0;i< lectura.size(); i++)
            System.out.println(lectura.get(i));
    }

    public void cantidadEscrituras (){
        System.out.println(" Cantidad de escrituras =" + escritura.size());
        for (int i=0;i< escritura.size(); i++)
            System.out.println(escritura.get(i));
    }
}


package Ejercicio4Tp4;

import java.util.ArrayList;
import java.util.List;

public class Trabajo {
    protected String nombre;
    protected List<String> temas;
    protected String id_asignado;


    public Trabajo(String nombre) {
        this.nombre = nombre;
        this.temas = new ArrayList<>();
        this.id_asignado = "-1";
    }

/////////////////////////////////////////////////////////
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getId_asignado() {
        return id_asignado;
    }

    public void setId_asignado(String id_asignado) {
        this.id_asignado = id_asignado;
    }

    public void addTema(String tema){
        temas.add(tema);
    }
///////////////////////////////////////////////////////////////

    public boolean estaAsignado(){
        return !id_asignado.equals("-1");
    }

    public boolean comparteTema(String tema){
        return temas.contains(tema);
    }

    public boolean esApto(List<String> list){
        if (!temas.isEmpty() && !list.isEmpty()) {
            for (String i : list) {
                if (!comparteTema(i))
                    return false;
            }
            return true;
        } else return false;
    }





}

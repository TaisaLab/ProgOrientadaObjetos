package Ejercicio6Tp4;

import java.util.ArrayList;
import java.util.List;

public class Alumno {

    private String nombre;
    private List<String> cualidades;
    private List<Alumno> familiares;


    public Alumno(String nombre) {
        this.nombre = nombre;
        this.cualidades = new ArrayList<>();
        this.familiares = new ArrayList<>();
    }

/////////////////////////////////////////////////////////

    public List<String> getCualidades() {
        return new ArrayList<>(cualidades);
    }
    public List<Alumno> getFamiliares() {
        return new ArrayList<>(familiares);
    }


    public String getNombre() {
        return nombre;
    }

    public boolean equals(Object obj) {
        if(obj instanceof Alumno){
            return this.nombre.equalsIgnoreCase(((Alumno) obj).nombre) && familiares.equals(((Alumno) obj).getFamiliares());
        }
        return false;
    }
}

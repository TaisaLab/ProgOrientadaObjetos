package Ejercicio6Tp4;

import java.util.ArrayList;
import java.util.List;

public class Casa {

    protected String nombre;
    protected List<String> cualidades_necesarias;
    protected List<Alumno> alumnos;

    public Casa(String nombre, byte capacidad) {
        this.nombre = nombre;
        this.cualidades_necesarias = new ArrayList<>();
        this.alumnos = new ArrayList<>(capacidad);
    }

    public boolean esApto(Alumno a){
        List cualidades = a.getCualidades();
        if (cualidades.size()==cualidades_necesarias.size()){
            for (String s: cualidades_necesarias){
                if (!cualidades.contains(s)){
                    return false;
                }
            }
            return true;
        } else return false;
    }

    public boolean contieneAlumno(Alumno alumno){
        if (!alumnos.isEmpty()){
            for(Alumno a:alumnos){
                if(a.equals(alumno)){
                    return true;
                }
            }

        }
        return false;
    }

    public void addAlumno(Alumno alumno){
        alumnos.add(alumno);
    }



}

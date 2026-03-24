package Ejercicio6Tp4;

import java.util.ArrayList;
import java.util.List;

public class Seleccionador {

    private List<Casa> casas;
    private List<Alumno> alumnos_oficiales;


    public Seleccionador(List<Casa> casas, List<Alumno> alumnos_oficiales) {
        this.casas = new ArrayList<>();
        this.alumnos_oficiales = new ArrayList<>();
    }

    ///////////////////////////////////////////////////////

    public boolean tieneCasa(Alumno alumno){
        return alumnos_oficiales.contains(alumno);
    }
    public void addAlumnoOficial(Alumno alumno){
        if (!alumnos_oficiales.contains(alumno)) {
            alumnos_oficiales.add(alumno);
        }
    }
    public Casa seleccionar(Alumno alumno){
        if(!casas.isEmpty()){
            for(Casa casa:casas){
                if(casa.esApto(alumno)){
                    addAlumnoOficial(alumno);
                    casa.addAlumno(alumno);
                    return casa;
                }
            }
        }
        return null;
    }





}

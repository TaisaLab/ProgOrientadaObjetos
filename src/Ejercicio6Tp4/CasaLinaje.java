package Ejercicio6Tp4;

import java.util.List;

public class CasaLinaje extends Casa{
    public CasaLinaje(String nombre, byte capacidad) {
        super(nombre, capacidad);
    }

    @Override
    public boolean esApto(Alumno alumno) {
        if (super.esApto(alumno)){
            List<Alumno> familia = alumno.getFamiliares();
            for(Alumno a:familia){
                if (alumnos.contains(a)){
                    return true;
                }
            }
        }
        return false;
    }
}


package Ejercicio6Tp4;

import java.util.List;

public class CasaEnemistada extends Casa{

    private List<Casa> enemigos;
    public CasaEnemistada(String nombre, byte capacidad) {
        super(nombre, capacidad);
    }


    @Override
    public boolean esApto(Alumno alumno) {
        if (super.esApto(alumno)){
            for(Casa c:enemigos){
                if(c.esApto(alumno)){
                    return false;
                }
            }
            return true;
        }
        return false;
    }














}

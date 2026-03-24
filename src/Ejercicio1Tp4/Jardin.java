package Ejercicio1Tp4;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Jardin {
    private List<Planta> plantas;
    private static byte cant_plantas;

    public Jardin (){
        List<Planta> plantas = new ArrayList<>();
        cant_plantas = 0;
    }

    public void agregarPlanta(String nombre, String nombre2, String pais_origen){
        LocalDate j = LocalDate.now();
        cant_plantas++;
        Planta i = new Planta(nombre,nombre2,pais_origen, j,cant_plantas);
        plantas.add(i);
    }

    public static byte getCant_plantas() {
        return cant_plantas;
    }
}

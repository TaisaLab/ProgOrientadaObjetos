package Ejercicio3Tp4;

import java.util.ArrayList;

public class Cosecha {

    private String nombre;
    protected ArrayList<String> minerales;

    public Cosecha(String nombre){
        this.nombre = nombre;
        ArrayList minerales = new ArrayList<String>();
    }

    public void addMineral(String min){
        minerales.add(min);
    }

    public boolean contieneMineral(String min){
        return minerales.contains(min);
    }

   public boolean puedePlantarse(Lote lote) {
       for (String mineral : this.minerales) {
           if (!lote.contieneMineral(mineral)) {
               return false;
           }
       }
       return true;
   }
}

package Ejercicio3Tp4;

public class Pastura extends Cosecha {

    public Pastura(String nombre){
        super(nombre);
    }

    public boolean puedePlantarse(Lote lote) {
        for (String mineral : this.minerales) {
            if (!lote.contieneMineral(mineral)) {
                return false;
            }
        }
     return lote.getHectareas()<50;
    }







}

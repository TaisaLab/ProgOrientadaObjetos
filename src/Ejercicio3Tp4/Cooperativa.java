package Ejercicio3Tp4;

import java.util.ArrayList;
import java.util.List;

public class Cooperativa {

    private List<Lote> lotes;
    private List<String> minerales;
    private List<Cosecha> cosechas;

    public Cooperativa(){
        this.lotes = new ArrayList<Lote>();
        this.minerales = new ArrayList<String>();
        this.cosechas = new ArrayList<Cosecha>();
    }

    /////////////////////////////////////////////////////////////


    public void addLote(String id_lote, short hectareas){
        Lote L = new Lote(id_lote, hectareas);
        lotes.add(L);
    }
    public void addMineral(String min){
        minerales.add(min);
    }
    public void addCosechas(String nombre){
        Cosecha C = new Cosecha(nombre);
        cosechas.add(C);
    }


    public ArrayList sePuedePlantar(String id_lote){ //devuelve las posiciones de las cosechas que se pueden cultivar en un lote
        int i = getPosicionLote(id_lote);
        ArrayList K = new ArrayList<Integer>();
        if (i != -1){
            for (int j = 0; i<cosechas.size(); i++){
                if (cosechas.get(j).puedePlantarse(lotes.get(i))){
                    K.add(j);
                }
            }
        }
        return K;
    }

    public boolean isEspecial(String id_lote) { //devuelve si un lote es especial
        int i = getPosicionLote(id_lote);
        if (i != -1) {
            for (String mineral : this.minerales) {
                if (lotes.get(i).contieneMineral(mineral)) {
                    return true;
                }
            }
        }
        return false;
    }
    public int getPosicionLote(String id_lote) { //devuelve la posicion de un lote en una lista segun su ID
        if (lotes.isEmpty()) {
            return -1;
        }
        for (int i = 0; i < lotes.size(); i++) {
            if (lotes.get(i).getId_lote().equals(id_lote))
                return i;
        }
        return -1;
    }



}

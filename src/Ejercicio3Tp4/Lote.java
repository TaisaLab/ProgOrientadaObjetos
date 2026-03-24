package Ejercicio3Tp4;

import java.util.ArrayList;
import java.util.List;

public class Lote {
    private String id_lote;
    private List<String> minerales;
    private short hectareas;

    public Lote(String id_lote, short hectareas){
        this.id_lote = id_lote;
        List<String>minerales = new ArrayList<String>();
        this.hectareas = hectareas;
    }


    //////////////////////////////////////////////////////////
    public int getTamañanoLista(){
        return minerales.size();
    }

    public boolean contieneMineral(String min){
        return minerales.contains(min);
    }

    public int getHectareas(){
        return hectareas;
    }

    public String getId_lote() {
        return id_lote;
    }
}

package Ejercicio3Tp2;

import java.util.ArrayList;
import java.util.List;

public class Temporada {
    private String titulo;
    private List<Capitulo> capitulos;
    private byte cantidad; //cantidad capitulos

    public Temporada(byte cantidad, String titulo) {
        this.titulo = titulo;
        capitulos = new ArrayList<>();
        this.cantidad = cantidad;
        for (byte i = 0; i < cantidad; i++){
            capitulos.add(new Capitulo("capitulo " + (i + 1), "NULL"));
        }
    }
    
    public void modificarCalificacion(byte calificacion,byte num_ep){
        capitulos.get(num_ep).setCalificacion(calificacion);
    }

    public byte sumarCantidadVista(){ //cantidad de episodios vistos en una temporada
        byte j = 0;
        for (byte i=1; i<=this.cantidad;i++){
            if (capitulos.get(i).getFlag())
                    j++;
        }
        return j;
    }
    public int sumarCalificaciones(){
        int j = 0;
        for (byte i=1; i<=this.cantidad;i++){
            if (!(capitulos.get(i).getCalificacion()==-1))
                j = j + capitulos.get(i).getCalificacion();
        }
        return j;
    }

    public boolean vioTodo (){ //recorre una temporada, si hay por lo menos 1 capitulo sin ver, retorna false.
        boolean i = true;
        byte j = 1;
        while (i && j<=cantidad){
           if (!(capitulos.get(j).getFlag())){
                i = false;
            } else j++;
        }
        return i;
    }
    public byte getCantidad() {
        return cantidad;
    }
}


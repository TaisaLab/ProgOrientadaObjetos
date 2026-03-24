package Ejercicio7Tp4;

import java.util.ArrayList;
import java.util.List;

public class Jugador {

    private String nombre;
    private List<Carta> cartas_ganadas;
    private List<Carta> cartas_en_mano;


    public Jugador(String nombre) {
        this.nombre = nombre;
        this.cartas_ganadas = new ArrayList<>();
    }

    /////////////////////////////////////////////////////////////////

    public String getNombre() {
        return nombre;
    }

    public List<Carta> getCartasGanadas(){
        return new ArrayList<>(cartas_ganadas);
    }
    public void addCartaGanadas(Carta carta){
        cartas_ganadas.add(carta);
    }
    public void addCartaMano(Carta carta){
        cartas_en_mano.add(carta);
    }

    public List<Carta> getCartas_en_mano() {
        return new ArrayList<>(cartas_en_mano);
    }

    /////////////////////////////////////////////////////////////////

    public int getSumaCartas(){
        int j=cartas_ganadas.get(1).getSumaPuntos();
        int i=cartas_ganadas.get(2).getSumaPuntos();
        if (j>=i){
            return  j;
        }else return i;
    }
}

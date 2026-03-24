package Ejercicio7Tp4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class JuegoDeCartas {

    private Stack<Carta> mazo;
    private List<Jugador> jugadores;


    public JuegoDeCartas() {
        this.mazo = new Stack<>();
        this.jugadores = new ArrayList<>();
    }

    ///////////////////////////////////////////////////////////
    public void addJugador(String nombre){
        Jugador j = new Jugador(nombre);
        jugadores.add(j);
    }

    public void addCartas(byte cant_valores, byte cant_palos){
        if (!mazo.isEmpty()){
            mazo.clear();
        }
        List<Carta> l = new ArrayList<>();
        Carta c = new Carta((byte) 0,(byte) 0);
        for(byte i = 1; i<=cant_palos; i++){
            for (byte j = 1; j<=cant_valores; j++){
                c = new Carta(j,i);
                l.add(c);
            }
        }
        Collections.shuffle(l);
        for(Carta C:l){
            mazo.push(c);
        }
    }

    public void ronda(List<Jugador> jugadorex){
        
    }

    public void iniciarJuego(){
        if(!jugadores.isEmpty()){
            while (!mazo.isEmpty() && mazo.size()>=jugadores.size()*2){







            }

        }
        else {
            System.out.println("No se puede iniciar el juego");
            System.out.println(jugadores.isEmpty());
            System.out.println(mazo.isEmpty());
        }
    }



}

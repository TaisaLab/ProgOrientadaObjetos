package Ejercicio3Tp3;

public class Puerta {

    private boolean puerta_abierta;

    ///////////////////////////////////////////
    public Puerta(){
        this(false);
    }
    public Puerta(boolean puerta_abierta){
        this.puerta_abierta = puerta_abierta;
    }
    ////////////////////////////////////////////

    public boolean getPuertaAbierta(){
        return puerta_abierta;
    }

    public void abrirPuerta(){
        puerta_abierta = true;
    }
    public void cerrarPuerta(){
        puerta_abierta = false;
    }
}

package Ejercicio3Tp3;

public class Ventana {

    private boolean ventana_abierta;

///////////////////////////////////////////
    public Ventana(boolean ventana_abierta){
        this.ventana_abierta = ventana_abierta;
    }
    public Ventana(){
        this(false);
    }
///////////////////////////////////////////

    public boolean getVentanaAbierta(){
        return ventana_abierta;
    }
    public void abrirVentana(){
        ventana_abierta = true;
    }
    public void cerrarVentana(){
        ventana_abierta = false;
    }

}

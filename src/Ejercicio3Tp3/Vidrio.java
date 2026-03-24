package Ejercicio3Tp3;

public class Vidrio {

    private boolean vidrio_roto;

    ///////////////////////////////////////////////////
    public Vidrio(){
        vidrio_roto = false;
    }

    ///////////////////////////////////////////////////
    public boolean getVidrioRoto (){
        return vidrio_roto;
    }
    public void romperVidrio(){
        vidrio_roto = true;
    }
    public void repararVidrio(){
        vidrio_roto = false;
    }
}

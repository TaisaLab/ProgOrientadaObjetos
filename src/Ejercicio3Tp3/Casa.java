package Ejercicio3Tp3;

public class Casa {
    private Ventana ventana;
    private Vidrio vidrio;
    private Puerta puerta;
    private Alarma alarma;

 ///////////////////CONSTRUCTOR/////////////////////////////

    public Casa (boolean ventana,boolean puerta){
        this.ventana = new  Ventana(ventana);
        this.vidrio  = new Vidrio();
        this.puerta  = new Puerta(puerta);
        this.alarma = new Alarma();
    }

//////////////////////////////////////////////////////////////

    /////////////interaciones con alarma//////////////////////////////////////
        public void comprobarCasa(){
            if (alarma.comprobar(ventana.getVentanaAbierta(),puerta.getPuertaAbierta(),vidrio.getVidrioRoto())){
                alarma.encenderSeñal();
            } else {
                System.out.println("Sin actividad");
            }
        }
        public void apagarAlarma(){
            if (alarma.getSonar()) {
                alarma.apagarSeñal();
            } else {
                System.out.println("La alarma no esta encendida");
            }
        }
    ////////////interacciones con ventana//////////////////////////////////////
        public boolean getVentana(){
            return ventana.getVentanaAbierta();
        }
        public void abrirVentanaCasa(){
            ventana.abrirVentana();
        }
        public void cerrarVentanaCasa(){
            ventana.cerrarVentana();
        }
    ///////////interacciones con puerta//////////////////////////////////////////
        public boolean getPuerta(){
            return puerta.getPuertaAbierta() ;
        }
        public void abrirPuertaCasa(){
            puerta.abrirPuerta();
        }
        public void cerrarPuertaCasa(){
            puerta.cerrarPuerta();
        }

        /////////interacciones con vidrio //////////////////////////////////////
        public boolean getVidrioCasa(){
            return vidrio.getVidrioRoto();
        }
        public void romperVidrioCasa(){
            vidrio.romperVidrio();
        }
        public void repararVidrioCasa(){
            vidrio.repararVidrio();
        }
}

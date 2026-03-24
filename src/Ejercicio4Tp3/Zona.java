package Ejercicio4Tp3;

import Ejercicio3Tp3.*;
public class Zona {
    private Ventana ventana;
    private Puerta puerta;
    private Vidrio vidrio;
    private Sensor sensor;
    private String nombre_sensor;
    private byte id_zona;

//////////////////////////////////////////////////

    public Zona(boolean ventana,boolean puerta,byte id_zona, String nombre_sensor){
            this.ventana = new  Ventana(ventana);
            this.vidrio  = new Vidrio();
            this.puerta  = new Puerta(puerta);
            this.sensor = new Sensor();
            this.id_zona = id_zona;
            this.nombre_sensor = nombre_sensor;
    }

    public void setNombreSensor(String nombre_sensor) {
        this.nombre_sensor = nombre_sensor;
    }
    public String getNombreSensor() {
        return nombre_sensor;
    }

    public byte getId_zona(){
        return id_zona;
    }

    ////////////interacciones con ventana//////////////////////////////////////
    public boolean getVentanaZona(){
        return ventana.getVentanaAbierta();
    }
    public void abrirVentanaZona(){
        ventana.abrirVentana();
    }
    public void cerrarVentanaZona(){
        ventana.cerrarVentana();
    }
    ///////////interacciones con puerta//////////////////////////////////////////
    public boolean getPuertaZona(){
        return puerta.getPuertaAbierta() ;
    }
    public void abrirPuertaZona(){
        puerta.abrirPuerta();
    }
    public void cerrarPuertaZona(){
        puerta.cerrarPuerta();
    }
    ///////////interacciones con sensor//////////////////////////////////////////
    public boolean getSensorZona(){
        return sensor.getSensor();
    }
    public void activarSensorZona (){
        sensor.activarSensor();
    }
    public void desactivarSensorZona(){
        sensor.desactivarSensor();
    }
    /////////interacciones con vidrio //////////////////////////////////////
    public boolean getVidrioZona(){
        return vidrio.getVidrioRoto();
    }
    public void romperVidrioZona(){
        vidrio.romperVidrio();
    }
    public void repararVidrioZona(){
        vidrio.repararVidrio();
    }


}

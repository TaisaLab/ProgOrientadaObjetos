package Ejercicio4Tp3;

public class Sensor {

    private boolean sensor_activado;

    //////////////////////////////////////////////////
    public Sensor(){
        sensor_activado = false;
    }
    //////////////////////////////////////////////////

    public boolean getSensor(){
        return sensor_activado;
    }
    public void activarSensor(){
        sensor_activado = true;
    }
    public void desactivarSensor(){
        sensor_activado = false;
    }






}

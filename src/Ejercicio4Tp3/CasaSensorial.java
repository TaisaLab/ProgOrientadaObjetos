package Ejercicio4Tp3;

import java.util.ArrayList;
import java.util.List;

public class CasaSensorial {
    private List<Zona> zona;
    private AlarmaSensorial alarma;
    private byte cant_zona;

    ///////////////////CONSTRUCTOR/////////////////////////////

    public CasaSensorial(byte cant_Zonas) {
        ArrayList<Zona> zona = new ArrayList<>();
        for (byte i = 0; i <= cant_Zonas; i++) {
            zona.add(new Zona(false, false, i, "zona" + i));
        }
        AlarmaSensorial alarma = new AlarmaSensorial();
        this.cant_zona = cant_Zonas;
    }

//////////////////////////////////////////////////////////////


    /////////////interaciones con alarma_sensorial //////////////////////////////////////
    public void comprobarCasaSensorial() {
        for (byte i = 0; i <= cant_zona; i++) {
            boolean comprobarVentana = alarma.comprobarAlarmaSensorial(zona.get(i).getVentanaZona(), zona.get(i).getSensorZona());
            boolean comprobarPuerta = alarma.comprobarAlarmaSensorial(zona.get(i).getPuertaZona(), zona.get(i).getSensorZona());
            boolean comprobarVidrio = alarma.comprobarAlarmaSensorial(zona.get(i).getVidrioZona(), zona.get(i).getSensorZona());
            boolean comprobarSensor = alarma.comprobarAlarmaSensorial(zona.get(i).getSensorZona(), zona.get(i).getSensorZona());
            if (comprobarSensor && comprobarPuerta && comprobarVidrio && comprobarSensor) {
                alarma.encenderAlarmaSensorial(zona.get(i).getNombreSensor(), zona.get(i).getId_zona());
            }
        }
    }

    public void apagarAlarma(byte id_zona) {
        alarma.apagarAlarmaSensorial();
        for (byte i = 0; i <= cant_zona; i++) {
            zona.get(i).desactivarSensorZona();
        }
    }


    ////////////interacciones con ventana//////////////////////////////////////
    public boolean getVentanaCasaSensorial(byte i){
        return zona.get(i).getVentanaZona();
    }
    public void abrirVentanaCasa(byte i){
        zona.get(i).abrirVentanaZona();
    }
    public void cerrarVentanaCasa(byte i){
        zona.get(i).cerrarVentanaZona();
    }

    ///////////interacciones con puerta//////////////////////////////////////////
    public boolean getPuerta(byte i){
        return zona.get(i).getPuertaZona();
    }
    public void abrirPuertaCasa(byte i){
        zona.get(i).abrirPuertaZona();
    }
    public void cerrarPuertaCasa(byte i){
       zona.get(i).cerrarPuertaZona();
    }
    ///////////interacciones con sensor//////////////////////////////////////////
    public boolean getSensorCasa(byte i){
        return zona.get(i).getSensorZona();
    }
    public void activarSensorCasa (byte i){
        zona.get(i).activarSensorZona();
    }
    public void desactivarSensorCasa(byte i){
        zona.get(i).desactivarSensorZona();
    }



}
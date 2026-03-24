package Ejercicio4Tp3;

import Ejercicio3Tp3.*;

public class AlarmaSensorial extends Alarma{

    /////////////////CONCSTRUCTOR/////////////////////////
    public AlarmaSensorial (){
        super();
    }
/////////////////SETTERS//////////////////////////

    public boolean comprobarAlarmaSensorial(boolean parte_de_casa, boolean sensor ){
        return (parte_de_casa && sensor) ? true : false;
    }
//////////////////FUNCIONES////////////////////////

    public void encenderAlarmaSensorial(String nombre_sensor, byte id_zona) {
        sonar = true;
        System.out.println("EL SENSOR" + nombre_sensor + "DETECTO MOVIMIENTO SOSPECHOSO EN LA ZONA" + id_zona + ", LLAMANDO A LAS AUTORIDADES");
    }
    public void apagarAlarmaSensorial() {
        sonar = false;
        System.out.println("ALARMA DESACTIVADA");
    }
}

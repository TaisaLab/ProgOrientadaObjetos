package Ejercicio3Tp3;
public class Alarma  {
    protected boolean sonar;

/////////////////CONCSTRUCTOR/////////////////////////
    public Alarma (){
        sonar = false;
    }
/////////////////SETTERS//////////////////////////

    public boolean getSonar(){
        return sonar;
    }
    public boolean comprobar(boolean ventana, boolean puerta,boolean vidrio){
        return (ventana || puerta || vidrio) ? true : false;
    }
    public void encenderSeñal() {
        sonar = true;
        System.out.println("INTRUSO DETECTADO, LLAMANDO A LAS AUTORIDADES");
    }
    public void apagarSeñal() {
        sonar = false;
        System.out.println("ALARMA DESACTIVADA");
    }

//////////////////FUNCIONES////////////////////////


}

package Ejercicio2Tp4;

public class Calculadora_Medidas {
    private final static double constante_longitud = 2.54;
    private final static double constante_volumen = 3.78541 ;
    private final static double constante_masa =0.453592;

    public Calculadora_Medidas(){}

    public double consversionCmIn (double i){
        return i/constante_longitud;
    }
    public double consversionInCm (double i) {
        return i*constante_longitud;
    }
    public double consversionKgLb (double i){
        return i/constante_masa;
    }
    public double consversionLbKg (double i){
        return i*constante_masa;
    }
    public double consversionLitGal (double i){
        return i/constante_volumen;
    }
    public double consversionGalLit (double i){
        return i*constante_volumen;
    }

}

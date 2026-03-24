package Ejercicio6Tp3.ProductosCongelados;

import Ejercicio6Tp3.ProductoFrio;

import java.time.LocalDate;

public class CongeladoAgua extends ProductoFrio{

    private byte info_agua; //información de la salinidad del agua con que se realizó la congelación en gramos de sal por litro de agua

    public CongeladoAgua(String nombre, LocalDate fecha_vencimiento, byte numero_lote, LocalDate fecha_envasado, String granja_origen, String codigo, byte temp_adecuada, byte info_agua) {
        super(nombre, fecha_vencimiento, numero_lote, fecha_envasado, granja_origen, codigo, temp_adecuada);
        this.info_agua = info_agua;
    }

    ////////////////////getters and setters//////////////////////////
    public byte getInfo_agua() {
        return info_agua;
    }
    public void setInfo_agua(byte info_agua) {
        this.info_agua = info_agua;
    }

    ///////////////////////usages///////////////////////


    public String etiqueta() {
        return super.etiqueta() + "gramos de sal por litro de agua:" + info_agua;
    }
}

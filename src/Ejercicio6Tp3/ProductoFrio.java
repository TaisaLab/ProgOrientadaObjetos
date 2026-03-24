package Ejercicio6Tp3;

import java.time.LocalDate;

public class ProductoFrio extends ProductoFresco{

    private String codigo;
    private byte temp_adecuada;

    public ProductoFrio (String nombre, LocalDate fecha_vencimiento, byte numero_lote, LocalDate fecha_envasado, String granja_origen,String codigo, byte temp_adecuada){
        super(nombre, fecha_vencimiento, numero_lote, fecha_envasado, granja_origen);
        this.codigo = codigo;
        this.temp_adecuada = temp_adecuada;
    }

    //////////////////////////////Getters and setters/////////////////////////////
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public byte getTemp_adecuada() {
        return temp_adecuada;
    }

    public void setTemp_adecuada(byte temp_adecuada) {
        this.temp_adecuada = temp_adecuada;
    }

    ///////////////////////usages///////////////////////////////
    public String etiqueta() {
        return super.etiqueta() + "| Codigo:" + codigo + "| Temperatura adecuada:" +temp_adecuada;
    }
}

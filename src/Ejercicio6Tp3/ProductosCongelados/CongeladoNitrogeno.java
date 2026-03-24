package Ejercicio6Tp3.ProductosCongelados;

import Ejercicio6Tp3.ProductoFrio;

import java.time.LocalDate;

public class CongeladoNitrogeno extends ProductoFrio {

    private String info_metodo;
    private byte tiempo_nitrogeno;

    public CongeladoNitrogeno(String nombre, LocalDate fecha_vencimiento, byte numero_lote, LocalDate fecha_envasado, String granja_origen, String codigo, byte temp_adecuada,
                              String info_metodo, byte tiempo_nitrogeno) {
        super(nombre, fecha_vencimiento, numero_lote, fecha_envasado, granja_origen, codigo, temp_adecuada);
        this.info_metodo = info_metodo;
        this.tiempo_nitrogeno = tiempo_nitrogeno;
    }

    ///////////////////////getters and setters//////////////////////

    public String getInfo_metodo() {
        return info_metodo;
    }

    public void setInfo_metodo(String info_metodo) {
        this.info_metodo = info_metodo;
    }

    public byte getTiempo_nitrogeno() {
        return tiempo_nitrogeno;
    }

    public void setTiempo_nitrogeno(byte tiempo_nitrogeno) {
        this.tiempo_nitrogeno = tiempo_nitrogeno;
    }

    ////////////usages////////////////

    public String etiqueta() {
        return super.etiqueta() + "Metodo:" + info_metodo + "| Tiempo expuesto al nitrogeno:"+ tiempo_nitrogeno;
    }
}

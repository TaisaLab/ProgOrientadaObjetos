package Ejercicio1Tp4;

import java.time.LocalDate;

public class Planta {

    private String nombre_comun;
    private String nombre_cientifico;
    private String pais_origen;
    private LocalDate fecha_de_compra;
    private byte identificador;

    public Planta (String nombre_comun, String nombre_cientifico, String pais_origen, LocalDate fecha_de_compra, byte identificador){
        this.nombre_cientifico = nombre_cientifico;
        this.nombre_comun = nombre_comun;
        this.pais_origen = pais_origen;
        this.fecha_de_compra = fecha_de_compra;
        this.identificador = identificador;
    }

    //////////////////////getters and setters/////////////////////////

    public String getPais_origen() {
        return pais_origen;
    }
    public void setPais_origen(String pais_origen) {
        this.pais_origen = pais_origen;
    }
    public LocalDate getFecha_de_compra() {
        return fecha_de_compra;
    }
    public void setFecha_de_compra(LocalDate fecha_de_compra) {
        this.fecha_de_compra = fecha_de_compra;
    }
    public byte getIdentificador() {
        return identificador;
    }
    public void setIdentificador(byte identificador) {
        this.identificador = identificador;
    }
    public String getNombre_comun() {
        return nombre_comun;
    }
    public void setNombre_comun(String nombre_comun) {
        this.nombre_comun = nombre_comun;
    }
    public String getNombre_cientifico() {
        return nombre_cientifico;
    }
    public void setNombre_cientifico(String nombre_cientifico) {
        this.nombre_cientifico = nombre_cientifico;
    }

    ///////////////////usages/////////////////



}

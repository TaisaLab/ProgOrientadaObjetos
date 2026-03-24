package Ejercicio6Tp3;

import java.time.LocalDate;

public class ProductoFresco{
    private String nombre;
    private LocalDate fecha_vencimiento;
    private  byte numero_lote;
    private LocalDate fecha_envasado;
    private String granja_origen;

    public ProductoFresco(String nombre, LocalDate fecha_vencimiento, byte numero_lote, LocalDate fecha_envasado, String granja_origen){
        this.nombre = nombre;
        this.fecha_vencimiento = fecha_vencimiento;
        this.numero_lote = numero_lote;
        this.fecha_envasado = fecha_envasado;
        this.granja_origen = granja_origen;
    }

    //////////////////////////////////getters and setters///////////////////////////////////////////
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFecha_vencimiento() {
        return fecha_vencimiento;
    }

    public void setFecha_vencimiento(LocalDate fecha_vencimiento) {
        this.fecha_vencimiento = fecha_vencimiento;
    }

    public byte getNumero_lote() {
        return numero_lote;
    }
    public LocalDate getFecha_envasado() {
        return fecha_envasado;
    }
    public void setFecha_envasado(LocalDate fecha_envasado) {
        this.fecha_envasado = fecha_envasado;
    }
    public String getGranja_origen() {
        return granja_origen;
    }
    public void setGranja_origen(String granja_origen) {
        this.granja_origen = granja_origen;
    }

    public void setNumero_lote(byte numero_lote) {
        this.numero_lote = numero_lote;
    }

    //////////////////////////usages/////////////////////

    public String etiqueta(){
        return "Nombre:" + nombre + "| fecha de vencimiento: " + fecha_vencimiento + "| Numero de lote:" + numero_lote + "| Fecha de envasado:" + fecha_envasado + "| Granja de origen:"+ granja_origen;
    }

}

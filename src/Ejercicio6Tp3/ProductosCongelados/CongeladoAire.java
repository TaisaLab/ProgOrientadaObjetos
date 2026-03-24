package Ejercicio6Tp3.ProductosCongelados;

import Ejercicio6Tp3.ProductoFrio;

import java.time.LocalDate;

public class CongeladoAire extends ProductoFrio {
    private byte porcentaje_nitrogeno;
    private byte porcentaje_oxigeno;
    private byte porcentaje_carbono;
    private byte porcentaje_agua;

    public CongeladoAire(String nombre, LocalDate fecha_vencimiento, byte numero_lote, LocalDate fecha_envasado, String granja_origen, String codigo, byte temp_adecuada,
                         byte porcentaje_nitrogeno,byte porcentaje_oxigeno, byte porcentaje_carbono, byte porcentaje_agua){
        super(nombre, fecha_vencimiento, numero_lote, fecha_envasado, granja_origen, codigo, temp_adecuada);
        this.porcentaje_nitrogeno = porcentaje_nitrogeno;
        this.porcentaje_agua = porcentaje_agua;
        this.porcentaje_carbono = porcentaje_carbono;
        this.porcentaje_oxigeno = porcentaje_oxigeno;

    }

    ////////////////////getters and setters////////////////////////
    public byte getPorcentaje_nitrogeno() {
        return porcentaje_nitrogeno;
    }

    public void setPorcentaje_nitrogeno(byte porcentaje_nitrogeno) {
        this.porcentaje_nitrogeno = porcentaje_nitrogeno;
    }

    public byte getPorcentaje_oxigeno() {
        return porcentaje_oxigeno;
    }

    public void setPorcentaje_oxigeno(byte porcentaje_oxigeno) {
        this.porcentaje_oxigeno = porcentaje_oxigeno;
    }

    public byte getPorcentaje_carbono() {
        return porcentaje_carbono;
    }

    public void setPorcentaje_carbono(byte porcentaje_carbono) {
        this.porcentaje_carbono = porcentaje_carbono;
    }

    public byte getPorcentaje_agua() {
        return porcentaje_agua;
    }

    public void setPorcentaje_agua(byte porcentaje_agua) {
        this.porcentaje_agua = porcentaje_agua;
    }


 //////////////usages//////////////////


    public String etiqueta() {
        return super.etiqueta() + "Porcentajes:"+ "%" + porcentaje_nitrogeno + "Nitrogeno " +"%"+ porcentaje_agua + "Agua "
                + "%" + porcentaje_carbono + "Carbono " + "%" + porcentaje_oxigeno + "Oxigeno";
    }
}

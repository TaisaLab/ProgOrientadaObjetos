package Ejercicio5Tp3;

import java.util.ArrayList;
import java.util.List;

public class EmpleadoComision extends Empleado{
    private List<Integer> venta;
    private byte porcentaje;


    public EmpleadoComision(String nombre, double salario){
        super(nombre, salario);
        venta = new ArrayList<Integer>();
        porcentaje = 1;
    }
    public EmpleadoComision(String nombre, double salario, byte porcentaje){
        super(nombre,salario);
        venta = new ArrayList<Integer>();
        this.porcentaje = porcentaje;
    }

    //////////////////////////Getters and setters//////////////////////////////
    public void addVenta(int i){
        venta.add(i);
    }

    public int getCantidadVentas() {
        int suma = 0;
        int i = 0;
        for (int elemento : venta) {
            suma += elemento;
        }
        return suma;
    }
    public byte getPorcentaje() {
        return porcentaje;
    }
    public void setPorcentaje(byte porcentaje) {
        this.porcentaje = porcentaje;
    }

    public double getSalario (){
        double i = porcentaje/100;
        i = getCantidadVentas() * i;
        return salario + i;
    }

}

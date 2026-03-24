package Ejercicio5Tp3;

public class Empleado{

    private String nombre;
    protected double salario;


///////////////////////////Constructors//////////////////////////////////////
    public Empleado (String nombre, double salario){
        this.nombre = nombre;
        this.salario = salario;
    }

/////////////////////////////Getters and setters ////////////////////////////////////

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

}

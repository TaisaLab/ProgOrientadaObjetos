package Ejercicio5Tp3;

public class EmpleadoHorasExtra extends Empleado{

    private int horas_extras;

    public EmpleadoHorasExtra(String nombre, double salario){
        super(nombre, salario);
        horas_extras = 0;
    }
    public EmpleadoHorasExtra(String nombre, double salario, int horas_extras){
        super(nombre,salario);
        this.horas_extras = horas_extras;
    }

//////////////////////////Getters and setters//////////////////////////////
    public double getHorasExtras() {
        return horas_extras;
    }

    public void addHorasExtras(int horas_extras) {
        this.horas_extras = horas_extras;
    }

    public double getSalario(){
        return (salario + horas_extras);
    }


}

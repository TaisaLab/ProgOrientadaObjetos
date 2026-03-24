package Ejercicio1TP2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.Period;


public class Persona {
    private String nombre;
    private String apellido;
    private int edad;
    private String fechaNacimiento;
    private String dni;
    private Boolean sexo;
    private double peso;
    private double altura;


   ///////////////constructor 1
    public Persona(String dni) {
        nombre = "N";
        apellido = "N";
        sexo = false;
        peso = 1;
        altura = 1;
        fechaNacimiento = "01/01/2000";
        edad = 25;
        this.dni = dni;
    }
    //////////////constructor 2
    public Persona(String dni,String nombre,String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
        sexo = false;
        peso = 1;
        altura = 1;
        fechaNacimiento = "01/01/2000";
        edad = 25;
        this.dni = dni;
    }
    //////////////constructor 3
    public Persona(String dni,String nombre,String apellido,String fechaNacimientoStr, double peso, double altura) {
        this.nombre = nombre;
        this.apellido = apellido;
        sexo = false;
        this.peso = peso;
        this.altura = altura;
        fechaNacimiento = fechaNacimientoStr;
        LocalDate fechaNac = LocalDate.parse(fechaNacimientoStr, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        LocalDate fechaActual = LocalDate.now();
        edad = Period.between(fechaNac, fechaActual).getYears();
        this.dni = dni;
    }

    /////setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
    public void setSexo(boolean sexo) {
        this.sexo = sexo;
    }
    public void setPeso(double peso) {
        this.peso = peso;
    }
    public void setAltura(double altura) {
        this.altura = altura;
    }

    /////getters
    public String getNombre() {
        return this.nombre;
    }
    public String getApellido() {
        return this.apellido;
    }
    public int getEdad() {
        return this.edad;
    }
    public String getFechaNacimiento() {
        return this.fechaNacimiento;
    }
    public String getDni() {
        return this.dni;
    }
    public boolean getSexo() {
        return this.sexo;
    }
    public double getPeso() {
        return this.peso;
    }
    public double getAltura() {
        return this.altura;
    }


    public void calcularIMC() {
            double i = this.peso / Math.pow(this.altura, 2);
            if (i>18.5 && i<25){
                System.out.println("Tu IMC es:" + i + "estas en forma.");
            }else{
                System.out.println("Tu IMC es:"+ i + "no estas en forma");
            }
    }
    public boolean cumpleAnios (){
        LocalDate fechaNac = LocalDate.parse(this.fechaNacimiento, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        LocalDate fechaActual = LocalDate.now();
        if (fechaNac.getMonth() == fechaActual.getMonth() && fechaNac.getDayOfMonth() == fechaActual.getDayOfMonth()) {
            return true;
        } else {
            return false;
        }
    }
    public void mayor(){
        String mensaje = (edad >= 18) ? "Es mayor de edad" : "Es menor de edad";
        System.out.println(mensaje);
    }
    public void vota(){
        String mensaje = (edad >= 16) ? "Puede votar" : "No puede votar";
        System.out.println(mensaje);
    }
    public void mostrarDatos (){
        System.out.println("Nombre y apellido: " + getNombre() + getApellido());
        System.out.println("Sexo:" + getSexo());
        System.out.println("Documento" + getDni());
        System.out.println("Fecha de nacimiento y edad" + getFechaNacimiento() + getEdad() + "años");
        System.out.println("Peso y altura" + getPeso() + "kg" + getAltura() + "cm");
    }

}

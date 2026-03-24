package Ejercicio2Tp2;

public class Electrodomesticos {

    public String nombre;
    public double precio;
    public String color;
    public double consumo;
    public double peso;

    ////////Constructores
    public Electrodomesticos(String nombre) {
        this.nombre = nombre;
        precio = 100;
        color = "gris plata";
        consumo = 10;
        peso = 2;
    }
    public Electrodomesticos(String nombre, String color, double precio, double consumo, double peso ) {
        this.nombre = nombre;
        this.precio = precio;
        this.color = color;
        this.consumo = consumo;
        this.peso = peso;
    }

    ////setters
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setPrecio(double precio){
        this.precio = precio;
    }
    public void setColor(String color){
        this.color = color;
    }
    public void  setConsumo(double consumo){
        this.consumo = consumo;
    }
    public void  setPeso (double peso){
        this.peso = peso;
    }

    ////getters
    public String getNombre(){
        return nombre;
    }
    public double getPrecio(){
        return precio;
    }
    public String getColor(){
        return color;
    }
    public double getConsumo(){
        return consumo;
    }
    public double getPeso (){
        return peso;
    }

    public boolean bajoConsumo(){
        return (this.consumo < 45) ? true: false;
    }
    public double balance (){
        return this.consumo/this.peso;
    }
    public void altaGama(){
        String mensaje = ((this.consumo/this.peso)> 3) ? "Es alta gama" : "No es alta gama";
        System.out.println(mensaje);
    }










}

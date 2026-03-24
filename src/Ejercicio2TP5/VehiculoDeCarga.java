package Ejercicio2TP5;

public class VehiculoDeCarga {


        private String id;
        private float capacidad_de_carga;
        private String tipo_de_carga;
        private float cantidad;

        public VehiculoDeCarga(String id, float capacidad_de_carga, String tipo_de_carga){
                this.id = id;
                this.capacidad_de_carga = capacidad_de_carga;
                this.tipo_de_carga = tipo_de_carga;
                this.cantidad = 0;
        }


    public String getId() {
        return id;
    }
    public float getCapacidad_de_carga() {
        return capacidad_de_carga;
    }
    public String getTipo_de_carga() {
        return tipo_de_carga;
    }

    public float getCantidad() {
        return cantidad;
    }

    public boolean estaCargado(){
        return cantidad!=0 ;
    }

    public boolean sePuedeCargar(VehiculoDeCarga i){
            return i.getCantidad()<=this.capacidad_de_carga - this.cantidad;
    }
    public void cargar(float cantidad){
            this.cantidad += cantidad;
    }
    public float descargar(){
            float i = cantidad;
            cantidad = 0;
            return i;
    }
}

package Ejercicio2TP5;

import java.util.ArrayList;
import java.util.List;

public class Puerto {

    private List<VehiculoDeCarga> barcos;
    private List<VehiculoDeCarga> camiones;

    public Puerto(){
        this.barcos = new ArrayList<>();
        this.camiones = new ArrayList<>();
    }

    public VehiculoDeCarga agregarBarco(String id, float capacidad_de_carga, String tipo_de_carga){
        if (capacidad_de_carga>0) {
            VehiculoDeCarga barco = new VehiculoDeCarga(id, capacidad_de_carga, tipo_de_carga);
            if (!camiones.isEmpty()) {
                for (VehiculoDeCarga c : camiones) {
                    if (c.getTipo_de_carga().equalsIgnoreCase(tipo_de_carga) && barco.sePuedeCargar(c)) {
                        barco.cargar(c.getCantidad());
                        c.descargar();
                        camiones.remove(c);
                    }
                }
                if (barco.getCantidad() != 0) {
                    return barco;
                }
            }
            if (!barcos.isEmpty()) {
                for(int i=0; i<barcos.size(); i++){
                    if(barcos.get(i).getCapacidad_de_carga() < barco.getCapacidad_de_carga()){
                        barcos.add(i,barco);
                    }
                }
            } else barcos.addLast(barco);
        }
        return null;
    }


    public VehiculoDeCarga agregarCamion(String id, float capacidad_de_carga, String tipo_de_carga){
        if (capacidad_de_carga>0) {
            VehiculoDeCarga camion = new VehiculoDeCarga(id, capacidad_de_carga, tipo_de_carga);
            if (!barcos.isEmpty()) {
                for (VehiculoDeCarga b : barcos) {
                    if (b.getTipo_de_carga().equalsIgnoreCase(tipo_de_carga) && b.sePuedeCargar(camion)) {
                        b.cargar(camion.descargar());
                        barcos.remove(b);
                    }
                }
                if (camion.getCantidad() == 0) {
                    return camion;
                }
            }
            camiones.addLast(camion);
        }
        return null;
    }










}

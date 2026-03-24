package Ejercicio3Tp2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Serie {

    private String titulo;
    private String descripcion;
    private String creador;
    private List<Temporada> temporada;
    private byte cantidadTem;
    
    public Serie (String titulo, String descripcion, String creador, byte cantidadTem, byte cantEpi){
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.creador = creador;
        this.cantidadTem = cantidadTem;
        temporada = new ArrayList<>();
        for (byte i = 0; i<= cantidadTem ; i++) {
            temporada.add(new Temporada(cantEpi,"temporada" + (i + 1)));
        }
    }
    public byte getCantidadTem() {
        return cantidadTem;
    }
    public void CalificarEpisodio(){
        System.out.println("Selecione temporada:");
        ////ingresa el valor:
        Scanner scanner = new Scanner(System.in);
        byte num_temporada = scanner.nextByte();
        while(!(num_temporada>0 && num_temporada<=getCantidadTem())){
            System.out.println("Ese valor no coincide con alguna de las temporadas, pruebe otra ves.");
            num_temporada = scanner.nextByte();
        }

        System.out.println("Seleccione el capitulo");
        byte num_ep = scanner.nextByte();
        while(!(num_ep>0 && num_ep<=temporada.get(num_temporada).getCantidad())){
            System.out.println("Ese valor no coincide con la cantidad de capitulos, pruebe otra ves.");
            num_ep = scanner.nextByte();
        }

        System.out.println("Cual es su calificacion? 0/1/2/3/4/5");
        byte calificacion = scanner.nextByte();
        while (!(calificacion >= 0 && calificacion <= 5)){
            System.out.println("Ese valor no coincide con las opciones, pruebe otra ves.");
            calificacion = scanner.nextByte();
        }

        temporada.get(num_temporada).modificarCalificacion(calificacion,num_ep);
    }
    public void cantidadEpisodiosVistos(){ ///Todos los episodios vistos de una temporada
        System.out.println("Selecione temporada:");
        ////ingresa el valor:
        Scanner scanner = new Scanner(System.in);
        byte num_temporada = scanner.nextByte();
        while(!(num_temporada>0 && num_temporada<=getCantidadTem())){
            System.out.println("Ese valor no coincide con alguna de las temporadas, pruebe otra ves.");
            num_temporada = scanner.nextByte();
        }
        byte cantidad = temporada.get(num_temporada).sumarCantidadVista();
        System.out.println("Se han visto" + cantidad + "episodios.");
    };
    public void TodosEpisodiosVistos(){ ///Todos los episodios vistos de una serie
        int cantidad_total = 0;
        int cantidad = 0;
        for(byte i=1; i<=cantidadTem; i++) {
            cantidad = temporada.get(i).sumarCantidadVista();
            cantidad_total = cantidad_total + cantidad;
        }
        System.out.println("Se han visto" + cantidad_total + "episodios.");
    }

    public float promedioCalificacionTemporada () { //promedio de calificaciones para una temporada
        System.out.println("Selecione temporada:");
        Scanner scanner = new Scanner(System.in);
        byte num_temporada = scanner.nextByte();
        return (temporada.get(num_temporada).sumarCalificaciones()==0 ? 0 : (float) temporada.get(num_temporada).sumarCalificaciones()/temporada.get(num_temporada).getCantidad());
    }

    public float promedioCalificacion () { //promedio de calificaciones para una serie
       float divisor = (temporada.getFirst().getCantidad())*cantidadTem;
       int suma = 0;
       for (int i=1; i < cantidadTem; i++){
               suma = suma + temporada.get(i).sumarCalificaciones();
       }
       return (suma==0 ? 0 : suma/divisor);
    }

    public boolean SerieTerminada (){ //recorre las temporadas, si hay 1 capitulo sin ver, retorna false.
        boolean termino = true;
        byte i = 1;
        while (termino && i<=cantidadTem){
            if (!(temporada.get(i).vioTodo())){
                termino = false;
            } else i++;
        }
        return termino;
    }
}


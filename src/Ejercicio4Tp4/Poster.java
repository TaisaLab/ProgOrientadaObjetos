package Ejercicio4Tp4;

import java.util.List;

public class Poster extends Trabajo {

    public Poster(String nombre) {
        super(nombre);
    }

    public boolean esApto(List<String> list){
        if (!temas.isEmpty() && !list.isEmpty()) {
            for (String i : list) {
                if (comparteTema(i))
                    return true;
            }
            return true;
        } else return false;
    }


}

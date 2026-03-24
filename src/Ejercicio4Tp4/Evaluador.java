package Ejercicio4Tp4;

import java.util.ArrayList;
import java.util.List;

public class Evaluador {

    private String id;
    private List<String> temas;

    public Evaluador(String id) {
        this.id = id;
        this.temas = new ArrayList<>();
    }

    /////////////////////////////////////
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void addTema(String tema){
        temas.add(tema);
    }

    public List<String> getTemas(){
        return new ArrayList<>(temas);
    }
}

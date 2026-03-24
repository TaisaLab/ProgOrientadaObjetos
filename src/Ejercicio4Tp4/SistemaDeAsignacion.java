package Ejercicio4Tp4;

import java.util.ArrayList;
import java.util.List;

public class SistemaDeAsignacion {

    private List<Evaluador> lista_evaluadores;
    private List<String> temas_expertos;
    private List<Trabajo> lista_trabajos;

    public SistemaDeAsignacion() {
        this.lista_evaluadores = new ArrayList<>();
        this.temas_expertos = new ArrayList<>();
        this.lista_trabajos = new ArrayList<>();
    }

///////////////////////////////////////////////
    public void addEvaluador(String nombre){
        Evaluador e = new Evaluador(nombre);
        lista_evaluadores.add(e);
    }
    public void addTema(String tema){
        temas_expertos.add(tema);
    }

    public void addTrabajo(String nombre){
        Trabajo t = new Trabajo(nombre);
        lista_trabajos.add(t);
    }
/////////////////////////////////////////////


    public int getPosicionTrabajo(String nombre){
        for(int i=0; i<lista_trabajos.size(); i++){
            if (lista_trabajos.get(i).getNombre().equals(nombre)){
                return i;
            }
        }
        return -1;
    }

    public int getPosicionEvaluador(String nombre){
        for(int i=0; i<lista_evaluadores.size(); i++){
            if (lista_evaluadores.get(i).getId().equals(nombre)){
                return i;
            }
        }
        return -1;
    }

    private void asignarTrabajo(String nombreTrabajo, String idEvaluador){
            if(!lista_evaluadores.isEmpty() && !lista_trabajos.isEmpty()){

                int i = getPosicionEvaluador(idEvaluador);
                int j = getPosicionTrabajo(nombreTrabajo);

                if (j!=-1 && i!=-1 && !lista_trabajos.get(j).estaAsignado()){

                     List<String> l = lista_evaluadores.get(i).getTemas();

                     if (lista_trabajos.get(i).esApto(l)){
                         lista_trabajos.get(i).setId_asignado(lista_evaluadores.get(j).getId());
                     }
                }
            } else System.out.println("No se puede asignar el trabajo");
    }

  /*  public List<int> trabajosAsignables(Evaluador e) {
        if (lista_evaluadores.contains(e) && !lista_trabajos.isEmpty()) {
            List l = new ArrayList<int>();
            for (int i = 0; i < lista_trabajos.size(); i++) {
                if (lista_trabajos.get(i).esApto(e.getTemas())) {
                    l.add(i);
                }
            }
            return l;
        }
        return null;
    }

   */

    public int cantTrabajosAsignados(Evaluador e){
        int i = 0;
        for(Trabajo t:lista_trabajos){
            if (t.estaAsignado() && t.getId_asignado() == e.getId()){
                i++;
            }
        }
        return i;
    }

    public boolean isExperto(Evaluador e){
        List<String> i = e.getTemas();
        if (i!=null && i.size() == temas_expertos.size()){
            for (String s:i){
                if (!temas_expertos.contains(s)){
                    return false;
                }
            }
            return true;
        } else return false;
    }
}

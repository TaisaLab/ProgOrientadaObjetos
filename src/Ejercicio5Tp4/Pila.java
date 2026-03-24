package Ejercicio5Tp4;

import java.util.ArrayList;
import java.util.List;

public class Pila {

    private List<Object> elementos;
    public Pila(){
        elementos = new ArrayList<Object>();
    }

    ///////////////////////////////////////////////////////////////////////

    public void push(Object elemento){
        elementos.addFirst(elemento);
    }
    public Object pop(){
        return elementos.removeFirst();
    }

    public Object top(){
        return elementos.getFirst();
    }

    public int size(){
        return elementos.size();
    }

    public Pila copy(){
        Pila P = new Pila();
        for (Object e:elementos){
            P.push(e);
        }
        return P;
    }

    public Pila reverse(){
        List L = new ArrayList<>(elementos);
        L.reversed();
        Pila p = new Pila();
        for (Object e:L){
            p.push(e);
        }
        return p;
    }


}

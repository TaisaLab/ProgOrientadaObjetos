package Ejercicio7Tp4;

public class Carta {

    private byte valor;
    private byte palo;

    public Carta(byte valor, byte palo) {
        this.valor = valor;
        this.palo = palo;
    }

    public byte getValor() {
        return valor;
    }

    public byte getPalo() {
        return palo;
    }

    public int getSumaPuntos(){
        return valor+palo;
    }


}

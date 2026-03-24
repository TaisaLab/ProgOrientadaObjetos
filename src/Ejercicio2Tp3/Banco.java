package Ejercicio2Tp3;

import java.util.List;
import java.util.Iterator;
import java.time.LocalDate;
public class Banco {

    private String nombre_banco;

    private List<Cliente> l_clientes;

    /////////////////////////////constructores/////////////////////////////////////////////////////////////////

    public Banco(String nombre_banco){
        this.nombre_banco = nombre_banco;
    }

    //////////////////////////////////////////////////////////////////////////////////////////////////////////
    private byte buscarCliente(String dni, String password) {
        Iterator<Cliente> it = l_clientes.iterator();
        byte posicion = 0;
        while (it.hasNext())
        {
            Cliente c = it.next();
            if (c.getDni().equals(dni) && c.getPassword().equals(password)) {
                break;
            }
            posicion++;
        }
        if (posicion >= l_clientes.size())
            return -1;
        else
            return posicion;
    }

    public void crearCuenta(String nombre, String apellido, String dni, LocalDate fecha_nacimiento, String password) {
        if (buscarCliente(dni, password) == -1)
            l_clientes.add(new Cliente(nombre, apellido, dni, fecha_nacimiento, password));
    }

    public void crearCuentaCorriente(String nombre, String apellido, String dni, LocalDate fecha_nacimiento, String password) {
        int posicion = buscarCliente(dni, password);
        Cliente c = l_clientes.get(posicion);
        if (c.esMayorDeEdad())
            l_clientes.get(posicion).agregarCuentaCorriente();
    }

    public void crearCajaDeAhorro(String dni, String password) {
        byte posicion = buscarCliente(dni, password);
        if (posicion != -1)
            l_clientes.get(posicion).agregarCajaDeAhorro();
    }

    public void depositar(String dni, String password, byte nro_caja_ahorro, float monto) {
        l_clientes.get(buscarCliente(dni, password)).agregarDeposito(nro_caja_ahorro, monto);
    }

    public void extraer(String dni, String password, byte nro_caja_ahorro, float monto) {
        l_clientes.get(buscarCliente(dni, password)).extraerSaldo(nro_caja_ahorro, monto);
    }

    public String mostrarSaldo () {
        return null;
    }

    public String listarSaldo(String dni, String password) {
        return l_clientes.get(buscarCliente(dni, password)).verSaldo();
    }

    public byte listarCuentas(String dni, String password) {
        return l_clientes.get(buscarCliente(dni, password)).cant_cuentas();
    }

    public void cerrarCuentas(String dni, String password) {
        l_clientes.remove((buscarCliente(dni, password)));
    }
}

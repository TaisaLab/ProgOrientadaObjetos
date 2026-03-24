package Ejercicio2Tp3;

import java.time.Period;
import java.util.List;
import java.time.LocalDate;
import java.util.ArrayList;
public class Cliente {
    private String nombre,apellido, dni, password;
    private LocalDate fecha_nacimento;
    private List<CajaDeAhorro> cuentas;
    private CuentaCorriente cuentaCorriente;

    public Cliente(String nombre, String apellido, String dni, LocalDate fechaNacimiento,String password) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.fecha_nacimento = fechaNacimiento;
        this.password = password;
        cuentas = new ArrayList<>();
        cuentas.add(new CajaDeAhorro());
    }
////////////////////////////////////////////////////////////

    public String getPassword() {
        return password;
    }
    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getDni() {
        return dni;
    }

    public LocalDate getFecha_nacimento() {
        return fecha_nacimento;
    }

    public void agregarCajaDeAhorro() {
        cuentas.add(new CajaDeAhorro());
    }
    public boolean esMayorDeEdad() {
        LocalDate fecha_actual = LocalDate.now();
        if (Period.between(fecha_nacimento, fecha_actual).getYears() >= 18)
            return true;
        else
            return false;
    }
    public void agregarCuentaCorriente() {
        this.cuentaCorriente = new CuentaCorriente();
    }
    public void agregarDeposito(byte nro_caja_ahorro, float monto) {
        int x;
        CajaDeAhorro c = cuentas.get(nro_caja_ahorro);
        c.setSaldo(c.getSaldo() + monto);
    }
    public String verSaldo() {
        String msg = "El saldo correspondiente es: \n";
        for (byte i = 0; i < (byte) cuentas.size(); i++)
        {
            msg = msg + "Cuenta " + i + ": $" + cuentas.get(i).getSaldo() + "\n";
        }
        return msg;
    }
    public void extraerSaldo(byte nro_caja_ahorro, float monto) {
        CajaDeAhorro c = cuentas.get(nro_caja_ahorro);
        c.setSaldo(c.getSaldo() - monto);
    }
    public byte cant_cuentas() {
        return (byte) this.cuentas.size();
    }


}

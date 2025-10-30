package bancario.banco;

import bancario.banco.base.Cuenta;
import bancario.banco.base.Cliente;
import java.util.ArrayList;

public class Banco {
    private String nombre;
    private ArrayList<Cuenta> cuentas;

    public Banco() {
        this.nombre = "Banco Central";
        this.cuentas = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public Cuenta buscarCuenta(String número) {
        for (Cuenta c : cuentas) {
            if (c.getNúmero().equals(número)) {
                return c;
            }
        }
        return null;
    }

    public boolean adicionarCuenta(String número, double saldoInicial, String tipo, String cédulaTitular, String nombreTitular) {
        Cliente titular = new Cliente(cédulaTitular, nombreTitular);
        Cuenta cuenta = new Cuenta(número, saldoInicial, tipo, titular);
        return cuentas.add(cuenta);
    }

    public double consultarTotal() {
        double total = 0;
        for (Cuenta c : cuentas) {
            total += c.getSaldo();
        }
        return total;
    }

    public String consultarClienteMayorSaldo() {
        if (cuentas.isEmpty()) return "No hay cuentas registradas.";
        Cuenta mayor = cuentas.get(0);
        for (Cuenta c : cuentas) {
            if (c.getSaldo() > mayor.getSaldo()) {
                mayor = c;
            }
        }
        return "Cliente con mayor saldo: " + mayor.getTitular().getNombre() + " (" + mayor.getSaldo() + ")";
    }
}


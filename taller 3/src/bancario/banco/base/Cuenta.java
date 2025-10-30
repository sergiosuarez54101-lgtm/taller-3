package bancario.banco.base;

public class Cuenta {
    private String número;
    private double saldo;
    private String tipo;
    private Cliente titular;

    public Cuenta(String número, double saldoInicial, String tipo, Cliente titular) {
        this.número = número;
        this.saldo = saldoInicial;
        this.tipo = tipo;
        this.titular = titular;
    }

    public String getNúmero() {
        return número;
    }

    public double getSaldo() {
        return saldo;
    }

    public Cliente getTitular() {
        return titular;
    }

    public void consignar(double cantidad) {
        saldo += cantidad;
    }

    public boolean retirar(double cantidad) {
        if (cantidad <= saldo) {
            saldo -= cantidad;
            return true;
        } else {
            return false;
        }
    }
}

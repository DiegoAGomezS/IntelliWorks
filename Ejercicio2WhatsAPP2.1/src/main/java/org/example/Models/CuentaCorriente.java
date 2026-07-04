package org.example.Models;

public class CuentaCorriente extends CuentaBancaria {
    public CuentaCorriente(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public double calcularInteres() {
        return getSaldo() * 0.02;
    }
}

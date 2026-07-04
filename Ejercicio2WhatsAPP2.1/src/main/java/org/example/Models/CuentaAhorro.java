package org.example.Models;

public class CuentaAhorro extends CuentaBancaria {
    public CuentaAhorro(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public double calcularInteres() {
        return getSaldo() * 0.05;
    }
}

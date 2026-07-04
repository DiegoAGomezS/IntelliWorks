package org.example;

import org.example.Models.CuentaBancaria;
import org.example.Models.CuentaAhorro;
import org.example.Models.CuentaCorriente;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CuentaBancaria[] cuentas = {
                new CuentaAhorro(1000),
                new CuentaCorriente(2000),
                new CuentaAhorro(3000)
        };

        for (CuentaBancaria cuenta : cuentas) {

            System.out.println("Saldo: " + cuenta.getSaldo());
            System.out.println("Interés: " + cuenta.calcularInteres());
            System.out.println();
        }
    }
}
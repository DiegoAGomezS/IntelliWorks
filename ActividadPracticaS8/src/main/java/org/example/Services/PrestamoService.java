package org.example.Services;

import org.example.Exceptions.PrestamoInvalidoException;
import org.example.Interfaces.Prestable;
import org.example.Models.Material;
import org.example.Models.Prestamo;

import java.util.ArrayList;
import java.util.List;

public class PrestamoService {

    private final List<Prestamo> prestamos;

    public PrestamoService() {
        this.prestamos = new ArrayList<>();
    }

    public void realizarPrestamo(int idPrestamo, Material material) {

        if (!(material instanceof Prestable prestable)) {

            throw new PrestamoInvalidoException(
                    "El material no puede ser prestado"
            );
        }

        if (prestable.estaPrestado()) {

            throw new PrestamoInvalidoException(
                    "El material ya está prestado"
            );
        }

        prestable.prestar();

        Prestamo prestamo = new Prestamo(idPrestamo, material);

        prestamos.add(prestamo);
    }

    public void devolverPrestamo(Material material) {

        if (!(material instanceof Prestable prestable)) {

            throw new PrestamoInvalidoException(
                    "El material no puede devolverse"
            );
        }

        if (!prestable.estaPrestado()) {

            throw new PrestamoInvalidoException(
                    "El material no está prestado"
            );
        }

        prestable.devolver();
    }

    public List<Prestamo> listarPrestamos() {
        return prestamos;
    }
}
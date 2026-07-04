package org.example.Models;

public class Prestamo {
    private int idPrestamo;
    private Material material;
    private boolean activo;

    public Prestamo(int idPrestamo, Material material) {
        this.idPrestamo = idPrestamo;
        this.material = material;
        this.activo = activo;
    }

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public Material getMaterial() {
        return material;
    }

    public void setMaterial(Material material) {
        this.material = material;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}

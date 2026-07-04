package org.example.Model;

import java.time.LocalDate;

public class Identificable {
    protected Integer id;
    protected LocalDate fechaIngreso;
    protected String usuarioIng;
    protected String usuarioAct;
    protected LocalDate fechaUpdate;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getUsuarioIng() {
        return usuarioIng;
    }

    public void setUsuarioIng(String usuarioIng) {
        this.usuarioIng = usuarioIng;
    }

    public String getUsuarioAct() {
        return usuarioAct;
    }

    public void setUsuarioAct(String usuarioAct) {
        this.usuarioAct = usuarioAct;
    }

    public LocalDate getFechaUpdate() {
        return fechaUpdate;
    }

    public void setFechaUpdate(LocalDate fechaUpdate) {
        this.fechaUpdate = fechaUpdate;
    }
}

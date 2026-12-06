package Modelos;

import java.io.Serializable;

public class ActividadPlan implements Serializable {
    private static final long serialVersionUID = 1L;

    private Plan  miPlan;
    private ActividadTuristica miActividad;
    private int id;
    private int orden;

    public ActividadPlan(int id, int orden) {
        this.id = id;
        this.orden = orden;
    }

    public Plan getMiPlan() {
        return miPlan;
    }

    public void setMiPlan(Plan miPlan) {
        this.miPlan = miPlan;
    }

    public ActividadTuristica getMiActividad() {
        return miActividad;
    }

    public void setMiActividad(ActividadTuristica miActividad) {
        this.miActividad = miActividad;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getOrden() {
        return orden;
    }

    public void setOrden(int orden) {
        this.orden = orden;
    }
}

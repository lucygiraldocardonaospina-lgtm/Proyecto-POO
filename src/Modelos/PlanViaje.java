package Modelos;

import java.io.Serializable;
import java.time.LocalDate;

public class PlanViaje implements Serializable {
    private static final long serialVersionUID = 1L;

    private Viaje miViaje;
    private Plan miPlan;
    private int id;
    private LocalDate fechaAdquisicion;
    private double precio;

    public PlanViaje(int id, LocalDate fechaAdquisicion, double precio) {
        this.id = id;
        this.fechaAdquisicion = fechaAdquisicion;
        this.precio = precio;
    }

    public Viaje getMiViaje() {
        return miViaje;
    }

    public void setMiViaje(Viaje miViaje) {
        this.miViaje = miViaje;
    }

    public Plan getMiPlan() {
        return miPlan;
    }

    public void setMiPlan(Plan miPlan) {
        this.miPlan = miPlan;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getFechaAdquisicion() {
        return fechaAdquisicion;
    }

    public void setFechaAdquisicion(LocalDate fechaAdquisicion) {
        this.fechaAdquisicion = fechaAdquisicion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}

package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class Plan implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String nombre;
    private String descripcion;
    private boolean personalizado;
    private LinkedList<ActividadPlan> misActividadesPlan;
    private LinkedList<PlanViaje> misPlanesViaje;

    public Plan(int id, String nombre, String descripcion, boolean personalizado) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.personalizado = personalizado;
        this.misActividadesPlan = new LinkedList<>();
        this.misPlanesViaje = new LinkedList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isPersonalizado() {
        return personalizado;
    }

    public void setPersonalizado(boolean personalizado) {
        this.personalizado = personalizado;
    }

    public LinkedList<ActividadPlan> getMisActividadesPlan() {
        return misActividadesPlan;
    }

    public void setMisActividadesPlan(LinkedList<ActividadPlan> misActividadesPlan) {
        this.misActividadesPlan = misActividadesPlan;
    }

    public LinkedList<PlanViaje> getMisPlanesViaje() {
        return misPlanesViaje;
    }

    public void setMisPlanesViaje(LinkedList<PlanViaje> misPlanesViaje) {
        this.misPlanesViaje = misPlanesViaje;
    }


}

package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class ActividadTuristica implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String nombre;
    private String descripcion;
    private double duracionHoras;
    private double precio;
    private Municipio miMunicipio;
    private LinkedList<ActividadGuia> misActividadesGuia;
    private LinkedList<ActividadPlan> misActividadesPlan;

    public ActividadTuristica(int id, String nombre, String descripcion, double duracionHoras, double precio,
                              Municipio municipio) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.duracionHoras = duracionHoras;
        this.precio = precio;
        this.miMunicipio = municipio;
        this.misActividadesGuia = new LinkedList<>();
        this.misActividadesPlan = new LinkedList<>();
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

    public double getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(double duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public Municipio getMiMunicipio() {
        return miMunicipio;
    }

    public void setMiMunicipio(Municipio miMunicipio) {
        this.miMunicipio = miMunicipio;
    }

    public LinkedList<ActividadGuia> getMisActividadesGuia() {
        return misActividadesGuia;
    }

    public void setMisActividadesGuia(LinkedList<ActividadGuia> misActividadesGuia) {
        this.misActividadesGuia = misActividadesGuia;
    }

    public LinkedList<ActividadPlan> getMisActividadesPlan() {
        return misActividadesPlan;
    }

    public void setMisActividadesPlan(LinkedList<ActividadPlan> misActividadesPlan) {
        this.misActividadesPlan = misActividadesPlan;
    }

    // Agrega una actividad de guía si no es nula ni está repetida.
    public boolean agregarActividadGuia(ActividadGuia actividadGuia) {
        if (actividadGuia == null || misActividadesGuia == null || misActividadesGuia.contains(actividadGuia)) {
            return false;
        }
        return misActividadesGuia.add(actividadGuia);
    }

    // Elimina una actividad de guía de esta lista.
    public boolean eliminarActividadGuia(ActividadGuia actividadGuia) {
        return actividadGuia != null && misActividadesGuia != null && misActividadesGuia.remove(actividadGuia);
    }

    // Agrega una actividad de plan si no es nula ni está repetida.
    public boolean agregarActividadPlan(ActividadPlan actividadPlan) {
        if (actividadPlan == null || misActividadesPlan == null || misActividadesPlan.contains(actividadPlan)) {
            return false;
        }
        return misActividadesPlan.add(actividadPlan);
    }

    // Elimina una actividad de plan de esta lista.
    public boolean eliminarActividadPlan(ActividadPlan actividadPlan) {
        return actividadPlan != null && misActividadesPlan != null && misActividadesPlan.remove(actividadPlan);
    }
}

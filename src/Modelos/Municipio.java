package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class Municipio implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String nombre;
    private String departamento;
    private LinkedList<Hotel> misHoteles;
    private LinkedList<ActividadTuristica> misActividades;
    private LinkedList<Trayecto> misTrayectosSalida;
    private LinkedList<Trayecto> misTrayectosLlegada;

    public Municipio(int id, String nombre, String departamento) {
        this.id = id;
        this.nombre = nombre;
        this.departamento = departamento;
        this.misHoteles = new LinkedList<>();
        this.misActividades = new LinkedList<>();
        this.misTrayectosSalida = new LinkedList<>();
        this.misTrayectosLlegada = new LinkedList<>();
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

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public LinkedList<Hotel> getMisHoteles() {
        return misHoteles;
    }

    public void setMisHoteles(LinkedList<Hotel> misHoteles) {
        this.misHoteles = misHoteles;
    }

    public LinkedList<ActividadTuristica> getMisActividades() {
        return misActividades;
    }

    public void setMisActividades(LinkedList<ActividadTuristica> misActividades) {
        this.misActividades = misActividades;
    }

    public LinkedList<Trayecto> getMisTrayectosSalida() {
        return misTrayectosSalida;
    }

    public void setMisTrayectosSalida(LinkedList<Trayecto> misTrayectosSalida) {
        this.misTrayectosSalida = misTrayectosSalida;
    }

    public LinkedList<Trayecto> getMisTrayectosLlegada() {
        return misTrayectosLlegada;
    }

    public void setMisTrayectosLlegada(LinkedList<Trayecto> misTrayectosLlegada) {
        this.misTrayectosLlegada = misTrayectosLlegada;
    }

    // Requerimento 3
    public int cantidadViajes
}

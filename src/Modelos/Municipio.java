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

    // Agrega un hotel si no es nulo ni está repetido.
    public boolean agregarHotel(Hotel hotel) {
        if (hotel == null || misHoteles == null || misHoteles.contains(hotel)) {
            return false;
        }
        return misHoteles.add(hotel);
    }

    // Elimina un hotel de esta lista.
    public boolean eliminarHotel(Hotel hotel) {
        return hotel != null && misHoteles != null && misHoteles.remove(hotel);
    }

    // Agrega una actividad turística si no es nula ni está repetida.
    public boolean agregarActividad(ActividadTuristica actividad) {
        if (actividad == null || misActividades == null || misActividades.contains(actividad)) {
            return false;
        }
        return misActividades.add(actividad);
    }

    // Elimina una actividad turística de esta lista.
    public boolean eliminarActividad(ActividadTuristica actividad) {
        return actividad != null && misActividades != null && misActividades.remove(actividad);
    }

    // Agrega un trayecto de salida si no es nulo ni está repetido.
    public boolean agregarTrayectoSalida(Trayecto trayecto) {
        if (trayecto == null || misTrayectosSalida == null || misTrayectosSalida.contains(trayecto)) {
            return false;
        }
        return misTrayectosSalida.add(trayecto);
    }

    // Elimina un trayecto de salida de esta lista.
    public boolean eliminarTrayectoSalida(Trayecto trayecto) {
        return trayecto != null && misTrayectosSalida != null && misTrayectosSalida.remove(trayecto);
    }

    // Agrega un trayecto de llegada si no es nulo ni está repetido.
    public boolean agregarTrayectoLlegada(Trayecto trayecto) {
        if (trayecto == null || misTrayectosLlegada == null || misTrayectosLlegada.contains(trayecto)) {
            return false;
        }
        return misTrayectosLlegada.add(trayecto);
    }

    // Elimina un trayecto de llegada de esta lista.
    public boolean eliminarTrayectoLlegada(Trayecto trayecto) {
        return trayecto != null && misTrayectosLlegada != null && misTrayectosLlegada.remove(trayecto);
    }

}

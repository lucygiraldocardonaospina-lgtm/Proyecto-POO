package Modelos;

import Interfaces.ProveedorTransporte;

import java.io.Serializable;
import java.util.LinkedList;

public class Hotel implements ProveedorTransporte, Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String nombre;
    private String direccion;
    private int estrellas;
    private Municipio miMunicipio;
    private LinkedList<Habitacion> misHabitaciones;
    private LinkedList<Carro> misCarros;

    public Hotel(int id, String nombre, String direccion, int estrellas, Municipio municipio) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
        this.estrellas = estrellas;
        this.miMunicipio = municipio;
        this.misHabitaciones = new LinkedList<>();
        this.misCarros = new LinkedList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getEstrellas() {
        return estrellas;
    }

    public void setEstrellas(int estrellas) {
        this.estrellas = estrellas;
    }

    public Municipio getMiMunicipio() {
        return miMunicipio;
    }

    public void setMiMunicipio(Municipio miMunicipio) {
        this.miMunicipio = miMunicipio;
    }

    public LinkedList<Habitacion> getMisHabitaciones() {
        return misHabitaciones;
    }

    public void setMisHabitaciones(LinkedList<Habitacion> misHabitaciones) {
        this.misHabitaciones = misHabitaciones;
    }

    public LinkedList<Carro> getMisCarros() {
        return misCarros;
    }

    public void setMisCarros(LinkedList<Carro> misCarros) {
        this.misCarros = misCarros;
    }

    @Override
    public String getTipoProveedor() {
        return "Hotel";
    }
}

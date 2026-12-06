package Modelos;

import Interfaces.ProveedorTransporte;

import java.io.Serializable;
import java.util.LinkedList;

public abstract class Vehiculo implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String placa;
    private String marca;
    private String modelo;
    private int capacidad;
    private LinkedList<ServicioTransporte> serviciosTransporte;

    public Vehiculo(int id, String placa, String marca, String modelo, int capacidad) {
        this.id = id;
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.capacidad = capacidad;
        this.serviciosTransporte = new LinkedList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public LinkedList<ServicioTransporte> getServiciosTransporte() {
        return serviciosTransporte;
    }

    public void setServiciosTransporte(LinkedList<ServicioTransporte> serviciosTransporte) {
        this.serviciosTransporte = serviciosTransporte;
    }

    // Agrega un servicio de transporte si no es nulo ni está repetido.
    public boolean agregarServicioTransporte(ServicioTransporte servicioTransporte) {
        if (servicioTransporte == null || serviciosTransporte == null
                || serviciosTransporte.contains(servicioTransporte)) {
            return false;
        }
        return serviciosTransporte.add(servicioTransporte);
    }

    // Elimina un servicio de transporte de esta lista.
    public boolean eliminarServicioTransporte(ServicioTransporte servicioTransporte) {
        return servicioTransporte != null && serviciosTransporte != null
                && serviciosTransporte.remove(servicioTransporte);
    }

    public abstract ProveedorTransporte getProveedor();

    public abstract String getTipoTransporte();


}

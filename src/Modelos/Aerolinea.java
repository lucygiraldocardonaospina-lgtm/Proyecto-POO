package Modelos;

import Interfaces.ProveedorTransporte;

import java.io.Serializable;
import java.util.LinkedList;

public class Aerolinea implements ProveedorTransporte, Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String nombre;
    private String nit;
    private LinkedList<Aeronave> misAeronaves;

    public Aerolinea(int id, String nombre, String nit) {
        this.id = id;
        this.nombre = nombre;
        this.nit = nit;
        this.misAeronaves = new LinkedList<>();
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

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public LinkedList<Aeronave> getMisAeronaves() {
        return misAeronaves;
    }

    public void setMisAeronaves(LinkedList<Aeronave> misAeronaves) {
        this.misAeronaves = misAeronaves;
    }

    // Agrega una aeronave si no es nula ni está repetida.
    public boolean agregarAeronave(Aeronave aeronave) {
        if (aeronave == null || misAeronaves == null || misAeronaves.contains(aeronave)) {
            return false;
        }
        return misAeronaves.add(aeronave);
    }

    // Elimina una aeronave de esta lista.
    public boolean eliminarAeronave(Aeronave aeronave) {
        return aeronave != null && misAeronaves != null && misAeronaves.remove(aeronave);
    }

    @Override
    public String getTipoProveedor() {
        return "Aerolinea";
    }

    public double minimoCostoXTrayecto () {
        double minimo = Double.MAX_VALUE;
        boolean encontroTrayectoAereo = false;
        if (misAeronaves != null) {
            for (Aeronave aeronave : misAeronaves) {
                if (aeronave != null && aeronave.getServiciosTransporte() != null) {
                    for (ServicioTransporte servicioTransporte : aeronave.getServiciosTransporte()) {
                        if (servicioTransporte != null && servicioTransporte.getMiTrayecto() != null
                                && servicioTransporte.getMiVehiculo() == aeronave
                                && aeronave.getMiAerolinea() == this
                                && Double.isFinite(servicioTransporte.getCosto())) {
                            encontroTrayectoAereo = true;
                            if (servicioTransporte.getCosto() < minimo) {
                                minimo = servicioTransporte.getCosto();
                            }
                        }
                    }
                }
            }
        }
        if (!encontroTrayectoAereo) {
            throw new IllegalStateException("La aerolínea no tiene trayectos aéreos con costos válidos.");
        }
        return minimo;
    }
}

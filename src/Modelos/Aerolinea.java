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

    @Override
    public String getTipoProveedor() {
        return "Aerolinea";
    }

    public double minimoCostoXTrayecto () {
        double respuesta = 0;
        double minimo = Double.MAX_VALUE;
        for (Aeronave A : misAeronaves){
            Vehiculo avion = (Vehiculo) A;
            for (ServicioTransporte S : avion.getServiciosTransporte()){
                if (S.getCosto() < minimo){
                    respuesta = S.getCosto();
                    minimo = S.getCosto();
                }
            }
        }

        return respuesta;
    }
}

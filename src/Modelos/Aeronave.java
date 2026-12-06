package Modelos;

import Interfaces.ProveedorTransporte;

public class Aeronave extends Vehiculo {
    private static final long serialVersionUID = 1L;

    private double autonomiaKm;
    private Aerolinea miAerolinea;

    public Aeronave(int id, String placa, String marca, String modelo, int capacidad, double autonomiaKm,
                    Aerolinea aerolinea) {
        super(id, placa, marca, modelo, capacidad);
        this.autonomiaKm = autonomiaKm;
        this.miAerolinea = aerolinea;
    }

    public double getAutonomiaKm() {
        return autonomiaKm;
    }

    public void setAutonomiaKm(double autonomiaKm) {
        this.autonomiaKm = autonomiaKm;
    }

    public Aerolinea getMiAerolinea() {
        return miAerolinea;
    }

    public void setMiAerolinea(Aerolinea miAerolinea) {
        this.miAerolinea = miAerolinea;
    }

    @Override
    public ProveedorTransporte getProveedor() {
        return miAerolinea;
    }

    @Override
    public String getTipoTransporte() {
        return "Aereo";
    }
}

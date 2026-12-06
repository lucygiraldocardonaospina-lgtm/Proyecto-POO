package Modelos;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.LinkedList;

public class ServicioTransporte implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private double costo;
    private Vehiculo miVehiculo;
    private Trayecto miTrayecto;
    private LinkedList<ItinerarioTransporte> misItinerariosTransporte;

    public ServicioTransporte(int id, LocalDateTime fechaInicio, LocalDateTime fechaFin, double costo,
                              Vehiculo vehiculo, Trayecto trayecto) {
        this.id = id;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.costo = costo;
        this.miVehiculo = vehiculo;
        this.miTrayecto = trayecto;
        this.misItinerariosTransporte = new LinkedList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDateTime fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDateTime getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDateTime fechaFin) {
        this.fechaFin = fechaFin;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public Vehiculo getMiVehiculo() {
        return miVehiculo;
    }

    public void setMiVehiculo(Vehiculo miVehiculo) {
        this.miVehiculo = miVehiculo;
    }

    public Trayecto getMiTrayecto() {
        return miTrayecto;
    }

    public void setMiTrayecto(Trayecto miTrayecto) {
        this.miTrayecto = miTrayecto;
    }

    public LinkedList<ItinerarioTransporte> getMisItinerariosTransporte() {
        return misItinerariosTransporte;
    }

    public void setMisItinerariosTransporte(LinkedList<ItinerarioTransporte> misItinerariosTransporte) {
        this.misItinerariosTransporte = misItinerariosTransporte;
    }

    // Agrega un itinerario de transporte si no es nulo ni está repetido.
    public boolean agregarItinerarioTransporte(ItinerarioTransporte itinerarioTransporte) {
        if (itinerarioTransporte == null || misItinerariosTransporte == null
                || misItinerariosTransporte.contains(itinerarioTransporte)) {
            return false;
        }
        return misItinerariosTransporte.add(itinerarioTransporte);
    }

    // Elimina un itinerario de transporte de esta lista.
    public boolean eliminarItinerarioTransporte(ItinerarioTransporte itinerarioTransporte) {
        return itinerarioTransporte != null && misItinerariosTransporte != null
                && misItinerariosTransporte.remove(itinerarioTransporte);
    }

    public boolean esAereo() {
        if (miVehiculo instanceof Aeronave){
            return true;
        }
        return false;
    }

    public boolean esTerrestre() {
        if (miVehiculo instanceof Carro){
            return true;
        }
        return false;
    }
}

package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class ItinerarioTransporte implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private int orden;
    private Viaje miViaje;
    private Trayecto miTrayecto;
    private ServicioTransporte miServicioTransporte;
    private LinkedList<ReservaHabitacion> misReservaHabitacion;

    public ItinerarioTransporte(int id, int orden, Viaje viaje, Trayecto trayecto,
                                ServicioTransporte servicioTransporte) {
        this.id = id;
        this.orden = orden;
        this.miViaje = viaje;
        this.miTrayecto = trayecto;
        this.miServicioTransporte = servicioTransporte;
        this.misReservaHabitacion = new LinkedList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getOrden() {
        return orden;
    }

    public void setOrden(int orden) {
        this.orden = orden;
    }

    public Viaje getMiViaje() {
        return miViaje;
    }

    public void setMiViaje(Viaje miViaje) {
        this.miViaje = miViaje;
    }

    public Trayecto getMiTrayecto() {
        return miTrayecto;
    }

    public void setMiTrayecto(Trayecto miTrayecto) {
        this.miTrayecto = miTrayecto;
    }

    public ServicioTransporte getMiServicioTransporte() {
        return miServicioTransporte;
    }

    public void setMiServicioTransporte(ServicioTransporte miServicioTransporte) {
        this.miServicioTransporte = miServicioTransporte;
    }

    public LinkedList<ReservaHabitacion> getMisReservaHabitacion() {
        return misReservaHabitacion;
    }

    public void setMisReservaHabitacion(LinkedList<ReservaHabitacion> misReservaHabitacion) {
        this.misReservaHabitacion = misReservaHabitacion;
    }

    // Agrega una reserva de habitación si no es nula ni está repetida.
    public boolean agregarReservaHabitacion(ReservaHabitacion reservaHabitacion) {
        if (reservaHabitacion == null || misReservaHabitacion == null
                || misReservaHabitacion.contains(reservaHabitacion)) {
            return false;
        }
        return misReservaHabitacion.add(reservaHabitacion);
    }

    // Elimina una reserva de habitación de esta lista.
    public boolean eliminarReservaHabitacion(ReservaHabitacion reservaHabitacion) {
        return reservaHabitacion != null && misReservaHabitacion != null
                && misReservaHabitacion.remove(reservaHabitacion);
    }

    public boolean esTerrestre (){
        if ((miServicioTransporte != null) && (miServicioTransporte.getMiVehiculo() instanceof Carro)) {
            return true;
        }
        return false;
    }

    public boolean esAereo () {
        if ((miServicioTransporte != null) && (miServicioTransporte.getMiVehiculo() instanceof Aeronave)){
            return true;
        }

        return false;
    }


}

package Modelos;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.LinkedList;

public class Habitacion implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String numero;
    private String tipo;
    private int capacidad;
    private double precioNoche;
    private Hotel miHotel;
    private LinkedList<ReservaHabitacion> misReservasHabitacion;

    public Habitacion(int id, String numero, String tipo, int capacidad, double precioNoche, Hotel hotel) {
        this.id = id;
        this.numero = numero;
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.precioNoche = precioNoche;
        this.miHotel = hotel;
        this.misReservasHabitacion = new LinkedList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public double getPrecioNoche() {
        return precioNoche;
    }

    public void setPrecioNoche(double precioNoche) {
        this.precioNoche = precioNoche;
    }

    public Hotel getMiHotel() {
        return miHotel;
    }

    public void setMiHotel(Hotel miHotel) {
        this.miHotel = miHotel;
    }

    public LinkedList<ReservaHabitacion> getMisReservasHabitacion() {
        return misReservasHabitacion;
    }

    public void setMisReservasHabitacion(LinkedList<ReservaHabitacion> misReservasHabitacion) {
        this.misReservasHabitacion = misReservasHabitacion;
    }

    // Agrega una reserva si no es nula ni está repetida.
    public boolean agregarReservaHabitacion(ReservaHabitacion reservaHabitacion) {
        if (reservaHabitacion == null || misReservasHabitacion == null
                || misReservasHabitacion.contains(reservaHabitacion)) {
            return false;
        }
        return misReservasHabitacion.add(reservaHabitacion);
    }

    // Elimina una reserva de esta lista.
    public boolean eliminarReservaHabitacion(ReservaHabitacion reservaHabitacion) {
        return reservaHabitacion != null && misReservasHabitacion != null
                && misReservasHabitacion.remove(reservaHabitacion);
    }

    public boolean laHabitacionEstaReservada(LocalDate fechaViaje) {
        if (fechaViaje == null) {
            return false; // Validación limpia sin depender de try-catch
        }

        for (ReservaHabitacion rh : misReservasHabitacion) {
            LocalDate entrada = rh.getFechaEntrada();
            LocalDate salida = rh.getFechaSalida();

            // 1. La fecha de viaje debe ser igual o posterior a la entrada
            boolean despuesOIgualEntrada = !fechaViaje.isBefore(entrada);

            // 2. La salida debe ser indefinida (null) O la fecha de viaje debe ser igual o anterior a la salida
            boolean antesOIgualSalida = (salida == null) || !fechaViaje.isAfter(salida);

            if (despuesOIgualEntrada && antesOIgualSalida) {
                return true;
            }
        }
        return false;
    }

}

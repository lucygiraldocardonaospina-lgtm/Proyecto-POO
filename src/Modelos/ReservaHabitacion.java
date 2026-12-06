package Modelos;

import java.io.Serializable;
import java.time.LocalDate;

public class ReservaHabitacion implements Serializable {
    private static final long serialVersionUID = 1L;

    private Habitacion miHabitacion;
    private ItinerarioTransporte miItinerarioTransporte;
    private int id;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private int numeroHuespedes;
    private double costoTotal;

    public ReservaHabitacion(int id, LocalDate fechaEntrada, LocalDate fechaSalida, int numeroHuespedes, double costoTotal) {
        this.id = id;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.numeroHuespedes = numeroHuespedes;
        this.costoTotal = costoTotal;
    }

    public Habitacion getMiHabitacion() {
        return miHabitacion;
    }

    public void setMiHabitacion(Habitacion miHabitacion) {
        this.miHabitacion = miHabitacion;
    }

    public ItinerarioTransporte getMiItinerarioTransporte() {
        return miItinerarioTransporte;
    }

    public void setMiItinerarioTransporte(ItinerarioTransporte miItinerarioTransporte) {
        this.miItinerarioTransporte = miItinerarioTransporte;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public int getNumeroHuespedes() {
        return numeroHuespedes;
    }

    public void setNumeroHuespedes(int numeroHuespedes) {
        this.numeroHuespedes = numeroHuespedes;
    }

    public double getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(double costoTotal) {
        this.costoTotal = costoTotal;
    }


}

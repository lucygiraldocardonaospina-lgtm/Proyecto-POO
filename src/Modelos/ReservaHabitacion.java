package Modelos;

import java.time.LocalDate;

public class ReservaHabitacion {

    private Habitacion miHabitacion;
    private ItinerarioTransporte miItinerarioTransporte;
    private int id;
    private LocalDate fechaEntrada;
    private LocalDate fechanSalida;
    private int numeroDeHuespedes;
    private double costoTotal;

    public ReservaHabitacion(int id, LocalDate fechaEntrada, LocalDate fechanSalida, int numeroDeHuespedes, double costoTotal) {
        this.id = id;
        this.fechaEntrada = fechaEntrada;
        this.fechanSalida = fechanSalida;
        this.numeroDeHuespedes = numeroDeHuespedes;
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

    public LocalDate getFechanSalida() {
        return fechanSalida;
    }

    public void setFechanSalida(LocalDate fechanSalida) {
        this.fechanSalida = fechanSalida;
    }

    public int getNumeroDeHuespedes() {
        return numeroDeHuespedes;
    }

    public void setNumeroDeHuespedes(int numeroDeHuespedes) {
        this.numeroDeHuespedes = numeroDeHuespedes;
    }

    public double getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(double costoTotal) {
        this.costoTotal = costoTotal;
    }


}

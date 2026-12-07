package Modelos;

import Interfaces.ProveedorTransporte;

import java.io.Serializable;
import java.time.LocalDate;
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

    // Agrega una habitación si no es nula ni está repetida.
    public boolean agregarHabitacion(Habitacion habitacion) {
        if (habitacion == null || misHabitaciones == null || misHabitaciones.contains(habitacion)) {
            return false;
        }
        return misHabitaciones.add(habitacion);
    }

    // Elimina una habitación de esta lista.
    public boolean eliminarHabitacion(Habitacion habitacion) {
        return habitacion != null && misHabitaciones != null && misHabitaciones.remove(habitacion);
    }

    // Agrega un carro si no es nulo ni está repetido.
    public boolean agregarCarro(Carro carro) {
        if (carro == null || misCarros == null || misCarros.contains(carro)) {
            return false;
        }
        return misCarros.add(carro);
    }

    // Elimina un carro de esta lista.
    public boolean eliminarCarro(Carro carro) {
        return carro != null && misCarros != null && misCarros.remove(carro);
    }

    @Override
    public String getTipoProveedor() {
        return "Hotel";
    }

    public int numeroHabitaciones (){
        int cantidad = 0;
        if (misHabitaciones == null) {
            return cantidad;
        }
        LinkedList<Habitacion> habitacionesContadas = new LinkedList<>();
        for (Habitacion habitacion : misHabitaciones) {
            if (habitacion != null && !habitacionesContadas.contains(habitacion)) {
                habitacionesContadas.add(habitacion);
                cantidad++;
            }
        }
        return cantidad;
    }

    public boolean tieneHabitacionesReservadas (LocalDate fechaViaje) {
        if (fechaViaje == null || misHabitaciones == null) {
            return false;
        }
        for (Habitacion habitacion : misHabitaciones) {
            if (habitacion != null && habitacion.laHabitacionEstaReservada(fechaViaje)) {
                return true;
            }
        }
        return false;
    }

    public boolean tieneHabitacionReservadaEnViajeCon3Actividades() {
        if (misHabitaciones == null) {
            return false;
        }
        for (Habitacion habitacion : misHabitaciones) {
            if (habitacion != null && habitacion.getMisReservasHabitacion() != null) {
                for (ReservaHabitacion reserva : habitacion.getMisReservasHabitacion()) {
                    if (reserva != null && reserva.getMiItinerarioTransporte() != null
                            && reserva.getMiItinerarioTransporte().getMiViaje() != null
                            && reserva.getMiItinerarioTransporte().getMiViaje()
                            .tienePlanConAlmenos3Actividades()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int habitacionesReservadasEnViajesAereosYTerrestres () {
        int cantidad = 0;
        if (misHabitaciones == null) {
            return cantidad;
        }
        for (Habitacion habitacion : misHabitaciones) {
            boolean reservadaEnViajeAereoYTerrestre = false;
            if (habitacion != null && habitacion.getMisReservasHabitacion() != null) {
                for (ReservaHabitacion reserva : habitacion.getMisReservasHabitacion()) {
                    if (reserva != null && reserva.getMiItinerarioTransporte() != null
                            && reserva.getMiItinerarioTransporte().getMiViaje() != null
                            && reserva.getMiItinerarioTransporte().getMiViaje().esTerrestreYAereo()) {
                        reservadaEnViajeAereoYTerrestre = true;
                    }
                }
            }
            if (reservadaEnViajeAereoYTerrestre) {
                cantidad++;
            }
        }
        return cantidad;
    }



}

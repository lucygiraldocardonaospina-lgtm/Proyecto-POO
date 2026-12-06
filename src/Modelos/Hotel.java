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
        for (Habitacion H : misHabitaciones){
            cantidad++;
        }
        return cantidad;
    }

    public boolean tieneHabitacionesReservadas (LocalDate fechaViaje) {
        for (Habitacion H : misHabitaciones){
            if (H.laHabitacionEstaReservada(fechaViaje)){
                return true;
            }
        }
        return false;
    }

    public boolean tieneHabitacionReservadaEnViajeCon3Actividades() {
        for (Carro C : misCarros){
            if (C != null){
                Vehiculo carro = (Vehiculo) C;
                for (ServicioTransporte St : carro.getServiciosTransporte()){
                    for (ItinerarioTransporte I : St.getMisItinerariosTransporte()){
                        if (I.getMiViaje().tienePlanConAlmenos3Actividades() && tieneHabitacionesReservadas(I.getMiViaje().getFechaInicio())){
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public int habitacionesReservadasEnViajesAereosYTerrestres () {
        int cantidad = 0;
        for (Habitacion H : misHabitaciones){
            for (ReservaHabitacion RH : H.getMisReservasHabitacion()){
                ItinerarioTransporte I = RH.getMiItinerarioTransporte();
                if (I != null && I.getMiViaje() != null && I.getMiViaje().esTerrestreYAereo()){
                    cantidad++;
                    break;
                }
            }
        }
        return cantidad;
    }



}

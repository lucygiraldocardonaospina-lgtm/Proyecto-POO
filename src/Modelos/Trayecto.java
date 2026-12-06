package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class Trayecto implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private double distanciaKm;
    private Municipio miMunicipioOrigen;
    private Municipio miMunicipioDestino;
    private LinkedList<ServicioTransporte> serviciosTransporte;
    private LinkedList<ItinerarioTransporte> misItinerariosTransporte;

    public Trayecto(int id, double distanciaKm, Municipio municipioOrigen, Municipio municipioDestino) {
        this.id = id;
        this.distanciaKm = distanciaKm;
        this.miMunicipioOrigen = municipioOrigen;
        this.miMunicipioDestino = municipioDestino;
        this.serviciosTransporte = new LinkedList<>();
        this.misItinerariosTransporte = new LinkedList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(double distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    public Municipio getMiMunicipioOrigen() {
        return miMunicipioOrigen;
    }

    public void setMiMunicipioOrigen(Municipio miMunicipioOrigen) {
        this.miMunicipioOrigen = miMunicipioOrigen;
    }

    public Municipio getMiMunicipioDestino() {
        return miMunicipioDestino;
    }

    public void setMiMunicipioDestino(Municipio miMunicipioDestino) {
        this.miMunicipioDestino = miMunicipioDestino;
    }

    public LinkedList<ServicioTransporte> getServiciosTransporte() {
        return serviciosTransporte;
    }

    public void setServiciosTransporte(LinkedList<ServicioTransporte> serviciosTransporte) {
        this.serviciosTransporte = serviciosTransporte;
    }

    public LinkedList<ItinerarioTransporte> getMisItinerariosTransporte() {
        return misItinerariosTransporte;
    }

    public void setMisItinerariosTransporte(LinkedList<ItinerarioTransporte> misItinerariosTransporte) {
        this.misItinerariosTransporte = misItinerariosTransporte;
    }

    // Agrega un servicio de transporte si no es nulo ni está repetido.
    public boolean agregarServicioTransporte(ServicioTransporte servicioTransporte) {
        if (servicioTransporte == null || serviciosTransporte == null
                || serviciosTransporte.contains(servicioTransporte)) {
            return false;
        }
        return serviciosTransporte.add(servicioTransporte);
    }

    // Elimina un servicio de transporte de esta lista.
    public boolean eliminarServicioTransporte(ServicioTransporte servicioTransporte) {
        return servicioTransporte != null && serviciosTransporte != null
                && serviciosTransporte.remove(servicioTransporte);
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

    public double CostoTotalTrayectoXTrayectoAereo () {
        double respuesta = 0;
        for (ItinerarioTransporte I : misItinerariosTransporte){
            if (I != null && I.esAereo()){
                respuesta += I.getMiServicioTransporte().getCosto();
            }
        }
        return respuesta;
    }



}

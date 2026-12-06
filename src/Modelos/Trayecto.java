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


    // Requerimento 2
    public double minimoCostoParaAerolinea (String nombreAerolinea) {
        double respuesta = 0;
        for (ServicioTransporte S : serviciosTransporte){
            if (S.getMiVehiculo() != null){
                Aeronave avion = (Aeronave) S.getMiVehiculo();
                try{
                    if (avion.getMiAerolinea().getNombre().equals(nombreAerolinea)){
                        respuesta = avion.getMiAerolinea().minimoCostoXTrayecto();
                    }
                } catch (Exception e){
                    System.out.println("Ocurrió un problema, probablemente digitaste mal el nombre o no existe");
                }
            }
        }

        return respuesta;
    }



}


package Modelos;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.LinkedList;

public class Viaje implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String nombre;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private LinkedList<RegistroViaje> misRegistroViajes;

    private LinkedList<ItinerarioTransporte> misItinerariosTransporte;
    private LinkedList<PlanViaje> misPlanes;


    public Viaje(int id, String nombre, LocalDate fechaInicio, LocalDate fechaFin) {
        this.id = id;
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;


        this.misItinerariosTransporte = new LinkedList<>();
        this.misRegistroViajes = new LinkedList<>();
        this.misPlanes = new LinkedList<>();

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }



    public LinkedList<ItinerarioTransporte> getMisItinerariosTransporte() {
        return misItinerariosTransporte;
    }

    public void setMisItinerariosTransporte(LinkedList<ItinerarioTransporte> misItinerariosTransporte) {
        this.misItinerariosTransporte = misItinerariosTransporte;
    }

    public LinkedList<RegistroViaje> getMisRegistroViajes() {
        return misRegistroViajes;
    }

    public void setMisRegistroViajes(LinkedList<RegistroViaje> misRegistroViajes) {
        this.misRegistroViajes = misRegistroViajes;
    }

    public LinkedList<PlanViaje> getMisPlanes() {
        return misPlanes;
    }

    public void setMisPlanes(LinkedList<PlanViaje> misPlanes) {
        this.misPlanes = misPlanes;
    }

    public boolean esTerrestreYAereo(){
        boolean tieneAereo = false;
        boolean tieneTerrestre = false;

        for (ItinerarioTransporte I : misItinerariosTransporte){
            if (I.esAereo()){
                tieneAereo = true;
            } else if (I.esTerrestre()){
                tieneTerrestre = true;
            }
        }

        if (tieneAereo && tieneTerrestre){
            return true;
        }
        return false;
    }


    // requerimento 1
    public double promedioActividadesXPlanViajeAereoTerrestre (){
        double respuesta = 0;
        double suma = 0;
        double cantidad = 0;
        double cantidad2 = 0;
        if (esTerrestreYAereo()){
            for (PlanViaje P : misPlanes){
                if (P.getMiPlan() != null){
                    for (ActividadPlan A : P.getMiPlan().getMisActividadesPlan()){
                        cantidad++;
                    }

                    suma += cantidad;
                    cantidad2++;
                }
            }
            respuesta = suma / cantidad2;
        }

        return respuesta;
    }

    public boolean incluyePlanConActividadEspecifica(String actividadEspecifica){
        for (PlanViaje P : misPlanes){
            if (P.getMiPlan() != null){
                for (ActividadPlan A: P.getMiPlan().getMisActividadesPlan()){
                    if (A.getMiActividad().getNombre().equals(actividadEspecifica)){
                        return true;
                    }
                }
            }
        }

        return false;

    }

    public boolean usoVehiculoHotelMenosHabitaciones () {
        for (ItinerarioTransporte I : misItinerariosTransporte){
            if (I.getMiServicioTransporte() != null){
                if (I.getMiServicioTransporte().getMiVehiculo() instanceof Carro && I.getMiServicioTransporte().getMiVehiculo() != null){
                    Carro miCarro = (Carro) I.getMiServicioTransporte().getMiVehiculo();
                    for ()
                }
            }
        }
    }
}

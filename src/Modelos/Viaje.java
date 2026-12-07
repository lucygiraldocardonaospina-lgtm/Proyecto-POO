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

    // Agrega un registro de viaje si no es nulo ni está repetido.
    public boolean agregarRegistroViaje(RegistroViaje registroViaje) {
        if (registroViaje == null || misRegistroViajes == null || misRegistroViajes.contains(registroViaje)) {
            return false;
        }
        return misRegistroViajes.add(registroViaje);
    }

    // Elimina un registro de viaje de esta lista.
    public boolean eliminarRegistroViaje(RegistroViaje registroViaje) {
        return registroViaje != null && misRegistroViajes != null && misRegistroViajes.remove(registroViaje);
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

    // Agrega un plan de viaje si no es nulo ni está repetido.
    public boolean agregarPlanViaje(PlanViaje planViaje) {
        if (planViaje == null || misPlanes == null || misPlanes.contains(planViaje)) {
            return false;
        }
        return misPlanes.add(planViaje);
    }

    // Elimina un plan de viaje de esta lista.
    public boolean eliminarPlanViaje(PlanViaje planViaje) {
        return planViaje != null && misPlanes != null && misPlanes.remove(planViaje);
    }

    public boolean esTerrestreYAereo(){
        boolean tieneAereo = false;
        boolean tieneTerrestre = false;

        if (misItinerariosTransporte == null) {
            return false;
        }
        for (ItinerarioTransporte itinerario : misItinerariosTransporte) {
            if (itinerario != null) {
                if (itinerario.esAereo()) {
                    tieneAereo = true;
                } else if (itinerario.esTerrestre()) {
                    tieneTerrestre = true;
                }
            }
        }

        return tieneAereo && tieneTerrestre;
    }


    public boolean incluyePlanConActividadEspecifica(String actividadEspecifica){
        if (actividadEspecifica == null || actividadEspecifica.trim().isEmpty() || misPlanes == null) {
            return false;
        }
        String nombreBuscado = actividadEspecifica.trim();
        for (PlanViaje planViaje : misPlanes){
            if (planViaje != null && planViaje.getMiPlan() != null
                    && planViaje.getMiPlan().getMisActividadesPlan() != null) {
                for (ActividadPlan actividadPlan : planViaje.getMiPlan().getMisActividadesPlan()){
                    if (actividadPlan != null && actividadPlan.getMiActividad() != null
                            && actividadPlan.getMiActividad().getNombre() != null
                            && actividadPlan.getMiActividad().getNombre().trim().equalsIgnoreCase(nombreBuscado)) {
                        return true;
                    }
                }
            }
        }

        return false;

    }

    public boolean usoCarroDeHotel(Hotel hotel) {
        if (hotel == null || misItinerariosTransporte == null) {
            return false;
        }
        for (ItinerarioTransporte itinerarioTransporte : misItinerariosTransporte) {
            if (itinerarioTransporte != null && itinerarioTransporte.getMiServicioTransporte() != null
                    && itinerarioTransporte.getMiServicioTransporte().getMiVehiculo() instanceof Carro) {
                Carro carro = (Carro) itinerarioTransporte.getMiServicioTransporte().getMiVehiculo();
                if (carro.getMiHotel() == hotel) {
                    return true;
                }
            }
        }
        return false;
    }

    public double costoTrayectoTipoVuelo () {
        double respuesta = 0;
        if (misItinerariosTransporte == null) {
            return respuesta;
        }
        LinkedList<ItinerarioTransporte> itinerariosContados = new LinkedList<>();
        for (ItinerarioTransporte itinerario : misItinerariosTransporte) {
            if (itinerario != null && !itinerariosContados.contains(itinerario) && itinerario.esAereo()
                    && itinerario.getMiServicioTransporte() != null) {
                itinerariosContados.add(itinerario);
                respuesta += itinerario.getMiServicioTransporte().getCosto();
            }
        }
        return respuesta;
    }

    public boolean tienePlanConAlmenos3Actividades () {
        if (misPlanes == null) {
            return false;
        }
        for (PlanViaje planViaje : misPlanes) {
            if (planViaje != null && planViaje.getMiPlan() != null
                    && planViaje.getMiPlan().getMisActividadesPlan() != null) {
                int cantidad = 0;
                LinkedList<ActividadPlan> actividadesContadas = new LinkedList<>();
                for (ActividadPlan actividad : planViaje.getMiPlan().getMisActividadesPlan()) {
                    if (actividad != null && !actividadesContadas.contains(actividad)) {
                        actividadesContadas.add(actividad);
                        cantidad++;
                    }
                }
                if (cantidad >= 3){
                    return true;
                }
            }
        }
        return false;
    }

    public int numeroTrayectos() {
        int cantidad = 0;
        if (misItinerariosTransporte == null) {
            return cantidad;
        }
        LinkedList<ItinerarioTransporte> itinerariosContados = new LinkedList<>();
        for (ItinerarioTransporte itinerario : misItinerariosTransporte) {
            if (itinerario != null && !itinerariosContados.contains(itinerario)
                    && itinerario.getMiTrayecto() != null) {
                itinerariosContados.add(itinerario);
                cantidad++;
            }
        }
        return cantidad;
    }

    public int promedioTrayectosXViaje () {
        return numeroTrayectos();
    }

    public boolean tieneTrayectoTerrestre () {
        if (misItinerariosTransporte == null) {
            return false;
        }
        for (ItinerarioTransporte itinerario : misItinerariosTransporte) {
            if (itinerario != null && itinerario.esTerrestre()){
                return true;
            }
        }
        return false;
    }

    // suma total de todos los servicios de transporte trayectos por viaje
    public double sumaCostosTrayectos () {
        double respuesta = 0;
        for (ItinerarioTransporte I : misItinerariosTransporte){
            if (I.getMiTrayecto() != null){
                for (ServicioTransporte ST : I.getMiTrayecto().getServiciosTransporte()){
                    respuesta += ST.getCosto();
                }
            }
        }
        return respuesta;
    }
}

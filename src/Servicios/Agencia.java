package Servicios;

import Modelos.*;

import java.util.LinkedList;

public class Agencia {

    private LinkedList<Cliente> clientes;
    private LinkedList<Guia> guias;
    private LinkedList<Plan> planes;
    private LinkedList<ActividadTuristica> actividadesTuristicas;
    private LinkedList<Viaje> viajes;
    private LinkedList<Hotel> hoteles;
    private LinkedList<Aerolinea> aerolineas;

    public Agencia() {
        clientes = new LinkedList<>();
        guias = new LinkedList<>();
        planes = new LinkedList<>();
        actividadesTuristicas = new LinkedList<>();
        viajes = new LinkedList<>();
        hoteles = new LinkedList<>();
        aerolineas = new LinkedList<>();
    }

    public LinkedList<Cliente> getClientes() {
        return clientes;
    }

    public LinkedList<Guia> getGuias() {
        return guias;
    }

    public LinkedList<Plan> getPlanes() {
        return planes;
    }

    public LinkedList<ActividadTuristica> getActividadesTuristicas() {
        return actividadesTuristicas;
    }

    public LinkedList<Viaje> getViajes() {
        return viajes;
    }

    public LinkedList<Hotel> getHoteles() {
        return hoteles;
    }

    public LinkedList<Aerolinea> getAerolineas() {
        return aerolineas;
    }

    // Agrega un cliente si no es nulo ni está repetido.
    public boolean agregarCliente(Cliente cliente) {
        if (cliente == null || clientes == null || clientes.contains(cliente)) {
            return false;
        }
        return clientes.add(cliente);
    }

    // Elimina un cliente de esta lista.
    public boolean eliminarCliente(Cliente cliente) {
        return cliente != null && clientes != null && clientes.remove(cliente);
    }

    // Agrega un guía si no es nulo ni está repetido.
    public boolean agregarGuia(Guia guia) {
        if (guia == null || guias == null || guias.contains(guia)) {
            return false;
        }
        return guias.add(guia);
    }

    // Elimina un guía de esta lista.
    public boolean eliminarGuia(Guia guia) {
        return guia != null && guias != null && guias.remove(guia);
    }

    // Agrega un plan si no es nulo ni está repetido.
    public boolean agregarPlan(Plan plan) {
        if (plan == null || planes == null || planes.contains(plan)) {
            return false;
        }
        return planes.add(plan);
    }

    // Elimina un plan de esta lista.
    public boolean eliminarPlan(Plan plan) {
        return plan != null && planes != null && planes.remove(plan);
    }

    // Agrega una actividad turística si no es nula ni está repetida.
    public boolean agregarActividadTuristica(ActividadTuristica actividadTuristica) {
        if (actividadTuristica == null || actividadesTuristicas == null
                || actividadesTuristicas.contains(actividadTuristica)) {
            return false;
        }
        return actividadesTuristicas.add(actividadTuristica);
    }

    // Elimina una actividad turística de esta lista.
    public boolean eliminarActividadTuristica(ActividadTuristica actividadTuristica) {
        return actividadTuristica != null && actividadesTuristicas != null
                && actividadesTuristicas.remove(actividadTuristica);
    }

    // Agrega un viaje si no es nulo ni está repetido.
    public boolean agregarViaje(Viaje viaje) {
        if (viaje == null || viajes == null || viajes.contains(viaje)) {
            return false;
        }
        return viajes.add(viaje);
    }

    // Elimina un viaje de esta lista.
    public boolean eliminarViaje(Viaje viaje) {
        return viaje != null && viajes != null && viajes.remove(viaje);
    }

    // Agrega un hotel si no es nulo ni está repetido.
    public boolean agregarHotel(Hotel hotel) {
        if (hotel == null || hoteles == null || hoteles.contains(hotel)) {
            return false;
        }
        return hoteles.add(hotel);
    }

    // Elimina un hotel de esta lista.
    public boolean eliminarHotel(Hotel hotel) {
        return hotel != null && hoteles != null && hoteles.remove(hotel);
    }

    // Agrega una aerolínea si no es nula ni está repetida.
    public boolean agregarAerolinea(Aerolinea aerolinea) {
        if (aerolinea == null || aerolineas == null || aerolineas.contains(aerolinea)) {
            return false;
        }
        return aerolineas.add(aerolinea);
    }

    // Elimina una aerolínea de esta lista.
    public boolean eliminarAerolinea(Aerolinea aerolinea) {
        return aerolinea != null && aerolineas != null && aerolineas.remove(aerolinea);
    }

    // Calcula el promedio de actividades de los planes en todos los viajes aéreos y terrestres.
    public double promedioActividadesPorPlanEnViajesAereosYTerrestres() {
        int totalActividades = 0;
        int cantidadPlanesConsiderados = 0;

        if (viajes != null) {
            for (Viaje viaje : viajes) {
                if (viaje == null || !viaje.esTerrestreYAereo() || viaje.getMisPlanes() == null) {
                    continue;
                }
                for (PlanViaje planViaje : viaje.getMisPlanes()) {
                    if (planViaje == null || planViaje.getMiPlan() == null) {
                        continue;
                    }
                    if (planViaje.getMiPlan().getMisActividadesPlan() != null) {
                        totalActividades += planViaje.getMiPlan().getMisActividadesPlan().size();
                    }
                    cantidadPlanesConsiderados++;
                }
            }
        }

        if (cantidadPlanesConsiderados == 0) {
            throw new IllegalArgumentException("No hay planes de viaje que cumplan los criterios para calcular el promedio.");
        }
        return (double) totalActividades / cantidadPlanesConsiderados;
    }

    // Busca el costo mínimo de los servicios de la aerolínea cuyo nombre coincide.
    public double minimoCostoParaAerolinea(String nombreAerolinea) {
        if (nombreAerolinea == null || nombreAerolinea.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la aerolínea no puede estar vacío.");
        }

        String nombreBuscado = nombreAerolinea.trim();
        if (aerolineas != null) {
            for (Aerolinea aerolinea : aerolineas) {
                if (aerolinea != null && aerolinea.getNombre() != null
                        && aerolinea.getNombre().trim().equalsIgnoreCase(nombreBuscado)) {
                    return aerolinea.minimoCostoXTrayecto();
                }
            }
        }
        throw new IllegalArgumentException("No existe una aerolínea con el nombre indicado.");
    }

    // Cuenta los viajes que incluyen la actividad y usan carros de hoteles con menos habitaciones.
    public int cantidadViajesConActividadYCarroDeHotelConMenosHabitaciones(String nombreActividad) {
        if (nombreActividad == null || nombreActividad.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la actividad no puede estar vacío.");
        }
        LinkedList<Hotel> hotelesConMenosHabitaciones = buscarHotelesConMenosHabitaciones();
        int cantidadViajes = 0;

        if (viajes == null) {
            return cantidadViajes;
        }
        for (Viaje viaje : viajes) {
            if (viaje == null || !viaje.incluyePlanConActividadEspecifica(nombreActividad)) {
                continue;
            }
            for (Hotel hotel : hotelesConMenosHabitaciones) {
                if (viaje.usoCarroDeHotel(hotel)) {
                    cantidadViajes++;
                    break;
                }
            }
        }
        return cantidadViajes;
    }

    private LinkedList<Hotel> buscarHotelesConMenosHabitaciones() {
        LinkedList<Hotel> hotelesConMenosHabitaciones = new LinkedList<>();
        int menorCantidadHabitaciones = Integer.MAX_VALUE;

        if (hoteles != null) {
            for (Hotel hotel : hoteles) {
                if (hotel == null) {
                    continue;
                }
                int cantidadHabitaciones = hotel.numeroHabitaciones();
                if (cantidadHabitaciones < menorCantidadHabitaciones) {
                    hotelesConMenosHabitaciones.clear();
                    hotelesConMenosHabitaciones.add(hotel);
                    menorCantidadHabitaciones = cantidadHabitaciones;
                } else if (cantidadHabitaciones == menorCantidadHabitaciones) {
                    hotelesConMenosHabitaciones.add(hotel);
                }
            }
        }
        if (hotelesConMenosHabitaciones.isEmpty()) {
            throw new IllegalArgumentException("No hay hoteles registrados para comparar sus habitaciones.");
        }
        return hotelesConMenosHabitaciones;
    }

    // Costo de todos los trayectos aereos X cliente especifico

    public double costoTrayectosAereoDeCliente (int idCliente){
        double respuesta = 0;
        for (Cliente C : clientes){
            try {
                if (C.getId() == idCliente){
                    respuesta = C.costoTrayectosAereoXCliente();
                }
            }catch (Exception e){
                System.out.println("No encontramos el ID de ese cliente");
            }
        }
        return respuesta;
    }

    // Lista de hoteles que tienen habitaciones resevadas en viajes que incluyen un plan con almenos 3 actividades, requerimento 5.

    public LinkedList<Hotel> hotelesConViaje3Actividades() {
        LinkedList<Hotel> misHoteles = new LinkedList<>();
        for (Hotel H : hoteles){
            if (H != null && H.tieneHabitacionReservadaEnViajeCon3Actividades()){
                misHoteles.add(H);
            }
        }
        return misHoteles;
    }

    // Promedio trayectos por viaje para clientes que han realizado más de un viaje.



    public int promedioTrayectosXViajeParaClienteConMasDeUnViaje () {
        int suma = 0;
        int cantidad = 0;

        for (Cliente C : clientes) {
            if (C != null && C.clienteTieneMasDeUnViaje()){
                for (RegistroViaje RV : C.getMisViajes()){
                    if (RV.getMiViaje() != null){
                        suma += RV.getMiViaje().promedioTrayectosXViaje();
                        cantidad++;
                    }
                }
            }
        }
        return suma / cantidad;
    }

    // Máximo número de actividades en un plan para viajes que tienen al menos un
    //trayecto terrestre.

    public int maximoActividadesPlanViajeConTrayectoTerrestre () {
        int respuesta = 0;
        int maximo = Integer.MIN_VALUE;

        for (Plan P : planes){
            if (P.cantidadActividadesPlanConViajeTrayectoTerrestre() > maximo){
                respuesta = P.cantidadActividadesPlanConViajeTrayectoTerrestre();
                maximo = P.cantidadActividadesPlanConViajeTrayectoTerrestre();
            }
        }

        return respuesta;
    }

    // Conteo de clientes que han utilizado una aerolínea específica y han realizado al
    //menos una actividad en un municipio específico.

    public int conteoClientesAerolineaYActividad (String nombreMunicipio, String nombreAerolinea){
        int cantidad = 0;
        for (Cliente C : clientes){
             if (C.hizoActividadEnMunicipioEspecifico(nombreMunicipio) && C.usoAerolinea(nombreAerolinea)){
                 cantidad++;
             }
        }
        return cantidad;
    }

    // Suma total de costos de todos los servicios de transporte (trayectos) para un viaje
    // específico.

    public double costoTrayectosViajeEspecifico (int idViaje){
        double respuesta = 0;
        for (Viaje V : viajes){
            try {
                if (V.getId() == idViaje){
                    respuesta = V.sumaCostosTrayectos();
                }
            }catch (Exception e){
                System.out.println("El ID del viaje no existe");
            }
        }
        return respuesta;
    }

    // Requerimiento 10: planes con una actividad específica contratados por clientes con más de un viaje.

    public LinkedList<Plan> planesConActividadYClienteConMasDeUnViaje (String nombreActividad){
        LinkedList<Plan> misPlanes = new LinkedList<>();
        for (Plan P : planes){
            if (P != null && P.tieneActividad(nombreActividad) && P.fueContratadoPorClienteConMasDeUnViaje()){
                misPlanes.add(P);
            }
        }
        return misPlanes;
    }

    // Requerimiento 11: promedio de habitaciones reservadas por hotel en viajes con trayecto aéreo y terrestre.

    public double promedioHabitacionesReservadasXHotel (){
        int suma = 0;
        int cantidadHoteles = 0;
        for (Hotel H : hoteles){
            if (H != null){
                int reservadas = H.habitacionesReservadasEnViajesAereosYTerrestres();
                if (reservadas > 0){
                    suma += reservadas;
                    cantidadHoteles++;
                }
            }
        }
        if (cantidadHoteles == 0){
            return 0;
        }
        return (double) suma / cantidadHoteles;
    }

    // Requerimiento 12: cantidad de carros diferentes que usó el cliente con más viajes.

    public int carrosDiferentesClienteConMasViajes (){
        Cliente clienteMasViajes = null;
        for (Cliente C : clientes){
            if (C != null && (clienteMasViajes == null || C.cantidadViajes() > clienteMasViajes.cantidadViajes())){
                clienteMasViajes = C;
            }
        }
        if (clienteMasViajes == null){
            return 0;
        }
        return clienteMasViajes.cantidadCarrosDiferentes();
    }
}

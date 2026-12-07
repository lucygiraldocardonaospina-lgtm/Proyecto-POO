package Servicios;

import Modelos.*;

import java.util.LinkedList;
import java.util.NoSuchElementException;


public class Agencia {

    private LinkedList<Cliente> clientes;
    private LinkedList<Guia> guias;
    private LinkedList<Municipio> municipios;
    private LinkedList<Habitacion> habitaciones;
    private LinkedList<Plan> planes;
    private LinkedList<ActividadTuristica> actividadesTuristicas;
    private LinkedList<Viaje> viajes;
    private LinkedList<Hotel> hoteles;
    private LinkedList<Aerolinea> aerolineas;

    public Agencia() {
        clientes = new LinkedList<>();
        guias = new LinkedList<>();
        municipios = new LinkedList<>();
        habitaciones = new LinkedList<>();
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

    public LinkedList<Municipio> getMunicipios() {
        return municipios;
    }

    public LinkedList<Habitacion> getHabitaciones() {
        return habitaciones;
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
        if (cliente == null || clientes == null || clientes.contains(cliente)
                || buscarClientePorId(cliente.getId()) != null
                || documentoClienteEnUso(cliente.getDocumento(), null)) {
            return false;
        }
        return clientes.add(cliente);
    }

    // Elimina un cliente de esta lista.
    public boolean eliminarCliente(Cliente cliente) {
        return cliente != null && clientes != null && clientes.remove(cliente);
    }

    public LinkedList<Cliente> listarClientes() {
        return new LinkedList<>(clientes);
    }

    public Cliente buscarClientePorId(int id) {
        for (Cliente cliente : clientes) {
            if (cliente != null && cliente.getId() == id) {
                return cliente;
            }
        }
        return null;
    }

    public Cliente buscarClientePorDocumento(String documento) {
        if (documento == null) {
            return null;
        }
        for (Cliente cliente : clientes) {
            if (cliente != null && documento.equalsIgnoreCase(cliente.getDocumento())) {
                return cliente;
            }
        }
        return null;
    }

    public boolean actualizarCliente(Cliente clienteActualizado) {
        if (clienteActualizado == null) {
            return false;
        }
        Cliente existente = buscarClientePorId(clienteActualizado.getId());
        if (existente == null || documentoClienteEnUso(clienteActualizado.getDocumento(), existente)) {
            return false;
        }
        existente.setDocumento(clienteActualizado.getDocumento());
        existente.setNombre(clienteActualizado.getNombre());
        existente.setCorreo(clienteActualizado.getCorreo());
        existente.setTelefono(clienteActualizado.getTelefono());
        existente.setContrasena(clienteActualizado.getContrasena());
        existente.setDireccion(clienteActualizado.getDireccion());
        return true;
    }

    public boolean eliminarClientePorId(int id) {
        Cliente cliente = buscarClientePorId(id);
        return cliente != null && eliminarCliente(cliente);
    }

    private boolean documentoClienteEnUso(String documento, Cliente excluido) {
        if (documento == null) {
            return false;
        }
        for (Cliente cliente : clientes) {
            if (cliente != null && cliente != excluido
                    && documento.equalsIgnoreCase(cliente.getDocumento())) {
                return true;
            }
        }
        return false;
    }

    // Agrega un guía si no es nulo ni está repetido.
    public boolean agregarGuia(Guia guia) {
        if (guia == null || guias == null || guias.contains(guia)
                || buscarGuiaPorId(guia.getId()) != null
                || documentoGuiaEnUso(guia.getDocumento(), null)) {
            return false;
        }
        return guias.add(guia);
    }

    // Elimina un guía de esta lista.
    public boolean eliminarGuia(Guia guia) {
        return guia != null && guias != null && guias.remove(guia);
    }

    public LinkedList<Guia> listarGuias() {
        return new LinkedList<>(guias);
    }

    public Guia buscarGuiaPorId(int id) {
        for (Guia guia : guias) {
            if (guia != null && guia.getId() == id) {
                return guia;
            }
        }
        return null;
    }

    public Guia buscarGuiaPorDocumento(String documento) {
        if (documento == null) {
            return null;
        }
        for (Guia guia : guias) {
            if (guia != null && documento.equalsIgnoreCase(guia.getDocumento())) {
                return guia;
            }
        }
        return null;
    }

    public boolean actualizarGuia(Guia guiaActualizado) {
        if (guiaActualizado == null) {
            return false;
        }
        Guia existente = buscarGuiaPorId(guiaActualizado.getId());
        if (existente == null || documentoGuiaEnUso(guiaActualizado.getDocumento(), existente)) {
            return false;
        }
        existente.setDocumento(guiaActualizado.getDocumento());
        existente.setNombre(guiaActualizado.getNombre());
        existente.setCorreo(guiaActualizado.getCorreo());
        existente.setTelefono(guiaActualizado.getTelefono());
        existente.setContrasena(guiaActualizado.getContrasena());
        existente.setLicencia(guiaActualizado.getLicencia());
        existente.setIdiomas(guiaActualizado.getIdiomas());
        return true;
    }

    public boolean eliminarGuiaPorId(int id) {
        Guia guia = buscarGuiaPorId(id);
        return guia != null && eliminarGuia(guia);
    }

    private boolean documentoGuiaEnUso(String documento, Guia excluido) {
        if (documento == null) {
            return false;
        }
        for (Guia guia : guias) {
            if (guia != null && guia != excluido
                    && documento.equalsIgnoreCase(guia.getDocumento())) {
                return true;
            }
        }
        return false;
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
        if (hotel == null || hoteles == null || hoteles.contains(hotel) || hotel.getMiMunicipio() == null
                || buscarHotelPorId(hotel.getId()) != null) {
            return false;
        }
        Municipio municipio = buscarMunicipioPorId(hotel.getMiMunicipio().getId());
        if (municipio == null || municipio.getMisHoteles() == null || !hoteles.add(hotel)) {
            return false;
        }
        hotel.setMiMunicipio(municipio);
        if (!municipio.getMisHoteles().contains(hotel)) {
            municipio.agregarHotel(hotel);
        }
        return true;
    }

    // Elimina un hotel de esta lista.
    public boolean eliminarHotel(Hotel hotel) {
        if (hotel == null || hoteles == null || !hoteles.contains(hotel) || hotel.getMisHabitaciones() != null
                && !hotel.getMisHabitaciones().isEmpty()) {
            return false;
        }
        if (hotel.getMiMunicipio() != null && hotel.getMiMunicipio().getMisHoteles() != null) {
            hotel.getMiMunicipio().eliminarHotel(hotel);
        }
        return hoteles.remove(hotel);
    }

    public LinkedList<Municipio> listarMunicipios() {
        return new LinkedList<>(municipios);
    }

    public Municipio buscarMunicipioPorId(int id) {
        for (Municipio municipio : municipios) {
            if (municipio != null && municipio.getId() == id) {
                return municipio;
            }
        }
        return null;
    }

    public boolean agregarMunicipio(Municipio municipio) {
        if (municipio == null || municipios == null || buscarMunicipioPorId(municipio.getId()) != null) {
            return false;
        }
        return municipios.add(municipio);
    }

    public boolean actualizarMunicipio(Municipio municipioActualizado) {
        if (municipioActualizado == null) {
            return false;
        }
        Municipio existente = buscarMunicipioPorId(municipioActualizado.getId());
        if (existente == null) {
            return false;
        }
        existente.setNombre(municipioActualizado.getNombre());
        existente.setDepartamento(municipioActualizado.getDepartamento());
        return true;
    }

    public boolean eliminarMunicipioPorId(int id) {
        Municipio municipio = buscarMunicipioPorId(id);
        if (municipio == null || municipio.getMisHoteles() != null && !municipio.getMisHoteles().isEmpty()) {
            return false;
        }
        return municipios.remove(municipio);
    }

    public LinkedList<Hotel> listarHoteles() {
        return new LinkedList<>(hoteles);
    }

    public Hotel buscarHotelPorId(int id) {
        for (Hotel hotel : hoteles) {
            if (hotel != null && hotel.getId() == id) {
                return hotel;
            }
        }
        return null;
    }

    public boolean actualizarHotel(Hotel hotelActualizado) {
        if (hotelActualizado == null || hotelActualizado.getMiMunicipio() == null) {
            return false;
        }
        Hotel existente = buscarHotelPorId(hotelActualizado.getId());
        Municipio municipio = buscarMunicipioPorId(hotelActualizado.getMiMunicipio().getId());
        if (existente == null || municipio == null) {
            return false;
        }
        existente.setNombre(hotelActualizado.getNombre());
        existente.setDireccion(hotelActualizado.getDireccion());
        existente.setEstrellas(hotelActualizado.getEstrellas());
        return asociarHotelAMunicipio(existente.getId(), municipio.getId());
    }

    public boolean asociarHotelAMunicipio(int idHotel, int idMunicipio) {
        Hotel hotel = buscarHotelPorId(idHotel);
        Municipio nuevoMunicipio = buscarMunicipioPorId(idMunicipio);
        if (hotel == null || nuevoMunicipio == null || nuevoMunicipio.getMisHoteles() == null) {
            return false;
        }
        Municipio municipioAnterior = hotel.getMiMunicipio();
        if (municipioAnterior != null && municipioAnterior != nuevoMunicipio) {
            municipioAnterior.eliminarHotel(hotel);
        }
        hotel.setMiMunicipio(nuevoMunicipio);
        return nuevoMunicipio.getMisHoteles().contains(hotel) || nuevoMunicipio.agregarHotel(hotel);
    }

    public boolean eliminarHotelPorId(int id) {
        Hotel hotel = buscarHotelPorId(id);
        return hotel != null && eliminarHotel(hotel);
    }

    public LinkedList<Habitacion> listarHabitaciones() {
        return new LinkedList<>(habitaciones);
    }

    public Habitacion buscarHabitacionPorId(int id) {
        for (Habitacion habitacion : habitaciones) {
            if (habitacion != null && habitacion.getId() == id) {
                return habitacion;
            }
        }
        return null;
    }

    public boolean agregarHabitacion(Habitacion habitacion) {
        if (habitacion == null || habitacion.getMiHotel() == null
                || buscarHabitacionPorId(habitacion.getId()) != null) {
            return false;
        }
        Hotel hotel = buscarHotelPorId(habitacion.getMiHotel().getId());
        if (hotel == null || !hotel.agregarHabitacion(habitacion)) {
            return false;
        }
        return habitaciones.add(habitacion);
    }

    public boolean actualizarHabitacion(Habitacion habitacionActualizada) {
        if (habitacionActualizada == null || habitacionActualizada.getMiHotel() == null) {
            return false;
        }
        Habitacion existente = buscarHabitacionPorId(habitacionActualizada.getId());
        Hotel nuevoHotel = buscarHotelPorId(habitacionActualizada.getMiHotel().getId());
        if (existente == null || nuevoHotel == null || nuevoHotel.getMisHabitaciones() == null) {
            return false;
        }
        Hotel hotelAnterior = existente.getMiHotel();
        existente.setNumero(habitacionActualizada.getNumero());
        existente.setTipo(habitacionActualizada.getTipo());
        existente.setCapacidad(habitacionActualizada.getCapacidad());
        existente.setPrecioNoche(habitacionActualizada.getPrecioNoche());
        if (hotelAnterior != nuevoHotel) {
            if (hotelAnterior != null) {
                hotelAnterior.eliminarHabitacion(existente);
            }
            existente.setMiHotel(nuevoHotel);
            return nuevoHotel.getMisHabitaciones().contains(existente)
                    || nuevoHotel.agregarHabitacion(existente);
        }
        return true;
    }

    public boolean asociarHabitacionAHotel(int idHabitacion, int idHotel) {
        Habitacion habitacion = buscarHabitacionPorId(idHabitacion);
        Hotel hotel = buscarHotelPorId(idHotel);
        if (habitacion == null || hotel == null || hotel.getMisHabitaciones() == null) {
            return false;
        }
        Hotel hotelAnterior = habitacion.getMiHotel();
        if (hotelAnterior != null && hotelAnterior != hotel) {
            hotelAnterior.eliminarHabitacion(habitacion);
        }
        habitacion.setMiHotel(hotel);
        return hotel.getMisHabitaciones().contains(habitacion) || hotel.agregarHabitacion(habitacion);
    }

    public boolean eliminarHabitacionPorId(int id) {
        Habitacion habitacion = buscarHabitacionPorId(id);
        if (habitacion == null || habitacion.getMisReservasHabitacion() != null
                && !habitacion.getMisReservasHabitacion().isEmpty()) {
            return false;
        }
        if (habitacion.getMiHotel() != null) {
            habitacion.getMiHotel().eliminarHabitacion(habitacion);
        }
        return habitaciones.remove(habitacion);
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
        LinkedList<Viaje> viajesConsiderados = new LinkedList<>();

        if (viajes != null) {
            for (Viaje viaje : viajes) {
                if (viaje != null && !viajesConsiderados.contains(viaje)
                        && viaje.esTerrestreYAereo() && viaje.getMisPlanes() != null) {
                    viajesConsiderados.add(viaje);
                    LinkedList<PlanViaje> planesConsiderados = new LinkedList<>();
                    for (PlanViaje planViaje : viaje.getMisPlanes()) {
                        if (planViaje != null && !planesConsiderados.contains(planViaje)
                                && planViaje.getMiPlan() != null) {
                            planesConsiderados.add(planViaje);
                            LinkedList<ActividadPlan> actividades = planViaje.getMiPlan().getMisActividadesPlan();
                            if (actividades != null) {
                                LinkedList<ActividadPlan> actividadesContadas = new LinkedList<>();
                                for (ActividadPlan actividad : actividades) {
                                    if (actividad != null && !actividadesContadas.contains(actividad)) {
                                        actividadesContadas.add(actividad);
                                        totalActividades++;
                                    }
                                }
                                cantidadPlanesConsiderados++;
                            }
                        }
                    }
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
        throw new NoSuchElementException("No existe una aerolínea con el nombre indicado.");
    }

    // Cuenta los viajes que incluyen la actividad y usan carros de hoteles con menos habitaciones.
    public int cantidadViajesConActividadYCarroDeHotelConMenosHabitaciones(String nombreActividad) {
        if (nombreActividad == null || nombreActividad.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la actividad no puede estar vacío.");
        }
        LinkedList<Hotel> hotelesConMenosHabitaciones = buscarHotelesConMenosHabitaciones();
        if (hotelesConMenosHabitaciones.isEmpty()) {
            return 0;
        }
        int cantidadViajes = 0;
        LinkedList<Viaje> viajesContados = new LinkedList<>();

        if (viajes == null) {
            return cantidadViajes;
        }
        for (Viaje viaje : viajes) {
            if (viaje != null && !viajesContados.contains(viaje)
                    && viaje.incluyePlanConActividadEspecifica(nombreActividad)) {
                viajesContados.add(viaje);
                boolean usaCarroDeHotel = false;
                for (Hotel hotel : hotelesConMenosHabitaciones) {
                    if (!usaCarroDeHotel && viaje.usoCarroDeHotel(hotel)) {
                        usaCarroDeHotel = true;
                    }
                }
                if (usaCarroDeHotel) {
                    cantidadViajes++;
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
                if (hotel != null) {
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
        }
        return hotelesConMenosHabitaciones;
    }

    // Costo de todos los trayectos aereos X cliente especifico

    public double costoTrayectosAereoDeCliente (int idCliente){
        if (clientes != null) {
            for (Cliente cliente : clientes) {
                if (cliente != null && cliente.getId() == idCliente) {
                    return cliente.costoTrayectosAereoXCliente();
                }
            }
        }
        throw new NoSuchElementException("No existe un cliente con el ID indicado.");
    }

    // Lista de hoteles que tienen habitaciones resevadas en viajes que incluyen un plan con almenos 3 actividades, requerimento 5.

    public LinkedList<Hotel> hotelesConViaje3Actividades() {
        LinkedList<Hotel> misHoteles = new LinkedList<>();
        LinkedList<Integer> idsHotelesIncluidos = new LinkedList<>();
        if (hoteles == null) {
            return misHoteles;
        }
        for (Hotel hotel : hoteles) {
            if (hotel != null && !idsHotelesIncluidos.contains(hotel.getId())
                    && hotel.tieneHabitacionReservadaEnViajeCon3Actividades()) {
                idsHotelesIncluidos.add(hotel.getId());
                misHoteles.add(hotel);
            }
        }
        return misHoteles;
    }

    // Promedio trayectos por viaje para clientes que han realizado más de un viaje.



    public double promedioTrayectosXViajeParaClienteConMasDeUnViaje () {
        double suma = 0;
        int cantidad = 0;

        if (clientes != null) {
            for (Cliente cliente : clientes) {
                if (cliente != null && cliente.clienteTieneMasDeUnViaje()
                        && cliente.getMisViajes() != null) {
                    LinkedList<Viaje> viajesDelCliente = new LinkedList<>();
                    for (RegistroViaje registro : cliente.getMisViajes()) {
                        if (registro != null && registro.getMiViaje() != null
                                && !viajesDelCliente.contains(registro.getMiViaje())) {
                            viajesDelCliente.add(registro.getMiViaje());
                            suma += registro.getMiViaje().numeroTrayectos();
                            cantidad++;
                        }
                    }
                }
            }
        }
        if (cantidad == 0) {
            throw new IllegalStateException("No hay viajes de clientes con más de un viaje para calcular el promedio.");
        }
        return suma / cantidad;
    }

    // Máximo número de actividades en un plan para viajes que tienen al menos un
    //trayecto terrestre.

    public int maximoActividadesPlanViajeConTrayectoTerrestre () {
        int respuesta = 0;
        if (planes != null) {
            for (Plan plan : planes) {
                if (plan != null) {
                    respuesta = Math.max(respuesta, plan.cantidadActividadesPlanConViajeTrayectoTerrestre());
                }
            }
        }
        return respuesta;
    }

    // Conteo de clientes que han utilizado una aerolínea específica y han realizado al
    //menos una actividad en un municipio específico.

    public int conteoClientesAerolineaYActividad (String nombreMunicipio, String nombreAerolinea){
        if (nombreMunicipio == null || nombreMunicipio.trim().isEmpty()
                 || nombreAerolinea == null || nombreAerolinea.trim().isEmpty()) {
             throw new IllegalArgumentException("Los nombres del municipio y de la aerolínea no pueden estar vacíos.");
        }
        int cantidad = 0;
        LinkedList<Integer> clientesContados = new LinkedList<>();
        if (clientes != null) {
             for (Cliente cliente : clientes) {
                 if (cliente != null && !clientesContados.contains(cliente.getId())
                         && cliente.hizoActividadEnMunicipioEspecifico(nombreMunicipio)
                         && cliente.usoAerolinea(nombreAerolinea)) {
                     clientesContados.add(cliente.getId());
                     cantidad++;
                 }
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

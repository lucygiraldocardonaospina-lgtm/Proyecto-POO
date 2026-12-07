package Vistas;

import Modelos.ActividadPlan;
import Modelos.Cliente;
import Modelos.Habitacion;
import Modelos.Hotel;
import Modelos.ItinerarioTransporte;
import Modelos.Plan;
import Modelos.PlanViaje;
import Modelos.RegistroViaje;
import Modelos.ReservaHabitacion;
import Modelos.ServicioTransporte;
import Modelos.Trayecto;
import Modelos.Viaje;
import Servicios.Agencia;

import java.time.LocalDate;
import java.util.LinkedList;

public class VistaViajes {
    private final Agencia agencia;

    public VistaViajes(Agencia agencia) {
        this.agencia = agencia;
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n--- Gestión de Viajes e Itinerarios ---");
            System.out.println("1. Crear viaje");
            System.out.println("2. Listar viajes");
            System.out.println("3. Editar viaje");
            System.out.println("4. Eliminar viaje");
            System.out.println("5. Registrar cliente en viaje");
            System.out.println("6. Asociar plan al viaje");
            System.out.println("7. Agregar trayecto al itinerario");
            System.out.println("8. Reservar habitación para un trayecto");
            System.out.println("9. Retirar trayecto del itinerario");
            System.out.println("10. Cancelar reserva de habitación");
            System.out.println("11. Ver detalle, viajeros, planes e itinerario");
            System.out.println("12. Retirar cliente del viaje");
            System.out.println("13. Retirar plan del viaje");
            System.out.println("0. Volver");
            opcion = leerOpcion(0, 13);
            if (opcion == 1) {
                crearViaje();
            } else if (opcion == 2) {
                listarViajes();
            } else if (opcion == 3) {
                editarViaje();
            } else if (opcion == 4) {
                eliminarViaje();
            } else if (opcion == 5) {
                registrarCliente();
            } else if (opcion == 6) {
                asociarPlan();
            } else if (opcion == 7) {
                agregarTrayecto();
            } else if (opcion == 8) {
                reservarHabitacion();
            } else if (opcion == 9) {
                eliminarItinerario();
            } else if (opcion == 10) {
                cancelarReserva();
            } else if (opcion == 11) {
                verDetalleViaje();
            } else if (opcion == 12) {
                retirarCliente();
            } else if (opcion == 13) {
                retirarPlan();
            }
        } while (opcion != 0);
    }

    private void crearViaje() {
        int id = leerIdNuevo("ID del viaje: ");
        LocalDate inicio = ConsolaUtils.leerFecha("Fecha de inicio (AAAA-MM-DD): ");
        LocalDate fin = ConsolaUtils.leerFecha("Fecha de finalización (AAAA-MM-DD): ");
        if (fin.isBefore(inicio)) {
            System.out.println("La fecha final no puede ser anterior a la fecha inicial.");
            return;
        }
        Viaje viaje = new Viaje(id, ConsolaUtils.leerTexto("Nombre: "), inicio, fin);
        System.out.println(agencia.agregarViaje(viaje) ? "Viaje creado." : "No se pudo crear el viaje.");
    }

    private void listarViajes() {
        LinkedList<Viaje> viajes = agencia.getViajes();
        if (viajes == null || viajes.isEmpty()) {
            System.out.println("No hay viajes registrados.");
            return;
        }
        for (Viaje viaje : viajes) {
            if (viaje != null) {
                int clientes = viaje.getMisRegistroViajes() == null ? 0 : viaje.getMisRegistroViajes().size();
                int planes = viaje.getMisPlanes() == null ? 0 : viaje.getMisPlanes().size();
                int trayectos = viaje.getMisItinerariosTransporte() == null
                        ? 0 : viaje.getMisItinerariosTransporte().size();
                System.out.printf("ID: %d | %s | %s a %s | Clientes: %d | Planes: %d | Trayectos: %d%n",
                        viaje.getId(), viaje.getNombre(), viaje.getFechaInicio(), viaje.getFechaFin(),
                        clientes, planes, trayectos);
            }
        }
    }

    private void editarViaje() {
        Viaje viaje = seleccionarViaje();
        if (viaje == null) {
            return;
        }
        LocalDate inicio = ConsolaUtils.leerFecha("Fecha de inicio (AAAA-MM-DD): ");
        LocalDate fin = ConsolaUtils.leerFecha("Fecha de finalización (AAAA-MM-DD): ");
        if (fin.isBefore(inicio)) {
            System.out.println("La fecha final no puede ser anterior a la fecha inicial.");
            return;
        }
        viaje.setNombre(ConsolaUtils.leerTexto("Nombre: "));
        viaje.setFechaInicio(inicio);
        viaje.setFechaFin(fin);
        System.out.println("Viaje actualizado.");
    }

    private void eliminarViaje() {
        Viaje viaje = seleccionarViaje();
        if (viaje == null) {
            return;
        }
        boolean asociado = viaje.getMisRegistroViajes() != null && !viaje.getMisRegistroViajes().isEmpty();
        asociado = asociado || viaje.getMisPlanes() != null && !viaje.getMisPlanes().isEmpty();
        asociado = asociado || viaje.getMisItinerariosTransporte() != null
                && !viaje.getMisItinerariosTransporte().isEmpty();
        if (asociado) {
            System.out.println("No se puede eliminar: primero retire o reasigne sus clientes, planes y trayectos.");
            return;
        }
        System.out.println(agencia.eliminarViaje(viaje) ? "Viaje eliminado." : "No se pudo eliminar el viaje.");
    }

    private void registrarCliente() {
        Viaje viaje = seleccionarViaje();
        if (viaje == null) {
            return;
        }
        LinkedList<Cliente> clientes = agencia.getClientes();
        if (clientes == null || clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        listarClientes();
        int idCliente = ConsolaUtils.leerEntero("ID del cliente: ");
        Cliente cliente = agencia.buscarClientePorId(idCliente);
        if (cliente == null) {
            System.out.println("No existe un cliente con ese ID.");
            return;
        }
        if (viaje.getMisRegistroViajes() == null) {
            viaje.setMisRegistroViajes(new LinkedList<RegistroViaje>());
        }
        if (cliente.getMisViajes() == null) {
            cliente.setMisViajes(new LinkedList<RegistroViaje>());
        }
        for (RegistroViaje registro : viaje.getMisRegistroViajes()) {
            if (registro != null && registro.getMiCliente() == cliente) {
                System.out.println("El cliente ya está registrado en este viaje.");
                return;
            }
        }
        int id = leerIdRegistroNuevo();
        RegistroViaje registro = new RegistroViaje(id, ConsolaUtils.leerFecha("Fecha de registro (AAAA-MM-DD): "),
                ConsolaUtils.leerBoolean("¿Es titular? (S/N): "), leerPositivo("Número de personas: "));
        registro.setMiCliente(cliente);
        registro.setMiViaje(viaje);
        viaje.agregarRegistroViaje(registro);
        cliente.agregarRegistroViaje(registro);
        System.out.println("Cliente registrado en el viaje.");
    }

    private void asociarPlan() {
        Viaje viaje = seleccionarViaje();
        if (viaje == null) {
            return;
        }
        LinkedList<Plan> planes = agencia.getPlanes();
        if (planes == null || planes.isEmpty()) {
            System.out.println("No hay planes registrados.");
            return;
        }
        listarPlanes();
        Plan plan = buscarPlan(ConsolaUtils.leerEntero("ID del plan: "));
        if (plan == null) {
            System.out.println("No existe un plan con ese ID.");
            return;
        }
        if (viaje.getMisPlanes() == null) {
            viaje.setMisPlanes(new LinkedList<PlanViaje>());
        }
        for (PlanViaje planViaje : viaje.getMisPlanes()) {
            if (planViaje != null && planViaje.getMiPlan() == plan) {
                System.out.println("El plan ya está asociado a este viaje.");
                return;
            }
        }
        if (plan.getMisPlanesViaje() == null) {
            plan.setMisPlanesViaje(new LinkedList<PlanViaje>());
        }
        int id = leerIdPlanViajeNuevo();
        PlanViaje asociacion = new PlanViaje(id, ConsolaUtils.leerFecha("Fecha de adquisición (AAAA-MM-DD): "),
                leerNoNegativo("Precio del plan: "));
        asociacion.setMiPlan(plan);
        asociacion.setMiViaje(viaje);
        viaje.agregarPlanViaje(asociacion);
        plan.agregarPlanViaje(asociacion);
        System.out.println("Plan asociado al viaje.");
    }

    private void agregarTrayecto() {
        Viaje viaje = seleccionarViaje();
        if (viaje == null) {
            return;
        }
        LinkedList<Trayecto> trayectos = obtenerTrayectos();
        if (trayectos.isEmpty()) {
            System.out.println("No hay trayectos registrados. Créelos primero en Gestión de Transporte.");
            return;
        }
        listarTrayectos(trayectos);
        int idTrayecto = ConsolaUtils.leerEntero("ID del trayecto: ");
        Trayecto trayecto = buscarTrayecto(trayectos, idTrayecto);
        if (trayecto == null) {
            System.out.println("No existe un trayecto con ese ID.");
            return;
        }
        LinkedList<ServicioTransporte> servicios = trayecto.getServiciosTransporte();
        if (servicios == null || servicios.isEmpty()) {
            System.out.println("El trayecto no tiene servicios de transporte asociados.");
            return;
        }
        listarServicios(servicios);
        int idServicio = ConsolaUtils.leerEntero("ID del servicio: ");
        ServicioTransporte servicio = buscarServicio(servicios, idServicio);
        if (servicio == null) {
            System.out.println("No existe un servicio de ese trayecto con ese ID.");
            return;
        }
        if (viaje.getMisItinerariosTransporte() == null) {
            viaje.setMisItinerariosTransporte(new LinkedList<ItinerarioTransporte>());
        }
        int id = leerIdItinerarioNuevo(viaje);
        int orden = leerPositivo("Orden del trayecto en el itinerario: ");
        ItinerarioTransporte itinerario = new ItinerarioTransporte(id, orden, viaje, trayecto, servicio);
        viaje.agregarItinerarioTransporte(itinerario);
        trayecto.agregarItinerarioTransporte(itinerario);
        servicio.agregarItinerarioTransporte(itinerario);
        System.out.println("Trayecto agregado al itinerario del viaje.");
    }

    private void reservarHabitacion() {
        Viaje viaje = seleccionarViaje();
        if (viaje == null) {
            return;
        }
        if (viaje.getMisItinerariosTransporte() == null || viaje.getMisItinerariosTransporte().isEmpty()) {
            System.out.println("El viaje no tiene trayectos en el itinerario; agregue uno antes de reservar.");
            return;
        }
        listarItinerarios(viaje);
        int idItinerario = ConsolaUtils.leerEntero("ID del trayecto/itinerario: ");
        ItinerarioTransporte itinerario = buscarItinerario(viaje, idItinerario);
        if (itinerario == null) {
            System.out.println("No existe ese itinerario en el viaje.");
            return;
        }
        LinkedList<Habitacion> habitaciones = agencia.getHabitaciones();
        if (habitaciones == null || habitaciones.isEmpty()) {
            System.out.println("No hay habitaciones registradas.");
            return;
        }
        listarHabitaciones(habitaciones);
        int idHabitacion = ConsolaUtils.leerEntero("ID de la habitación: ");
        Habitacion habitacion = agencia.buscarHabitacionPorId(idHabitacion);
        if (habitacion == null) {
            System.out.println("No existe una habitación con ese ID.");
            return;
        }
        LocalDate entrada = ConsolaUtils.leerFecha("Fecha de entrada (AAAA-MM-DD): ");
        LocalDate salida = ConsolaUtils.leerFecha("Fecha de salida (AAAA-MM-DD): ");
        if (salida.isBefore(entrada) || entrada.isBefore(viaje.getFechaInicio())
                || salida.isAfter(viaje.getFechaFin())) {
            System.out.println("Las fechas deben estar en orden y dentro del rango del viaje.");
            return;
        }
        int huespedes = leerPositivo("Número de huéspedes: ");
        if (huespedes > habitacion.getCapacidad()) {
            System.out.println("La habitación no tiene capacidad para ese número de huéspedes.");
            return;
        }
        if (hayConflictoReserva(habitacion, entrada, salida)) {
            System.out.println("La habitación ya está reservada durante esas fechas.");
            return;
        }
        int id = leerIdReservaNuevo(habitacion, itinerario);
        ReservaHabitacion reserva = new ReservaHabitacion(id, entrada, salida, huespedes,
                leerNoNegativo("Costo total: "));
        reserva.setMiHabitacion(habitacion);
        reserva.setMiItinerarioTransporte(itinerario);
        habitacion.agregarReservaHabitacion(reserva);
        itinerario.agregarReservaHabitacion(reserva);
        System.out.println("Habitación reservada para el itinerario.");
    }

    private void eliminarItinerario() {
        Viaje viaje = seleccionarViaje();
        if (viaje == null) {
            return;
        }
        if (viaje.getMisItinerariosTransporte() == null || viaje.getMisItinerariosTransporte().isEmpty()) {
            System.out.println("El viaje no tiene trayectos en el itinerario.");
            return;
        }
        listarItinerarios(viaje);
        ItinerarioTransporte itinerario = buscarItinerario(viaje,
                ConsolaUtils.leerEntero("ID del itinerario que desea retirar: "));
        if (itinerario == null) {
            System.out.println("No existe ese itinerario en el viaje.");
            return;
        }
        if (itinerario.getMisReservaHabitacion() != null
                && !itinerario.getMisReservaHabitacion().isEmpty()) {
            System.out.println("No se puede retirar: el itinerario tiene reservas de habitación.");
            return;
        }
        viaje.eliminarItinerarioTransporte(itinerario);
        if (itinerario.getMiTrayecto() != null) {
            itinerario.getMiTrayecto().eliminarItinerarioTransporte(itinerario);
        }
        if (itinerario.getMiServicioTransporte() != null) {
            itinerario.getMiServicioTransporte().eliminarItinerarioTransporte(itinerario);
        }
        System.out.println("Trayecto retirado del itinerario.");
    }

    private void cancelarReserva() {
        LinkedList<ReservaHabitacion> reservas = obtenerReservas();
        if (reservas.isEmpty()) {
            System.out.println("No hay reservas de habitación.");
            return;
        }
        for (ReservaHabitacion reserva : reservas) {
            Habitacion habitacion = reserva.getMiHabitacion();
            System.out.printf("ID: %d | Habitación: %s | Entrada: %s | Salida: %s | Viaje: %s%n",
                    reserva.getId(), habitacion == null ? "?" : habitacion.getNumero(),
                    reserva.getFechaEntrada(), reserva.getFechaSalida(),
                    reserva.getMiItinerarioTransporte() == null
                            || reserva.getMiItinerarioTransporte().getMiViaje() == null
                            ? "?" : reserva.getMiItinerarioTransporte().getMiViaje().getNombre());
        }
        int id = ConsolaUtils.leerEntero("ID de la reserva que desea cancelar: ");
        ReservaHabitacion reserva = buscarReserva(reservas, id);
        if (reserva == null) {
            System.out.println("No existe una reserva con ese ID.");
            return;
        }
        if (reserva.getMiHabitacion() != null) {
            reserva.getMiHabitacion().eliminarReservaHabitacion(reserva);
        }
        if (reserva.getMiItinerarioTransporte() != null) {
            reserva.getMiItinerarioTransporte().eliminarReservaHabitacion(reserva);
        }
        System.out.println("Reserva cancelada.");
    }

    private void verDetalleViaje() {
        Viaje viaje = seleccionarViaje();
        if (viaje == null) {
            return;
        }
        System.out.println("Viajeros:");
        if (viaje.getMisRegistroViajes() == null || viaje.getMisRegistroViajes().isEmpty()) {
            System.out.println("  No hay viajeros registrados.");
        } else {
            for (RegistroViaje registro : viaje.getMisRegistroViajes()) {
                if (registro != null) {
                    Cliente cliente = registro.getMiCliente();
                    System.out.printf("  Registro %d | %s | Personas: %d | Titular: %s%n",
                            registro.getId(), cliente == null ? "Cliente no disponible" : cliente.getNombre(),
                            registro.getNumeroPersonas(), registro.isEsTitular() ? "Sí" : "No");
                }
            }
        }
        System.out.println("Planes:");
        if (viaje.getMisPlanes() == null || viaje.getMisPlanes().isEmpty()) {
            System.out.println("  No hay planes asociados.");
        } else {
            for (PlanViaje planViaje : viaje.getMisPlanes()) {
                if (planViaje != null) {
                    Plan plan = planViaje.getMiPlan();
                    System.out.printf("  Asociación %d | %s | Precio: %.2f%n", planViaje.getId(),
                            plan == null ? "Plan no disponible" : plan.getNombre(), planViaje.getPrecio());
                }
            }
        }
        System.out.println("Itinerario:");
        if (viaje.getMisItinerariosTransporte() == null
                || viaje.getMisItinerariosTransporte().isEmpty()) {
            System.out.println("  No hay trayectos asociados.");
        } else {
            listarItinerarios(viaje);
        }
    }

    private void retirarCliente() {
        Viaje viaje = seleccionarViaje();
        if (viaje == null) {
            return;
        }
        if (viaje.getMisRegistroViajes() == null || viaje.getMisRegistroViajes().isEmpty()) {
            System.out.println("El viaje no tiene clientes registrados.");
            return;
        }
        listarViajeros(viaje);
        int id = ConsolaUtils.leerEntero("ID del registro que desea retirar: ");
        RegistroViaje seleccionado = null;
        for (RegistroViaje registro : viaje.getMisRegistroViajes()) {
            if (registro != null && registro.getId() == id) {
                seleccionado = registro;
            }
        }
        if (seleccionado == null) {
            System.out.println("No existe ese registro en el viaje.");
            return;
        }
        viaje.eliminarRegistroViaje(seleccionado);
        if (seleccionado.getMiCliente() != null) {
            seleccionado.getMiCliente().eliminarRegistroViaje(seleccionado);
        }
        System.out.println("Cliente retirado del viaje.");
    }

    private void retirarPlan() {
        Viaje viaje = seleccionarViaje();
        if (viaje == null) {
            return;
        }
        if (viaje.getMisPlanes() == null || viaje.getMisPlanes().isEmpty()) {
            System.out.println("El viaje no tiene planes asociados.");
            return;
        }
        for (PlanViaje planViaje : viaje.getMisPlanes()) {
            if (planViaje != null) {
                Plan plan = planViaje.getMiPlan();
                System.out.printf("ID asociación: %d | Plan: %s%n", planViaje.getId(),
                        plan == null ? "No disponible" : plan.getNombre());
            }
        }
        int id = ConsolaUtils.leerEntero("ID de la asociación que desea retirar: ");
        PlanViaje seleccionado = null;
        for (PlanViaje planViaje : viaje.getMisPlanes()) {
            if (planViaje != null && planViaje.getId() == id) {
                seleccionado = planViaje;
            }
        }
        if (seleccionado == null) {
            System.out.println("No existe esa asociación en el viaje.");
            return;
        }
        viaje.eliminarPlanViaje(seleccionado);
        if (seleccionado.getMiPlan() != null) {
            seleccionado.getMiPlan().eliminarPlanViaje(seleccionado);
        }
        System.out.println("Plan retirado del viaje.");
    }

    private Viaje seleccionarViaje() {
        LinkedList<Viaje> viajes = agencia.getViajes();
        if (viajes == null || viajes.isEmpty()) {
            System.out.println("No hay viajes registrados.");
            return null;
        }
        listarViajes();
        Viaje viaje = buscarViaje(ConsolaUtils.leerEntero("ID del viaje: "));
        if (viaje == null) {
            System.out.println("No existe un viaje con ese ID.");
        }
        return viaje;
    }

    private Viaje buscarViaje(int id) {
        for (Viaje viaje : agencia.getViajes()) {
            if (viaje != null && viaje.getId() == id) {
                return viaje;
            }
        }
        return null;
    }

    private Plan buscarPlan(int id) {
        for (Plan plan : agencia.getPlanes()) {
            if (plan != null && plan.getId() == id) {
                return plan;
            }
        }
        return null;
    }

    private void listarClientes() {
        for (Cliente cliente : agencia.getClientes()) {
            if (cliente != null) {
                System.out.printf("ID: %d | Documento: %s | %s%n", cliente.getId(),
                        cliente.getDocumento(), cliente.getNombre());
            }
        }
    }

    private void listarViajeros(Viaje viaje) {
        for (RegistroViaje registro : viaje.getMisRegistroViajes()) {
            if (registro != null) {
                Cliente cliente = registro.getMiCliente();
                System.out.printf("ID registro: %d | Cliente: %s | Personas: %d%n", registro.getId(),
                        cliente == null ? "No disponible" : cliente.getNombre(), registro.getNumeroPersonas());
            }
        }
    }

    private void listarPlanes() {
        for (Plan plan : agencia.getPlanes()) {
            if (plan != null) {
                System.out.printf("ID: %d | %s%n", plan.getId(), plan.getNombre());
            }
        }
    }

    private LinkedList<Trayecto> obtenerTrayectos() {
        LinkedList<Trayecto> resultado = new LinkedList<>();
        if (agencia.getMunicipios() != null) {
            for (Modelos.Municipio municipio : agencia.getMunicipios()) {
                if (municipio != null && municipio.getMisTrayectosSalida() != null) {
                    for (Trayecto trayecto : municipio.getMisTrayectosSalida()) {
                        if (trayecto != null && !resultado.contains(trayecto)) {
                            resultado.add(trayecto);
                        }
                    }
                }
            }
        }
        return resultado;
    }

    private void listarTrayectos(LinkedList<Trayecto> trayectos) {
        for (Trayecto trayecto : trayectos) {
            String origen = trayecto.getMiMunicipioOrigen() == null ? "?" : trayecto.getMiMunicipioOrigen().getNombre();
            String destino = trayecto.getMiMunicipioDestino() == null ? "?" : trayecto.getMiMunicipioDestino().getNombre();
            System.out.printf("ID: %d | %s -> %s | %.2f km%n", trayecto.getId(), origen, destino,
                    trayecto.getDistanciaKm());
        }
    }

    private void listarServicios(LinkedList<ServicioTransporte> servicios) {
        for (ServicioTransporte servicio : servicios) {
            if (servicio != null) {
                System.out.printf("ID: %d | Vehículo: %s | Costo: %.2f | Inicio: %s%n", servicio.getId(),
                        servicio.getMiVehiculo() == null ? "Sin vehículo" : servicio.getMiVehiculo().getPlaca(),
                        servicio.getCosto(), servicio.getFechaInicio());
            }
        }
    }

    private void listarItinerarios(Viaje viaje) {
        for (ItinerarioTransporte itinerario : viaje.getMisItinerariosTransporte()) {
            if (itinerario != null) {
                String trayecto = itinerario.getMiTrayecto() == null ? "?"
                        : String.valueOf(itinerario.getMiTrayecto().getId());
                System.out.printf("ID itinerario: %d | Orden: %d | Trayecto ID: %s%n",
                        itinerario.getId(), itinerario.getOrden(), trayecto);
            }
        }
    }

    private void listarHabitaciones(LinkedList<Habitacion> habitaciones) {
        for (Habitacion habitacion : habitaciones) {
            if (habitacion != null) {
                Hotel hotel = habitacion.getMiHotel();
                System.out.printf("ID: %d | Número: %s | %s | Capacidad: %d | Hotel: %s%n",
                        habitacion.getId(), habitacion.getNumero(), habitacion.getTipo(),
                        habitacion.getCapacidad(), hotel == null ? "Sin hotel" : hotel.getNombre());
            }
        }
    }

    private boolean hayConflictoReserva(Habitacion habitacion, LocalDate entrada, LocalDate salida) {
        if (habitacion.getMisReservasHabitacion() == null) {
            return false;
        }
        for (ReservaHabitacion existente : habitacion.getMisReservasHabitacion()) {
            if (existente != null && existente.getFechaEntrada() != null) {
                LocalDate salidaExistente = existente.getFechaSalida();
                boolean traslape = (salidaExistente == null || !entrada.isAfter(salidaExistente))
                        && (salida == null || !salida.isBefore(existente.getFechaEntrada()));
                if (traslape) {
                    return true;
                }
            }
        }
        return false;
    }

    private LinkedList<ReservaHabitacion> obtenerReservas() {
        LinkedList<ReservaHabitacion> resultado = new LinkedList<>();
        if (agencia.getHabitaciones() != null) {
            for (Habitacion habitacion : agencia.getHabitaciones()) {
                if (habitacion != null && habitacion.getMisReservasHabitacion() != null) {
                    for (ReservaHabitacion reserva : habitacion.getMisReservasHabitacion()) {
                        if (reserva != null && !resultado.contains(reserva)) {
                            resultado.add(reserva);
                        }
                    }
                }
            }
        }
        return resultado;
    }

    private ReservaHabitacion buscarReserva(LinkedList<ReservaHabitacion> reservas, int id) {
        for (ReservaHabitacion reserva : reservas) {
            if (reserva.getId() == id) {
                return reserva;
            }
        }
        return null;
    }

    private Trayecto buscarTrayecto(LinkedList<Trayecto> trayectos, int id) {
        for (Trayecto trayecto : trayectos) {
            if (trayecto.getId() == id) {
                return trayecto;
            }
        }
        return null;
    }

    private ServicioTransporte buscarServicio(LinkedList<ServicioTransporte> servicios, int id) {
        for (ServicioTransporte servicio : servicios) {
            if (servicio != null && servicio.getId() == id) {
                return servicio;
            }
        }
        return null;
    }

    private ItinerarioTransporte buscarItinerario(Viaje viaje, int id) {
        for (ItinerarioTransporte itinerario : viaje.getMisItinerariosTransporte()) {
            if (itinerario != null && itinerario.getId() == id) {
                return itinerario;
            }
        }
        return null;
    }

    private int leerIdNuevo(String mensaje) {
        while (true) {
            int id = ConsolaUtils.leerEntero(mensaje);
            if (id > 0 && buscarViaje(id) == null) {
                return id;
            }
            System.out.println("El ID debe ser positivo y no estar registrado.");
        }
    }

    private int leerIdRegistroNuevo() {
        while (true) {
            int id = ConsolaUtils.leerEntero("ID del registro de viaje: ");
            boolean existe = false;
            for (Viaje viaje : agencia.getViajes()) {
                if (viaje != null && viaje.getMisRegistroViajes() != null) {
                    for (RegistroViaje registro : viaje.getMisRegistroViajes()) {
                        if (registro != null && registro.getId() == id) {
                            existe = true;
                        }
                    }
                }
            }
            if (id > 0 && !existe) {
                return id;
            }
            System.out.println("El ID debe ser positivo y no estar registrado.");
        }
    }

    private int leerIdPlanViajeNuevo() {
        while (true) {
            int id = ConsolaUtils.leerEntero("ID de la asociación Plan-Viaje: ");
            boolean existe = false;
            for (Viaje viaje : agencia.getViajes()) {
                if (viaje != null && viaje.getMisPlanes() != null) {
                    for (PlanViaje planViaje : viaje.getMisPlanes()) {
                        if (planViaje != null && planViaje.getId() == id) {
                            existe = true;
                        }
                    }
                }
            }
            if (id > 0 && !existe) {
                return id;
            }
            System.out.println("El ID debe ser positivo y no estar registrado.");
        }
    }

    private int leerIdItinerarioNuevo(Viaje viaje) {
        while (true) {
            int id = ConsolaUtils.leerEntero("ID del itinerario: ");
            boolean existe = false;
            for (Viaje registrado : agencia.getViajes()) {
                if (registrado != null && registrado.getMisItinerariosTransporte() != null) {
                    for (ItinerarioTransporte itinerario : registrado.getMisItinerariosTransporte()) {
                        if (itinerario != null && itinerario.getId() == id) {
                            existe = true;
                        }
                    }
                }
            }
            if (id > 0 && !existe) {
                return id;
            }
            System.out.println("El ID debe ser positivo y no estar registrado.");
        }
    }

    private int leerIdReservaNuevo(Habitacion habitacion, ItinerarioTransporte itinerario) {
        while (true) {
            int id = ConsolaUtils.leerEntero("ID de la reserva: ");
            boolean existe = false;
            if (habitacion.getMisReservasHabitacion() != null) {
                for (ReservaHabitacion reserva : habitacion.getMisReservasHabitacion()) {
                    if (reserva != null && reserva.getId() == id) {
                        existe = true;
                    }
                }
            }
            if (itinerario.getMisReservaHabitacion() != null) {
                for (ReservaHabitacion reserva : itinerario.getMisReservaHabitacion()) {
                    if (reserva != null && reserva.getId() == id) {
                        existe = true;
                    }
                }
            }
            if (id > 0 && !existe) {
                return id;
            }
            System.out.println("El ID debe ser positivo y no estar registrado.");
        }
    }

    private int leerPositivo(String mensaje) {
        while (true) {
            int valor = ConsolaUtils.leerEntero(mensaje);
            if (valor > 0) {
                return valor;
            }
            System.out.println("El valor debe ser mayor que cero.");
        }
    }

    private double leerNoNegativo(String mensaje) {
        while (true) {
            double valor = ConsolaUtils.leerDouble(mensaje);
            if (valor >= 0) {
                return valor;
            }
            System.out.println("El valor no puede ser negativo.");
        }
    }

    private int leerOpcion(int minimo, int maximo) {
        while (true) {
            int opcion = ConsolaUtils.leerEntero("Opción: ");
            if (opcion >= minimo && opcion <= maximo) {
                return opcion;
            }
            System.out.println("Seleccione una opción entre " + minimo + " y " + maximo + ".");
        }
    }
}

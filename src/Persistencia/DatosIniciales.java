package Persistencia;

import Modelos.ActividadGuia;
import Modelos.ActividadPlan;
import Modelos.ActividadTuristica;
import Modelos.Aerolinea;
import Modelos.Aeronave;
import Modelos.Carro;
import Modelos.Cliente;
import Modelos.Guia;
import Modelos.Habitacion;
import Modelos.Hotel;
import Modelos.ItinerarioTransporte;
import Modelos.Municipio;
import Modelos.Plan;
import Modelos.PlanViaje;
import Modelos.RegistroViaje;
import Modelos.ReservaHabitacion;
import Modelos.ServicioTransporte;
import Modelos.Trayecto;
import Modelos.Viaje;
import Servicios.Agencia;

import java.time.LocalDate;
import java.time.LocalDateTime;

public final class DatosIniciales {
    private DatosIniciales() {
    }

    public static Agencia crearAgenciaDemostracion() {
        Agencia agencia = new Agencia();

        Municipio cali = new Municipio(1, "Cali", "Valle del Cauca");
        Municipio medellin = new Municipio(2, "Medellín", "Antioquia");
        Municipio cartagena = new Municipio(3, "Cartagena", "Bolívar");
        agencia.getMunicipios().add(cali);
        agencia.getMunicipios().add(medellin);
        agencia.getMunicipios().add(cartagena);

        Hotel hotelCali = new Hotel(101, "Hotel Mirador", "Avenida del Río 120", 4, cali);
        Hotel hotelMedellin = new Hotel(102, "Hotel Jardín", "Carrera 45 #18-20", 5, medellin);
        Hotel hotelCartagena = new Hotel(103, "Hotel del Puerto", "Calle 8 #2-15", 4, cartagena);
        cali.agregarHotel(hotelCali);
        medellin.agregarHotel(hotelMedellin);
        cartagena.agregarHotel(hotelCartagena);
        agencia.getHoteles().add(hotelCali);
        agencia.getHoteles().add(hotelMedellin);
        agencia.getHoteles().add(hotelCartagena);

        Habitacion habitacionCali1 = new Habitacion(201, "101", "Doble", 2, 180000, hotelCali);
        Habitacion habitacionCali2 = new Habitacion(202, "102", "Familiar", 4, 280000, hotelCali);
        Habitacion habitacionMedellin1 = new Habitacion(203, "201", "Doble", 2, 210000, hotelMedellin);
        Habitacion habitacionMedellin2 = new Habitacion(204, "202", "Suite", 3, 340000, hotelMedellin);
        Habitacion habitacionCartagena1 = new Habitacion(205, "301", "Suite", 3, 390000, hotelCartagena);
        agencia.getHabitaciones().add(habitacionCali1);
        agencia.getHabitaciones().add(habitacionCali2);
        agencia.getHabitaciones().add(habitacionMedellin1);
        agencia.getHabitaciones().add(habitacionMedellin2);
        agencia.getHabitaciones().add(habitacionCartagena1);
        hotelCali.agregarHabitacion(habitacionCali1);
        hotelCali.agregarHabitacion(habitacionCali2);
        hotelMedellin.agregarHabitacion(habitacionMedellin1);
        hotelMedellin.agregarHabitacion(habitacionMedellin2);
        hotelCartagena.agregarHabitacion(habitacionCartagena1);

        Carro carroCali = new Carro(301, "ABC123", "Toyota", "Corolla", 4, "Blanco", hotelCali);
        Carro carroMedellin = new Carro(302, "DEF456", "Renault", "Duster", 5, "Gris", hotelMedellin);
        Carro carroCartagena = new Carro(303, "GHI789", "Chevrolet", "Tracker", 5, "Azul", hotelCartagena);
        hotelCali.agregarCarro(carroCali);
        hotelMedellin.agregarCarro(carroMedellin);
        hotelCartagena.agregarCarro(carroCartagena);

        Aerolinea aerolineaAndina = new Aerolinea(401, "Aerolínea Andina", "900111222-1");
        Aerolinea aerolineaCaribe = new Aerolinea(402, "Aerolínea Caribe", "900333444-2");
        agencia.getAerolineas().add(aerolineaAndina);
        agencia.getAerolineas().add(aerolineaCaribe);
        Aeronave aeronaveAndina = new Aeronave(501, "HK-501", "Airbus", "A320", 180, 6000, aerolineaAndina);
        Aeronave aeronaveCaribe = new Aeronave(502, "HK-502", "Boeing", "737", 160, 5500, aerolineaCaribe);
        aerolineaAndina.agregarAeronave(aeronaveAndina);
        aerolineaCaribe.agregarAeronave(aeronaveCaribe);

        Trayecto caliMedellin = new Trayecto(601, 268, cali, medellin);
        Trayecto medellinCartagena = new Trayecto(602, 460, medellin, cartagena);
        Trayecto cartagenaCali = new Trayecto(603, 760, cartagena, cali);
        cali.agregarTrayectoSalida(caliMedellin);
        medellin.agregarTrayectoLlegada(caliMedellin);
        medellin.agregarTrayectoSalida(medellinCartagena);
        cartagena.agregarTrayectoLlegada(medellinCartagena);
        cartagena.agregarTrayectoSalida(cartagenaCali);
        cali.agregarTrayectoLlegada(cartagenaCali);

        Cliente clienteAna = new Cliente(1, "1001001001", "Ana Gómez", "ana@example.com", "3001001001",
                "demo123", "Cali");
        Cliente clienteLuis = new Cliente(2, "1001001002", "Luis Rojas", "luis@example.com", "3001001002",
                "demo123", "Medellín");
        Cliente clienteSofia = new Cliente(3, "1001001003", "Sofía Torres", "sofia@example.com", "3001001003",
                "demo123", "Cartagena");
        Cliente clienteMateo = new Cliente(4, "1001001004", "Mateo Díaz", "mateo@example.com", "3001001004",
                "demo123", "Cali");
        agencia.getClientes().add(clienteAna);
        agencia.getClientes().add(clienteLuis);
        agencia.getClientes().add(clienteSofia);
        agencia.getClientes().add(clienteMateo);

        Guia guiaValentina = new Guia(11, "2002002001", "Valentina Ruiz", "valentina@example.com",
                "3102002001", "demo123", "G-101", "Español, Inglés");
        Guia guiaAndres = new Guia(12, "2002002002", "Andrés León", "andres@example.com",
                "3102002002", "demo123", "G-102", "Español, Francés");
        Guia guiaCamila = new Guia(13, "2002002003", "Camila Mora", "camila@example.com",
                "3102002003", "demo123", "G-103", "Español, Inglés, Portugués");
        agencia.getGuias().add(guiaValentina);
        agencia.getGuias().add(guiaAndres);
        agencia.getGuias().add(guiaCamila);

        ActividadTuristica tourCali = new ActividadTuristica(701, "Tour histórico de Cali",
                "Recorrido por el centro histórico y sus plazas.", 3, 65000, cali);
        ActividadTuristica salsa = new ActividadTuristica(702, "Clase de salsa",
                "Clase introductoria de baile caleño.", 2, 80000, cali);
        ActividadTuristica museoMedellin = new ActividadTuristica(703, "Museo de Antioquia",
                "Visita guiada a la colección permanente.", 2.5, 55000, medellin);
        ActividadTuristica ciudadAmurallada = new ActividadTuristica(704, "Ciudad Amurallada",
                "Recorrido cultural por el centro de Cartagena.", 3, 75000, cartagena);
        agencia.getActividadesTuristicas().add(tourCali);
        agencia.getActividadesTuristicas().add(salsa);
        agencia.getActividadesTuristicas().add(museoMedellin);
        agencia.getActividadesTuristicas().add(ciudadAmurallada);
        cali.agregarActividad(tourCali);
        cali.agregarActividad(salsa);
        medellin.agregarActividad(museoMedellin);
        cartagena.agregarActividad(ciudadAmurallada);

        ActividadGuia guiaTourCali = new ActividadGuia(801, LocalDateTime.of(2027, 1, 10, 9, 0), "Guía local");
        guiaTourCali.setMiGuia(guiaValentina);
        guiaTourCali.setMiActividad(tourCali);
        guiaValentina.agregarActividadGuia(guiaTourCali);
        tourCali.agregarActividadGuia(guiaTourCali);
        ActividadGuia guiaSalsa = new ActividadGuia(802, LocalDateTime.of(2027, 1, 10, 14, 0), "Instructora");
        guiaSalsa.setMiGuia(guiaCamila);
        guiaSalsa.setMiActividad(salsa);
        guiaCamila.agregarActividadGuia(guiaSalsa);
        salsa.agregarActividadGuia(guiaSalsa);
        ActividadGuia guiaCartagena = new ActividadGuia(803, LocalDateTime.of(2027, 1, 12, 10, 0), "Guía cultural");
        guiaCartagena.setMiGuia(guiaAndres);
        guiaCartagena.setMiActividad(ciudadAmurallada);
        guiaAndres.agregarActividadGuia(guiaCartagena);
        ciudadAmurallada.agregarActividadGuia(guiaCartagena);

        Plan planCultural = new Plan(901, "Ruta cultural colombiana",
                "Experiencias culturales en las tres ciudades.", false);
        Plan planSabor = new Plan(902, "Sabores y baile",
                "Gastronomía y música del Valle del Cauca.", true);
        Plan planCaribe = new Plan(903, "Escapada al Caribe",
                "Historia y descanso en Cartagena.", false);
        agencia.getPlanes().add(planCultural);
        agencia.getPlanes().add(planSabor);
        agencia.getPlanes().add(planCaribe);
        asociarActividad(planCultural, tourCali, 1, 1001);
        asociarActividad(planCultural, museoMedellin, 2, 1002);
        asociarActividad(planCultural, ciudadAmurallada, 3, 1003);
        asociarActividad(planSabor, salsa, 1, 1004);
        asociarActividad(planSabor, tourCali, 2, 1005);
        asociarActividad(planCaribe, ciudadAmurallada, 1, 1006);
        asociarActividad(planCaribe, museoMedellin, 2, 1007);

        Viaje viajeEnero = new Viaje(1101, "Colombia cultural - enero",
                LocalDate.of(2027, 1, 10), LocalDate.of(2027, 1, 14));
        Viaje viajeFebrero = new Viaje(1102, "Ciudades y sabores - febrero",
                LocalDate.of(2027, 2, 10), LocalDate.of(2027, 2, 14));
        Viaje viajeMarzo = new Viaje(1103, "Ruta del Caribe - marzo",
                LocalDate.of(2027, 3, 10), LocalDate.of(2027, 3, 14));
        agencia.getViajes().add(viajeEnero);
        agencia.getViajes().add(viajeFebrero);
        agencia.getViajes().add(viajeMarzo);

        asociarCliente(viajeEnero, clienteAna, 1201, LocalDate.of(2026, 12, 1));
        asociarCliente(viajeFebrero, clienteAna, 1202, LocalDate.of(2026, 12, 2));
        asociarCliente(viajeMarzo, clienteAna, 1203, LocalDate.of(2026, 12, 3));
        asociarCliente(viajeEnero, clienteLuis, 1204, LocalDate.of(2026, 12, 4));
        asociarCliente(viajeFebrero, clienteSofia, 1205, LocalDate.of(2026, 12, 5));
        asociarCliente(viajeMarzo, clienteMateo, 1206, LocalDate.of(2026, 12, 6));

        asociarPlan(viajeEnero, planCultural, 1301, LocalDate.of(2026, 12, 1), 250000);
        asociarPlan(viajeFebrero, planCultural, 1302, LocalDate.of(2026, 12, 2), 250000);
        asociarPlan(viajeFebrero, planSabor, 1303, LocalDate.of(2026, 12, 2), 140000);
        asociarPlan(viajeMarzo, planCaribe, 1304, LocalDate.of(2026, 12, 3), 180000);

        asociarItinerario(viajeEnero, caliMedellin,
                crearServicio(1401, aeronaveAndina, caliMedellin, 320000, 2027, 1, 10, 7), 1, 1501);
        asociarItinerario(viajeEnero, medellinCartagena,
                crearServicio(1402, carroCartagena, medellinCartagena, 95000, 2027, 1, 11, 8), 2, 1502);
        asociarItinerario(viajeEnero, cartagenaCali,
                crearServicio(1403, aeronaveCaribe, cartagenaCali, 410000, 2027, 1, 13, 16), 3, 1503);

        asociarItinerario(viajeFebrero, caliMedellin,
                crearServicio(1404, aeronaveAndina, caliMedellin, 335000, 2027, 2, 10, 7), 1, 1504);
        ItinerarioTransporte itinerarioFebreroTerrestre = asociarItinerario(viajeFebrero, medellinCartagena,
                crearServicio(1405, carroCartagena, medellinCartagena, 98000, 2027, 2, 11, 8), 2, 1505);
        asociarItinerario(viajeFebrero, cartagenaCali,
                crearServicio(1406, aeronaveCaribe, cartagenaCali, 420000, 2027, 2, 13, 16), 3, 1506);

        asociarItinerario(viajeMarzo, caliMedellin,
                crearServicio(1407, aeronaveAndina, caliMedellin, 325000, 2027, 3, 10, 7), 1, 1507);
        ItinerarioTransporte itinerarioMarzoTerrestre = asociarItinerario(viajeMarzo, medellinCartagena,
                crearServicio(1408, carroCartagena, medellinCartagena, 93000, 2027, 3, 11, 8), 2, 1508);
        asociarItinerario(viajeMarzo, cartagenaCali,
                crearServicio(1409, aeronaveCaribe, cartagenaCali, 415000, 2027, 3, 13, 16), 3, 1509);

        reservar(habitacionCartagena1, itinerarioFebreroTerrestre, 1601,
                LocalDate.of(2027, 2, 11), LocalDate.of(2027, 2, 13), 2, 780000);
        reservar(habitacionCali1, itinerarioMarzoTerrestre, 1602,
                LocalDate.of(2027, 3, 11), LocalDate.of(2027, 3, 13), 2, 360000);

        return agencia;
    }

    private static void asociarActividad(Plan plan, ActividadTuristica actividad, int orden, int id) {
        ActividadPlan asociacion = new ActividadPlan(id, orden);
        asociacion.setMiPlan(plan);
        asociacion.setMiActividad(actividad);
        plan.agregarActividadPlan(asociacion);
        actividad.agregarActividadPlan(asociacion);
    }

    private static void asociarCliente(Viaje viaje, Cliente cliente, int id, LocalDate fechaRegistro) {
        RegistroViaje registro = new RegistroViaje(id, fechaRegistro, true, 1);
        registro.setMiCliente(cliente);
        registro.setMiViaje(viaje);
        viaje.agregarRegistroViaje(registro);
        cliente.agregarRegistroViaje(registro);
    }

    private static void asociarPlan(Viaje viaje, Plan plan, int id, LocalDate fechaAdquisicion, double precio) {
        PlanViaje asociacion = new PlanViaje(id, fechaAdquisicion, precio);
        asociacion.setMiPlan(plan);
        asociacion.setMiViaje(viaje);
        viaje.agregarPlanViaje(asociacion);
        plan.agregarPlanViaje(asociacion);
    }

    private static ServicioTransporte crearServicio(int id, Modelos.Vehiculo vehiculo, Trayecto trayecto,
                                                     double costo, int anio, int mes, int dia, int hora) {
        ServicioTransporte servicio = new ServicioTransporte(id, LocalDateTime.of(anio, mes, dia, hora, 0),
                LocalDateTime.of(anio, mes, dia, hora + 1, 0), costo, vehiculo, trayecto);
        vehiculo.agregarServicioTransporte(servicio);
        trayecto.agregarServicioTransporte(servicio);
        return servicio;
    }

    private static ItinerarioTransporte asociarItinerario(Viaje viaje, Trayecto trayecto,
                                                           ServicioTransporte servicio, int orden, int id) {
        ItinerarioTransporte itinerario = new ItinerarioTransporte(id, orden, viaje, trayecto, servicio);
        viaje.agregarItinerarioTransporte(itinerario);
        trayecto.agregarItinerarioTransporte(itinerario);
        servicio.agregarItinerarioTransporte(itinerario);
        return itinerario;
    }

    private static void reservar(Habitacion habitacion, ItinerarioTransporte itinerario, int id,
                                 LocalDate entrada, LocalDate salida, int huespedes, double costo) {
        ReservaHabitacion reserva = new ReservaHabitacion(id, entrada, salida, huespedes, costo);
        reserva.setMiHabitacion(habitacion);
        reserva.setMiItinerarioTransporte(itinerario);
        habitacion.agregarReservaHabitacion(reserva);
        itinerario.agregarReservaHabitacion(reserva);
    }
}

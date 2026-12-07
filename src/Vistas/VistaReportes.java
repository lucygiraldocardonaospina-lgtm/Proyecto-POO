package Vistas;

import Modelos.Aerolinea;
import Modelos.Cliente;
import Modelos.Hotel;
import Modelos.Municipio;
import Modelos.Plan;
import Modelos.Viaje;
import Servicios.Agencia;

import java.util.LinkedList;

public class VistaReportes {
    private final Agencia agencia;

    public VistaReportes(Agencia agencia) {
        this.agencia = agencia;
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n--- Reportes ---");
            System.out.println("1. Promedio de actividades por plan (viajes con trayecto aéreo y terrestre)");
            System.out.println("2. Mínimo costo de un trayecto aéreo por aerolínea");
            System.out.println("3. Cantidad de viajes con actividad específica y vehículo del hotel con menos habitaciones");
            System.out.println("4. Suma total de costos de vuelos para un cliente específico");
            System.out.println("5. Hoteles con habitaciones reservadas en viajes con un plan de al menos 3 actividades");
            System.out.println("6. Promedio de trayectos por viaje (clientes con más de un viaje)");
            System.out.println("7. Máximo número de actividades en un plan (viajes con trayecto terrestre)");
            System.out.println("8. Conteo de clientes por aerolínea específica y actividad en municipio específico");
            System.out.println("9. Costo total de trayectos de un viaje");
            System.out.println("10. Planes con actividad específica contratados por clientes con más de un viaje");
            System.out.println("11. Promedio de habitaciones reservadas por hotel en viajes aéreos y terrestres");
            System.out.println("12. Carros diferentes usados por el cliente con más viajes");
            System.out.println("0. Volver al menú principal");
            opcion = leerOpcion();

            if (opcion != 0) {
                ejecutarReporte(opcion);
                ConsolaUtils.pausar();
            }
        } while (opcion != 0);
    }

    private void ejecutarReporte(int opcion) {
        try {
            if (opcion == 1) {
                reportePromedioActividades();
            } else if (opcion == 2) {
                reporteMinimoCostoAerolinea();
            } else if (opcion == 3) {
                reporteViajesConActividad();
            } else if (opcion == 4) {
                reporteCostoVuelosCliente();
            } else if (opcion == 5) {
                reporteHotelesConReservas();
            } else if (opcion == 6) {
                reportePromedioTrayectos();
            } else if (opcion == 7) {
                reporteMaximoActividades();
            } else if (opcion == 8) {
                reporteConteoClientes();
            } else if (opcion == 9) {
                reporteCostoTrayectosViaje();
            } else if (opcion == 10) {
                reportePlanesPorActividad();
            } else if (opcion == 11) {
                reportePromedioHabitacionesReservadas();
            } else if (opcion == 12) {
                reporteCarrosClienteConMasViajes();
            } else {
                System.out.println("Seleccione un reporte entre 1 y 12.");
            }
        } catch (Exception e) {
            System.out.println("No se pudo generar el reporte: " + e.getMessage());
        }
    }

    private void reportePromedioActividades() {
        double promedio = agencia.promedioActividadesPorPlanEnViajesAereosYTerrestres();
        System.out.printf("Promedio de actividades por plan: %.2f%n", promedio);
    }

    private void reporteMinimoCostoAerolinea() throws Exception {
        LinkedList<Aerolinea> aerolineas = agencia.getAerolineas();
        if (aerolineas == null || aerolineas.isEmpty()) {
            System.out.println("No hay aerolíneas registradas.");
            return;
        }
        System.out.println("Aerolíneas disponibles:");
        for (Aerolinea aerolinea : aerolineas) {
            if (aerolinea != null) {
                System.out.printf("ID: %d | Nombre: %s%n", aerolinea.getId(), aerolinea.getNombre());
            }
        }
        String nombreAerolinea = ConsolaUtils.leerTexto("Nombre de la aerolínea: ");
        double minimo = agencia.minimoCostoParaAerolinea(nombreAerolinea);
        System.out.printf("Costo mínimo de trayecto aéreo para %s: %.2f%n", nombreAerolinea, minimo);
    }

    private void reporteViajesConActividad() {
        String actividad = ConsolaUtils.leerTexto("Nombre de la actividad: ");
        int cantidad = agencia.cantidadViajesConActividadYCarroDeHotelConMenosHabitaciones(actividad);
        System.out.println("Cantidad de viajes que cumplen los criterios: " + cantidad);
    }

    private void reporteCostoVuelosCliente() {
        LinkedList<Cliente> clientes = agencia.getClientes();
        if (clientes == null || clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        System.out.println("Clientes disponibles:");
        for (Cliente cliente : clientes) {
            if (cliente != null) {
                System.out.printf("ID: %d | Documento: %s | Nombre: %s%n",
                        cliente.getId(), cliente.getDocumento(), cliente.getNombre());
            }
        }
        int idCliente = ConsolaUtils.leerEntero("ID del cliente: ");
        double costo = agencia.costoTrayectosAereoDeCliente(idCliente);
        System.out.printf("Costo total de vuelos del cliente %d: %.2f%n", idCliente, costo);
    }

    private void reporteHotelesConReservas() {
        LinkedList<Hotel> hoteles = agencia.hotelesConViaje3Actividades();
        if (hoteles.isEmpty()) {
            System.out.println("No se encontraron hoteles que cumplan los criterios.");
            return;
        }
        System.out.println("Hoteles con habitaciones reservadas en viajes con un plan de al menos 3 actividades:");
        for (Hotel hotel : hoteles) {
            System.out.printf("ID: %d | Nombre: %s | Dirección: %s | Estrellas: %d%n",
                    hotel.getId(), hotel.getNombre(), hotel.getDireccion(), hotel.getEstrellas());
        }
    }

    private void reportePromedioTrayectos() {
        double promedio = agencia.promedioTrayectosXViajeParaClienteConMasDeUnViaje();
        System.out.printf("Promedio de trayectos por viaje: %.2f%n", promedio);
    }

    private void reporteMaximoActividades() {
        int maximo = agencia.maximoActividadesPlanViajeConTrayectoTerrestre();
        System.out.println("Máximo número de actividades en un plan: " + maximo);
    }

    private void reporteConteoClientes() {
        LinkedList<Aerolinea> aerolineas = agencia.getAerolineas();
        LinkedList<Municipio> municipios = agencia.getMunicipios();
        if (aerolineas == null || aerolineas.isEmpty()) {
            System.out.println("No hay aerolíneas registradas.");
            return;
        }
        if (municipios == null || municipios.isEmpty()) {
            System.out.println("No hay municipios registrados.");
            return;
        }

        System.out.println("Aerolíneas disponibles:");
        for (Aerolinea aerolinea : aerolineas) {
            if (aerolinea != null) {
                System.out.printf("ID: %d | Nombre: %s%n", aerolinea.getId(), aerolinea.getNombre());
            }
        }
        System.out.println("Municipios disponibles:");
        for (Municipio municipio : municipios) {
            if (municipio != null) {
                System.out.printf("ID: %d | Nombre: %s | Departamento: %s%n",
                        municipio.getId(), municipio.getNombre(), municipio.getDepartamento());
            }
        }

        String nombreAerolinea = ConsolaUtils.leerTexto("Nombre de la aerolínea: ");
        String nombreMunicipio = ConsolaUtils.leerTexto("Nombre del municipio: ");
        int cantidad = agencia.conteoClientesAerolineaYActividad(nombreMunicipio, nombreAerolinea);
        System.out.println("Cantidad de clientes que cumplen los criterios: " + cantidad);
    }

    private void reporteCostoTrayectosViaje() {
        LinkedList<Viaje> viajes = agencia.getViajes();
        if (viajes == null || viajes.isEmpty()) {
            System.out.println("No hay viajes registrados.");
            return;
        }
        System.out.println("Viajes disponibles:");
        for (Viaje viaje : viajes) {
            if (viaje != null) {
                System.out.printf("ID: %d | Nombre: %s%n", viaje.getId(), viaje.getNombre());
            }
        }
        int idViaje = ConsolaUtils.leerEntero("ID del viaje: ");
        double costo = agencia.costoTrayectosViajeEspecifico(idViaje);
        System.out.printf("Costo total de trayectos del viaje %d: %.2f%n", idViaje, costo);
    }

    private void reportePlanesPorActividad() {
        String nombreActividad = ConsolaUtils.leerTexto("Nombre de la actividad: ");
        LinkedList<Plan> planes = agencia.planesConActividadYClienteConMasDeUnViaje(nombreActividad);
        if (planes == null || planes.isEmpty()) {
            System.out.println("No se encontraron planes que cumplan los criterios.");
            return;
        }
        System.out.println("Planes contratados por clientes con más de un viaje:");
        for (Plan plan : planes) {
            if (plan != null) {
                System.out.printf("ID: %d | Nombre: %s | Descripción: %s%n",
                        plan.getId(), plan.getNombre(), plan.getDescripcion());
            }
        }
    }

    private void reportePromedioHabitacionesReservadas() {
        double promedio = agencia.promedioHabitacionesReservadasXHotel();
        System.out.printf("Promedio de habitaciones reservadas por hotel: %.2f%n", promedio);
    }

    private void reporteCarrosClienteConMasViajes() {
        int cantidad = agencia.carrosDiferentesClienteConMasViajes();
        if (agencia.getClientes() == null || agencia.getClientes().isEmpty()) {
            System.out.println("No hay clientes registrados; el resultado es 0.");
            return;
        }
        System.out.println("Cantidad de carros diferentes usados por el cliente con más viajes: " + cantidad);
    }

    private int leerOpcion() {
        while (true) {
            int opcion = ConsolaUtils.leerEntero("Opción: ");
            if (opcion >= 0 && opcion <= 12) {
                return opcion;
            }
            System.out.println("Seleccione una opción entre 0 y 12.");
        }
    }
}

package Vistas;

import Modelos.Aerolinea;
import Modelos.Cliente;
import Modelos.Hotel;
import Modelos.Municipio;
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
            } else {
                System.out.println("Seleccione un reporte entre 1 y 8.");
            }
        } catch (Exception e) {
            System.out.println("No se pudo generar el reporte: " + e.getMessage());
        }
    }

    private void reportePromedioActividades() {
        double promedio = agencia.promedioActividadesPorPlanEnViajesAereosYTerrestres();
        System.out.printf("Promedio de actividades por plan: %.2f%n", promedio);
    }

    private void reporteMinimoCostoAerolinea() {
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

    private int leerOpcion() {
        while (true) {
            int opcion = ConsolaUtils.leerEntero("Opción: ");
            if (opcion >= 0 && opcion <= 8) {
                return opcion;
            }
            System.out.println("Seleccione una opción entre 0 y 8.");
        }
    }
}

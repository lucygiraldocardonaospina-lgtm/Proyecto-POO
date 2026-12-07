package Vistas;

import Servicios.Agencia;

public class MenuPrincipal {
    private final Agencia agencia;

    public MenuPrincipal(Agencia agencia) {
        this.agencia = agencia;
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n=== Agencia de Viajes ===");
            System.out.println("1. Gestión de Usuarios (Clientes y Guías)");
            System.out.println("2. Gestión de Alojamiento (Municipios, Hoteles y Habitaciones)");
            System.out.println("3. Gestión de Transporte");
            System.out.println("4. Gestión de Turismo (Planes y Actividades)");
            System.out.println("5. Gestión de Viajes e Itinerarios");
            System.out.println("6. Reportes");
            System.out.println("7. Archivos (Guardar / Cargar Binario y JSON)");
            System.out.println("0. Salir");
            opcion = leerOpcion();
            if (opcion == 1) {
                new VistaUsuarios(agencia).iniciar();
            } else if (opcion == 2) {
                new VistaAlojamiento(agencia).iniciar();
            } else if (opcion == 3) {
                new VistaTransporte(agencia).iniciar();
            } else if (opcion == 4) {
                new VistaTurismo(agencia).iniciar();
            } else if (opcion == 5) {
                new VistaViajes(agencia).iniciar();
            } else if (opcion == 6) {
                new VistaReportes(agencia).iniciar();
            } else if (opcion == 7) {
                System.out.println("Módulo pendiente (Fase 4)");
            } else if (opcion == 0) {
                System.out.println("Hasta pronto.");
            } else {
                System.out.println("Seleccione una opción entre 0 y 7.");
            }
            if (opcion != 0 && opcion != 1 && opcion != 2 && opcion != 6) {
                ConsolaUtils.pausar();
            }
        } while (opcion != 0);
    }

    private int leerOpcion() {
        while (true) {
            int opcion = ConsolaUtils.leerEntero("Opción: ");
            if (opcion >= 0 && opcion <= 7) {
                return opcion;
            }
            System.out.println("Seleccione una opción entre 0 y 7.");
        }
    }
}

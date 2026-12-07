package Vistas;

import Modelos.Aerolinea;
import Modelos.Aeronave;
import Modelos.Carro;
import Modelos.Hotel;
import Modelos.ItinerarioTransporte;
import Modelos.Municipio;
import Modelos.ServicioTransporte;
import Modelos.Trayecto;
import Modelos.Vehiculo;
import Servicios.Agencia;

import java.util.LinkedList;

public class VistaTransporte {
    private final Agencia agencia;

    public VistaTransporte(Agencia agencia) {
        this.agencia = agencia;
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n--- Gestión de Transporte ---");
            System.out.println("1. Aerolíneas");
            System.out.println("2. Aeronaves");
            System.out.println("3. Carros de hotel");
            System.out.println("4. Trayectos");
            System.out.println("5. Servicios de transporte");
            System.out.println("0. Volver");
            opcion = leerOpcion(0, 5);
            if (opcion == 1) {
                menuAerolineas();
            } else if (opcion == 2) {
                menuAeronaves();
            } else if (opcion == 3) {
                menuCarros();
            } else if (opcion == 4) {
                menuTrayectos();
            } else if (opcion == 5) {
                menuServicios();
            }
        } while (opcion != 0);
    }

    private void menuAerolineas() {
        int opcion;
        do {
            System.out.println("\n--- Aerolíneas ---");
            System.out.println("1. Crear");
            System.out.println("2. Listar");
            System.out.println("3. Editar");
            System.out.println("4. Eliminar");
            System.out.println("0. Volver");
            opcion = leerOpcion(0, 4);
            if (opcion == 1) {
                crearAerolinea();
            } else if (opcion == 2) {
                listarAerolineas();
            } else if (opcion == 3) {
                editarAerolinea();
            } else if (opcion == 4) {
                eliminarAerolinea();
            }
        } while (opcion != 0);
    }

    private void menuAeronaves() {
        int opcion;
        do {
            System.out.println("\n--- Aeronaves ---");
            System.out.println("1. Crear");
            System.out.println("2. Listar");
            System.out.println("3. Editar");
            System.out.println("4. Eliminar");
            System.out.println("0. Volver");
            opcion = leerOpcion(0, 4);
            if (opcion == 1) {
                crearAeronave();
            } else if (opcion == 2) {
                listarAeronaves();
            } else if (opcion == 3) {
                editarAeronave();
            } else if (opcion == 4) {
                eliminarAeronave();
            }
        } while (opcion != 0);
    }

    private void menuCarros() {
        int opcion;
        do {
            System.out.println("\n--- Carros de hotel ---");
            System.out.println("1. Crear");
            System.out.println("2. Listar");
            System.out.println("3. Editar");
            System.out.println("4. Eliminar");
            System.out.println("0. Volver");
            opcion = leerOpcion(0, 4);
            if (opcion == 1) {
                crearCarro();
            } else if (opcion == 2) {
                listarCarros();
            } else if (opcion == 3) {
                editarCarro();
            } else if (opcion == 4) {
                eliminarCarro();
            }
        } while (opcion != 0);
    }

    private void menuTrayectos() {
        int opcion;
        do {
            System.out.println("\n--- Trayectos ---");
            System.out.println("1. Crear");
            System.out.println("2. Listar");
            System.out.println("3. Editar");
            System.out.println("4. Eliminar");
            System.out.println("0. Volver");
            opcion = leerOpcion(0, 4);
            if (opcion == 1) {
                crearTrayecto();
            } else if (opcion == 2) {
                listarTrayectos();
            } else if (opcion == 3) {
                editarTrayecto();
            } else if (opcion == 4) {
                eliminarTrayecto();
            }
        } while (opcion != 0);
    }

    private void menuServicios() {
        int opcion;
        do {
            System.out.println("\n--- Servicios de transporte ---");
            System.out.println("1. Crear");
            System.out.println("2. Listar");
            System.out.println("3. Editar");
            System.out.println("4. Eliminar");
            System.out.println("0. Volver");
            opcion = leerOpcion(0, 4);
            if (opcion == 1) {
                crearServicio();
            } else if (opcion == 2) {
                listarServicios();
            } else if (opcion == 3) {
                editarServicio();
            } else if (opcion == 4) {
                eliminarServicio();
            }
        } while (opcion != 0);
    }

    private void crearAerolinea() {
        int id = leerIdNuevo("ID de la aerolínea: ", agencia.getAerolineas());
        Aerolinea aerolinea = new Aerolinea(id, ConsolaUtils.leerTexto("Nombre: "),
                ConsolaUtils.leerTexto("NIT: "));
        System.out.println(agencia.agregarAerolinea(aerolinea)
                ? "Aerolínea creada." : "No se pudo crear la aerolínea.");
    }

    private void listarAerolineas() {
        LinkedList<Aerolinea> aerolineas = agencia.getAerolineas();
        if (aerolineas == null || aerolineas.isEmpty()) {
            System.out.println("No hay aerolíneas registradas.");
            return;
        }
        for (Aerolinea aerolinea : aerolineas) {
            if (aerolinea != null) {
                System.out.printf("ID: %d | %s | NIT: %s | Aeronaves: %d%n", aerolinea.getId(),
                        aerolinea.getNombre(), aerolinea.getNit(),
                        aerolinea.getMisAeronaves() == null ? 0 : aerolinea.getMisAeronaves().size());
            }
        }
    }

    private void editarAerolinea() {
        Aerolinea aerolinea = seleccionarAerolinea();
        if (aerolinea != null) {
            aerolinea.setNombre(ConsolaUtils.leerTexto("Nombre: "));
            aerolinea.setNit(ConsolaUtils.leerTexto("NIT: "));
            System.out.println("Aerolínea actualizada.");
        }
    }

    private void eliminarAerolinea() {
        Aerolinea aerolinea = seleccionarAerolinea();
        if (aerolinea != null) {
            if (aerolinea.getMisAeronaves() != null && !aerolinea.getMisAeronaves().isEmpty()) {
                System.out.println("No se puede eliminar: todavía tiene aeronaves asociadas.");
            } else {
                System.out.println(agencia.eliminarAerolinea(aerolinea)
                        ? "Aerolínea eliminada." : "No se pudo eliminar la aerolínea.");
            }
        }
    }

    private void crearAeronave() {
        Aerolinea aerolinea = seleccionarAerolinea();
        if (aerolinea == null) {
            return;
        }
        int id = leerIdNuevo("ID de la aeronave: ", obtenerAeronaves());
        Aeronave aeronave = new Aeronave(id, ConsolaUtils.leerTexto("Matrícula: "),
                ConsolaUtils.leerTexto("Marca: "), ConsolaUtils.leerTexto("Modelo: "),
                leerPositivo("Capacidad: "), leerPositivoDouble("Autonomía en km: "), aerolinea);
        System.out.println(aerolinea.agregarAeronave(aeronave)
                ? "Aeronave creada y asociada a la aerolínea." : "No se pudo crear la aeronave.");
    }

    private void listarAeronaves() {
        LinkedList<Aeronave> aeronaves = obtenerAeronaves();
        if (aeronaves.isEmpty()) {
            System.out.println("No hay aeronaves registradas.");
            return;
        }
        for (Aeronave aeronave : aeronaves) {
            String aerolinea = aeronave.getMiAerolinea() == null ? "Sin aerolínea"
                    : aeronave.getMiAerolinea().getNombre();
            System.out.printf("ID: %d | %s | %s | %s | Capacidad: %d | Autonomía: %.2f km | %s%n",
                    aeronave.getId(), aeronave.getPlaca(), aeronave.getMarca(), aeronave.getModelo(),
                    aeronave.getCapacidad(), aeronave.getAutonomiaKm(), aerolinea);
        }
    }

    private void editarAeronave() {
        Aeronave aeronave = seleccionarAeronave();
        if (aeronave != null) {
            aeronave.setPlaca(ConsolaUtils.leerTexto("Matrícula: "));
            aeronave.setMarca(ConsolaUtils.leerTexto("Marca: "));
            aeronave.setModelo(ConsolaUtils.leerTexto("Modelo: "));
            aeronave.setCapacidad(leerPositivo("Capacidad: "));
            aeronave.setAutonomiaKm(leerPositivoDouble("Autonomía en km: "));
            System.out.println("Aeronave actualizada.");
        }
    }

    private void eliminarAeronave() {
        Aeronave aeronave = seleccionarAeronave();
        if (aeronave != null) {
            if (aeronave.getServiciosTransporte() != null && !aeronave.getServiciosTransporte().isEmpty()) {
                System.out.println("No se puede eliminar: la aeronave tiene servicios asociados.");
            } else {
                Aerolinea aerolinea = aeronave.getMiAerolinea();
                System.out.println(aerolinea != null && aerolinea.eliminarAeronave(aeronave)
                        ? "Aeronave eliminada." : "No se pudo eliminar la aeronave.");
            }
        }
    }

    private void crearCarro() {
        Hotel hotel = seleccionarHotel();
        if (hotel == null) {
            return;
        }
        int id = leerIdNuevo("ID del carro: ", obtenerCarros());
        Carro carro = new Carro(id, ConsolaUtils.leerTexto("Placa: "), ConsolaUtils.leerTexto("Marca: "),
                ConsolaUtils.leerTexto("Modelo: "), leerPositivo("Capacidad: "),
                ConsolaUtils.leerTexto("Color: "), hotel);
        System.out.println(hotel.agregarCarro(carro)
                ? "Carro creado y asociado al hotel." : "No se pudo crear el carro.");
    }

    private void listarCarros() {
        LinkedList<Carro> carros = obtenerCarros();
        if (carros.isEmpty()) {
            System.out.println("No hay carros registrados.");
            return;
        }
        for (Carro carro : carros) {
            String hotel = carro.getMiHotel() == null ? "Sin hotel" : carro.getMiHotel().getNombre();
            System.out.printf("ID: %d | %s | %s | %s | Capacidad: %d | Color: %s | Hotel: %s%n",
                    carro.getId(), carro.getPlaca(), carro.getMarca(), carro.getModelo(),
                    carro.getCapacidad(), carro.getColor(), hotel);
        }
    }

    private void editarCarro() {
        Carro carro = seleccionarCarro();
        if (carro != null) {
            carro.setPlaca(ConsolaUtils.leerTexto("Placa: "));
            carro.setMarca(ConsolaUtils.leerTexto("Marca: "));
            carro.setModelo(ConsolaUtils.leerTexto("Modelo: "));
            carro.setCapacidad(leerPositivo("Capacidad: "));
            carro.setColor(ConsolaUtils.leerTexto("Color: "));
            System.out.println("Carro actualizado.");
        }
    }

    private void eliminarCarro() {
        Carro carro = seleccionarCarro();
        if (carro != null) {
            if (carro.getServiciosTransporte() != null && !carro.getServiciosTransporte().isEmpty()) {
                System.out.println("No se puede eliminar: el carro tiene servicios asociados.");
            } else {
                Hotel hotel = carro.getMiHotel();
                System.out.println(hotel != null && hotel.eliminarCarro(carro)
                        ? "Carro eliminado." : "No se pudo eliminar el carro.");
            }
        }
    }

    private void crearTrayecto() {
        if (agencia.getMunicipios() == null || agencia.getMunicipios().size() < 2) {
            System.out.println("Se requieren al menos dos municipios para crear un trayecto.");
            return;
        }
        Municipio origen = seleccionarMunicipio("origen");
        if (origen == null) {
            return;
        }
        Municipio destino = seleccionarMunicipio("destino");
        if (destino == null) {
            return;
        }
        if (origen == destino) {
            System.out.println("El origen y el destino deben ser distintos.");
            return;
        }
        int id = leerIdNuevo("ID del trayecto: ", obtenerTrayectos());
        Trayecto trayecto = new Trayecto(id, leerPositivoDouble("Distancia en km: "), origen, destino);
        origen.agregarTrayectoSalida(trayecto);
        destino.agregarTrayectoLlegada(trayecto);
        System.out.println("Trayecto creado.");
    }

    private void listarTrayectos() {
        LinkedList<Trayecto> trayectos = obtenerTrayectos();
        if (trayectos.isEmpty()) {
            System.out.println("No hay trayectos registrados.");
            return;
        }
        for (Trayecto trayecto : trayectos) {
            String origen = trayecto.getMiMunicipioOrigen() == null ? "?" : trayecto.getMiMunicipioOrigen().getNombre();
            String destino = trayecto.getMiMunicipioDestino() == null ? "?" : trayecto.getMiMunicipioDestino().getNombre();
            System.out.printf("ID: %d | %s -> %s | %.2f km%n", trayecto.getId(), origen, destino,
                    trayecto.getDistanciaKm());
        }
    }

    private void eliminarTrayecto() {
        Trayecto trayecto = seleccionarTrayecto();
        if (trayecto != null) {
            boolean enUso = trayecto.getServiciosTransporte() != null && !trayecto.getServiciosTransporte().isEmpty();
            enUso = enUso || trayecto.getMisItinerariosTransporte() != null
                    && !trayecto.getMisItinerariosTransporte().isEmpty();
            if (enUso) {
                System.out.println("No se puede eliminar: el trayecto tiene servicios o itinerarios asociados.");
            } else {
                if (trayecto.getMiMunicipioOrigen() != null) {
                    trayecto.getMiMunicipioOrigen().eliminarTrayectoSalida(trayecto);
                }
                if (trayecto.getMiMunicipioDestino() != null) {
                    trayecto.getMiMunicipioDestino().eliminarTrayectoLlegada(trayecto);
                }
                System.out.println("Trayecto eliminado.");
            }
        }
    }

    private void editarTrayecto() {
        Trayecto trayecto = seleccionarTrayecto();
        if (trayecto == null) {
            return;
        }
        boolean enUso = trayecto.getServiciosTransporte() != null
                && !trayecto.getServiciosTransporte().isEmpty();
        enUso = enUso || trayecto.getMisItinerariosTransporte() != null
                && !trayecto.getMisItinerariosTransporte().isEmpty();
        if (enUso) {
            trayecto.setDistanciaKm(leerPositivoDouble("Nueva distancia en km: "));
            System.out.println("Distancia del trayecto actualizada.");
            return;
        }
        Municipio origen = seleccionarMunicipio("origen");
        if (origen == null) {
            return;
        }
        Municipio destino = seleccionarMunicipio("destino");
        if (destino == null || origen == destino) {
            System.out.println("Seleccione un destino distinto del origen.");
            return;
        }
        if (trayecto.getMiMunicipioOrigen() != null) {
            trayecto.getMiMunicipioOrigen().eliminarTrayectoSalida(trayecto);
        }
        if (trayecto.getMiMunicipioDestino() != null) {
            trayecto.getMiMunicipioDestino().eliminarTrayectoLlegada(trayecto);
        }
        trayecto.setMiMunicipioOrigen(origen);
        trayecto.setMiMunicipioDestino(destino);
        trayecto.setDistanciaKm(leerPositivoDouble("Distancia en km: "));
        origen.agregarTrayectoSalida(trayecto);
        destino.agregarTrayectoLlegada(trayecto);
        System.out.println("Trayecto actualizado.");
    }

    private void crearServicio() {
        LinkedList<Vehiculo> vehiculos = obtenerVehiculos();
        if (vehiculos.isEmpty()) {
            System.out.println("No hay vehículos registrados.");
            return;
        }
        LinkedList<Trayecto> trayectos = obtenerTrayectos();
        if (trayectos.isEmpty()) {
            System.out.println("No hay trayectos registrados.");
            return;
        }
        Vehiculo vehiculo = seleccionarVehiculo();
        if (vehiculo == null) {
            return;
        }
        Trayecto trayecto = seleccionarTrayecto();
        if (trayecto == null) {
            return;
        }
        int id = leerIdNuevo("ID del servicio: ", obtenerServicios());
        java.time.LocalDateTime inicio = ConsolaUtils.leerFechaHora(
                "Fecha y hora de inicio (AAAA-MM-DD HH:mm): ");
        java.time.LocalDateTime fin = ConsolaUtils.leerFechaHora(
                "Fecha y hora de fin (AAAA-MM-DD HH:mm): ");
        if (fin.isBefore(inicio)) {
            System.out.println("La fecha y hora de fin no puede ser anterior al inicio.");
            return;
        }
        ServicioTransporte servicio = new ServicioTransporte(id,
                inicio, fin,
                leerNoNegativo("Costo: "), vehiculo, trayecto);
        vehiculo.agregarServicioTransporte(servicio);
        trayecto.agregarServicioTransporte(servicio);
        System.out.println("Servicio creado y asociado al vehículo y al trayecto.");
    }

    private void listarServicios() {
        LinkedList<ServicioTransporte> servicios = obtenerServicios();
        if (servicios.isEmpty()) {
            System.out.println("No hay servicios registrados.");
            return;
        }
        for (ServicioTransporte servicio : servicios) {
            Vehiculo vehiculo = servicio.getMiVehiculo();
            Trayecto trayecto = servicio.getMiTrayecto();
            System.out.printf("ID: %d | Vehículo: %s | Trayecto: %s | Costo: %.2f | Inicio: %s | Fin: %s%n",
                    servicio.getId(), vehiculo == null ? "Sin vehículo" : vehiculo.getPlaca(),
                    trayecto == null ? "Sin trayecto" : String.valueOf(trayecto.getId()), servicio.getCosto(),
                    servicio.getFechaInicio(), servicio.getFechaFin());
        }
    }

    private void eliminarServicio() {
        ServicioTransporte servicio = seleccionarServicio();
        if (servicio != null) {
            boolean enUso = servicio.getMisItinerariosTransporte() != null
                    && !servicio.getMisItinerariosTransporte().isEmpty();
            if (enUso) {
                System.out.println("No se puede eliminar: el servicio pertenece a uno o más itinerarios.");
            } else {
                if (servicio.getMiVehiculo() != null) {
                    servicio.getMiVehiculo().eliminarServicioTransporte(servicio);
                }
                if (servicio.getMiTrayecto() != null) {
                    servicio.getMiTrayecto().eliminarServicioTransporte(servicio);
                }
                System.out.println("Servicio eliminado.");
            }
        }
    }

    private void editarServicio() {
        ServicioTransporte servicio = seleccionarServicio();
        if (servicio == null) {
            return;
        }
        java.time.LocalDateTime inicio = ConsolaUtils.leerFechaHora(
                "Fecha y hora de inicio (AAAA-MM-DD HH:mm): ");
        java.time.LocalDateTime fin = ConsolaUtils.leerFechaHora(
                "Fecha y hora de fin (AAAA-MM-DD HH:mm): ");
        if (fin.isBefore(inicio)) {
            System.out.println("La fecha y hora de fin no puede ser anterior al inicio.");
            return;
        }
        servicio.setFechaInicio(inicio);
        servicio.setFechaFin(fin);
        servicio.setCosto(leerNoNegativo("Costo: "));
        System.out.println("Servicio actualizado.");
    }

    private Aerolinea seleccionarAerolinea() {
        if (agencia.getAerolineas() == null || agencia.getAerolineas().isEmpty()) {
            System.out.println("No hay aerolíneas registradas.");
            return null;
        }
        listarAerolineas();
        int id = ConsolaUtils.leerEntero("ID de la aerolínea: ");
        for (Aerolinea aerolinea : agencia.getAerolineas()) {
            if (aerolinea != null && aerolinea.getId() == id) {
                return aerolinea;
            }
        }
        System.out.println("No existe una aerolínea con ese ID.");
        return null;
    }

    private Aeronave seleccionarAeronave() {
        LinkedList<Aeronave> aeronaves = obtenerAeronaves();
        if (aeronaves.isEmpty()) {
            System.out.println("No hay aeronaves registradas.");
            return null;
        }
        listarAeronaves();
        int id = ConsolaUtils.leerEntero("ID de la aeronave: ");
        for (Aeronave aeronave : aeronaves) {
            if (aeronave.getId() == id) {
                return aeronave;
            }
        }
        System.out.println("No existe una aeronave con ese ID.");
        return null;
    }

    private Carro seleccionarCarro() {
        LinkedList<Carro> carros = obtenerCarros();
        if (carros.isEmpty()) {
            System.out.println("No hay carros registrados.");
            return null;
        }
        listarCarros();
        int id = ConsolaUtils.leerEntero("ID del carro: ");
        for (Carro carro : carros) {
            if (carro.getId() == id) {
                return carro;
            }
        }
        System.out.println("No existe un carro con ese ID.");
        return null;
    }

    private Hotel seleccionarHotel() {
        LinkedList<Hotel> hoteles = agencia.getHoteles();
        if (hoteles == null || hoteles.isEmpty()) {
            System.out.println("No hay hoteles registrados.");
            return null;
        }
        for (Hotel hotel : hoteles) {
            if (hotel != null) {
                System.out.printf("ID: %d | %s%n", hotel.getId(), hotel.getNombre());
            }
        }
        int id = ConsolaUtils.leerEntero("ID del hotel: ");
        return agencia.buscarHotelPorId(id);
    }

    private Municipio seleccionarMunicipio(String tipo) {
        LinkedList<Municipio> municipios = agencia.getMunicipios();
        if (municipios == null || municipios.isEmpty()) {
            System.out.println("No hay municipios registrados.");
            return null;
        }
        for (Municipio municipio : municipios) {
            if (municipio != null) {
                System.out.printf("ID: %d | %s, %s%n", municipio.getId(), municipio.getNombre(),
                        municipio.getDepartamento());
            }
        }
        int id = ConsolaUtils.leerEntero("ID del municipio de " + tipo + ": ");
        return agencia.buscarMunicipioPorId(id);
    }

    private Trayecto seleccionarTrayecto() {
        LinkedList<Trayecto> trayectos = obtenerTrayectos();
        if (trayectos.isEmpty()) {
            System.out.println("No hay trayectos registrados.");
            return null;
        }
        listarTrayectos();
        int id = ConsolaUtils.leerEntero("ID del trayecto: ");
        for (Trayecto trayecto : trayectos) {
            if (trayecto.getId() == id) {
                return trayecto;
            }
        }
        System.out.println("No existe un trayecto con ese ID.");
        return null;
    }

    private Vehiculo seleccionarVehiculo() {
        LinkedList<Vehiculo> vehiculos = obtenerVehiculos();
        if (vehiculos.isEmpty()) {
            System.out.println("No hay vehículos registrados.");
            return null;
        }
        for (Vehiculo vehiculo : vehiculos) {
            System.out.printf("ID: %d | %s | %s %s | Capacidad: %d%n", vehiculo.getId(),
                    vehiculo.getTipoTransporte(), vehiculo.getMarca(), vehiculo.getModelo(), vehiculo.getCapacidad());
        }
        int id = ConsolaUtils.leerEntero("ID del vehículo: ");
        for (Vehiculo vehiculo : vehiculos) {
            if (vehiculo.getId() == id) {
                return vehiculo;
            }
        }
        System.out.println("No existe un vehículo con ese ID.");
        return null;
    }

    private ServicioTransporte seleccionarServicio() {
        LinkedList<ServicioTransporte> servicios = obtenerServicios();
        if (servicios.isEmpty()) {
            System.out.println("No hay servicios registrados.");
            return null;
        }
        listarServicios();
        int id = ConsolaUtils.leerEntero("ID del servicio: ");
        for (ServicioTransporte servicio : servicios) {
            if (servicio.getId() == id) {
                return servicio;
            }
        }
        System.out.println("No existe un servicio con ese ID.");
        return null;
    }

    private LinkedList<Aeronave> obtenerAeronaves() {
        LinkedList<Aeronave> resultado = new LinkedList<>();
        if (agencia.getAerolineas() != null) {
            for (Aerolinea aerolinea : agencia.getAerolineas()) {
                if (aerolinea != null && aerolinea.getMisAeronaves() != null) {
                    for (Aeronave aeronave : aerolinea.getMisAeronaves()) {
                        if (aeronave != null && !resultado.contains(aeronave)) {
                            resultado.add(aeronave);
                        }
                    }
                }
            }
        }
        return resultado;
    }

    private LinkedList<Carro> obtenerCarros() {
        LinkedList<Carro> resultado = new LinkedList<>();
        if (agencia.getHoteles() != null) {
            for (Hotel hotel : agencia.getHoteles()) {
                if (hotel != null && hotel.getMisCarros() != null) {
                    for (Carro carro : hotel.getMisCarros()) {
                        if (carro != null && !resultado.contains(carro)) {
                            resultado.add(carro);
                        }
                    }
                }
            }
        }
        return resultado;
    }

    private LinkedList<Vehiculo> obtenerVehiculos() {
        LinkedList<Vehiculo> resultado = new LinkedList<>();
        resultado.addAll(obtenerAeronaves());
        resultado.addAll(obtenerCarros());
        return resultado;
    }

    private LinkedList<Trayecto> obtenerTrayectos() {
        LinkedList<Trayecto> resultado = new LinkedList<>();
        if (agencia.getMunicipios() != null) {
            for (Municipio municipio : agencia.getMunicipios()) {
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

    private LinkedList<ServicioTransporte> obtenerServicios() {
        LinkedList<ServicioTransporte> resultado = new LinkedList<>();
        for (Vehiculo vehiculo : obtenerVehiculos()) {
            if (vehiculo.getServiciosTransporte() != null) {
                for (ServicioTransporte servicio : vehiculo.getServiciosTransporte()) {
                    if (servicio != null && !resultado.contains(servicio)) {
                        resultado.add(servicio);
                    }
                }
            }
        }
        for (Trayecto trayecto : obtenerTrayectos()) {
            if (trayecto.getServiciosTransporte() != null) {
                for (ServicioTransporte servicio : trayecto.getServiciosTransporte()) {
                    if (servicio != null && !resultado.contains(servicio)) {
                        resultado.add(servicio);
                    }
                }
            }
        }
        return resultado;
    }

    private int leerIdNuevo(String mensaje, LinkedList<?> registros) {
        while (true) {
            int id = ConsolaUtils.leerEntero(mensaje);
            boolean existe = false;
            if (registros != null) {
                for (Object registro : registros) {
                    if (registro instanceof Aerolinea && ((Aerolinea) registro).getId() == id
                            || registro instanceof Aeronave && ((Aeronave) registro).getId() == id
                            || registro instanceof Carro && ((Carro) registro).getId() == id
                            || registro instanceof Trayecto && ((Trayecto) registro).getId() == id
                            || registro instanceof ServicioTransporte && ((ServicioTransporte) registro).getId() == id) {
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

    private double leerPositivoDouble(String mensaje) {
        while (true) {
            double valor = ConsolaUtils.leerDouble(mensaje);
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

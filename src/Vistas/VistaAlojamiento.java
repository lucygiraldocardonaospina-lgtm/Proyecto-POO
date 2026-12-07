package Vistas;

import Modelos.Habitacion;
import Modelos.Hotel;
import Modelos.Municipio;
import Servicios.Agencia;

import java.util.LinkedList;

public class VistaAlojamiento {
    private final Agencia agencia;

    public VistaAlojamiento(Agencia agencia) {
        this.agencia = agencia;
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n--- Gestión de Alojamiento ---");
            System.out.println("1. Gestionar municipios");
            System.out.println("2. Gestionar hoteles");
            System.out.println("3. Gestionar habitaciones");
            System.out.println("0. Volver");
            opcion = leerOpcion(0, 3);
            if (opcion == 1) {
                menuMunicipios();
            } else if (opcion == 2) {
                menuHoteles();
            } else if (opcion == 3) {
                menuHabitaciones();
            }
        } while (opcion != 0);
    }

    private void menuMunicipios() {
        int opcion;
        do {
            System.out.println("\n--- Municipios ---");
            System.out.println("1. Crear");
            System.out.println("2. Listar");
            System.out.println("3. Editar");
            System.out.println("4. Eliminar");
            System.out.println("0. Volver");
            opcion = leerOpcion(0, 4);
            if (opcion == 1) {
                crearMunicipio();
            } else if (opcion == 2) {
                listarMunicipios();
            } else if (opcion == 3) {
                editarMunicipio();
            } else if (opcion == 4) {
                eliminarMunicipio();
            }
        } while (opcion != 0);
    }

    private void menuHoteles() {
        int opcion;
        do {
            System.out.println("\n--- Hoteles ---");
            System.out.println("1. Crear");
            System.out.println("2. Listar");
            System.out.println("3. Editar");
            System.out.println("4. Eliminar");
            System.out.println("5. Asociar hotel a municipio");
            System.out.println("0. Volver");
            opcion = leerOpcion(0, 5);
            if (opcion == 1) {
                crearHotel();
            } else if (opcion == 2) {
                listarHoteles();
            } else if (opcion == 3) {
                editarHotel();
            } else if (opcion == 4) {
                eliminarHotel();
            } else if (opcion == 5) {
                asociarHotelAMunicipio();
            }
        } while (opcion != 0);
    }

    private void menuHabitaciones() {
        int opcion;
        do {
            System.out.println("\n--- Habitaciones ---");
            System.out.println("1. Crear");
            System.out.println("2. Listar");
            System.out.println("3. Editar");
            System.out.println("4. Eliminar");
            System.out.println("5. Asociar habitación a hotel");
            System.out.println("0. Volver");
            opcion = leerOpcion(0, 5);
            if (opcion == 1) {
                crearHabitacion();
            } else if (opcion == 2) {
                listarHabitaciones();
            } else if (opcion == 3) {
                editarHabitacion();
            } else if (opcion == 4) {
                eliminarHabitacion();
            } else if (opcion == 5) {
                asociarHabitacionAHotel();
            }
        } while (opcion != 0);
    }

    private void crearMunicipio() {
        int id = leerIdNuevo("ID del municipio: ", 1);
        Municipio municipio = new Municipio(id, ConsolaUtils.leerTexto("Nombre: "),
                ConsolaUtils.leerTexto("Departamento: "));
        System.out.println(agencia.agregarMunicipio(municipio) ? "Municipio creado."
                : "No se pudo crear el municipio.");
    }

    private void listarMunicipios() {
        LinkedList<Municipio> municipios = agencia.listarMunicipios();
        if (municipios.isEmpty()) {
            System.out.println("No hay municipios registrados.");
            return;
        }
        for (Municipio municipio : municipios) {
            System.out.printf("ID: %d | Municipio: %s | Departamento: %s | Hoteles: %d%n",
                    municipio.getId(), municipio.getNombre(), municipio.getDepartamento(),
                    municipio.getMisHoteles() == null ? 0 : municipio.getMisHoteles().size());
        }
    }

    private void editarMunicipio() {
        if (agencia.listarMunicipios().isEmpty()) {
            System.out.println("No hay municipios para editar.");
            return;
        }
        listarMunicipios();
        int id = ConsolaUtils.leerEntero("ID del municipio que desea editar: ");
        if (agencia.buscarMunicipioPorId(id) == null) {
            System.out.println("No existe un municipio con ese ID.");
            return;
        }
        Municipio actualizado = new Municipio(id, ConsolaUtils.leerTexto("Nombre: "),
                ConsolaUtils.leerTexto("Departamento: "));
        System.out.println(agencia.actualizarMunicipio(actualizado) ? "Municipio actualizado."
                : "No se pudo actualizar el municipio.");
    }

    private void eliminarMunicipio() {
        if (agencia.listarMunicipios().isEmpty()) {
            System.out.println("No hay municipios para eliminar.");
            return;
        }
        listarMunicipios();
        int id = ConsolaUtils.leerEntero("ID del municipio que desea eliminar: ");
        System.out.println(agencia.eliminarMunicipioPorId(id) ? "Municipio eliminado."
                : "No se pudo eliminar: revise el ID y que no tenga hoteles asociados.");
    }

    private void crearHotel() {
        if (agencia.listarMunicipios().isEmpty()) {
            System.out.println("Debe registrar un municipio antes de crear un hotel.");
            return;
        }
        int id = leerIdNuevo("ID del hotel: ", 2);
        Municipio municipio = seleccionarMunicipio();
        if (municipio == null) {
            return;
        }
        Hotel hotel = new Hotel(id, ConsolaUtils.leerTexto("Nombre: "),
                ConsolaUtils.leerTexto("Dirección: "), leerEstrellas(), municipio);
        System.out.println(agencia.agregarHotel(hotel) ? "Hotel creado y asociado al municipio."
                : "No se pudo crear el hotel.");
    }

    private void listarHoteles() {
        LinkedList<Hotel> hoteles = agencia.listarHoteles();
        if (hoteles.isEmpty()) {
            System.out.println("No hay hoteles registrados.");
            return;
        }
        for (Hotel hotel : hoteles) {
            String municipio = hotel.getMiMunicipio() == null ? "Sin municipio"
                    : hotel.getMiMunicipio().getNombre() + " (ID " + hotel.getMiMunicipio().getId() + ")";
            System.out.printf("ID: %d | Hotel: %s | Dirección: %s | Estrellas: %d | Municipio: %s | Habitaciones: %d%n",
                    hotel.getId(), hotel.getNombre(), hotel.getDireccion(), hotel.getEstrellas(), municipio,
                    hotel.getMisHabitaciones() == null ? 0 : hotel.getMisHabitaciones().size());
        }
    }

    private void editarHotel() {
        if (agencia.listarHoteles().isEmpty()) {
            System.out.println("No hay hoteles para editar.");
            return;
        }
        if (agencia.listarMunicipios().isEmpty()) {
            System.out.println("No hay municipios registrados para asociar.");
            return;
        }
        listarHoteles();
        int id = ConsolaUtils.leerEntero("ID del hotel que desea editar: ");
        Hotel actual = agencia.buscarHotelPorId(id);
        if (actual == null) {
            System.out.println("No existe un hotel con ese ID.");
            return;
        }
        Municipio municipio = seleccionarMunicipio();
        if (municipio == null) {
            return;
        }
        Hotel actualizado = new Hotel(id, ConsolaUtils.leerTexto("Nombre: "),
                ConsolaUtils.leerTexto("Dirección: "), leerEstrellas(), municipio);
        System.out.println(agencia.actualizarHotel(actualizado) ? "Hotel actualizado."
                : "No se pudo actualizar el hotel.");
    }

    private void eliminarHotel() {
        if (agencia.listarHoteles().isEmpty()) {
            System.out.println("No hay hoteles para eliminar.");
            return;
        }
        listarHoteles();
        int id = ConsolaUtils.leerEntero("ID del hotel que desea eliminar: ");
        System.out.println(agencia.eliminarHotelPorId(id) ? "Hotel eliminado."
                : "No se pudo eliminar: revise el ID y que no tenga habitaciones asociadas.");
    }

    private void asociarHotelAMunicipio() {
        if (agencia.listarHoteles().isEmpty()) {
            System.out.println("No hay hoteles registrados para asociar.");
            return;
        }
        if (agencia.listarMunicipios().isEmpty()) {
            System.out.println("No hay municipios registrados para asociar.");
            return;
        }
        listarHoteles();
        int idHotel = ConsolaUtils.leerEntero("ID del hotel: ");
        if (agencia.buscarHotelPorId(idHotel) == null) {
            System.out.println("No existe un hotel con ese ID.");
            return;
        }
        Municipio municipio = seleccionarMunicipio();
        if (municipio != null) {
            System.out.println(agencia.asociarHotelAMunicipio(idHotel, municipio.getId())
                    ? "Hotel asociado al municipio."
                    : "No se pudo asociar el hotel.");
        }
    }

    private void crearHabitacion() {
        if (agencia.listarHoteles().isEmpty()) {
            System.out.println("Debe registrar un hotel antes de crear una habitación.");
            return;
        }
        int id = leerIdNuevo("ID de la habitación: ", 3);
        Hotel hotel = seleccionarHotel();
        if (hotel == null) {
            return;
        }
        Habitacion habitacion = new Habitacion(id, ConsolaUtils.leerTexto("Número: "),
                ConsolaUtils.leerTexto("Tipo: "), leerPositivo("Capacidad: "),
                leerNoNegativo("Precio por noche: "), hotel);
        System.out.println(agencia.agregarHabitacion(habitacion) ? "Habitación creada y asociada al hotel."
                : "No se pudo crear la habitación.");
    }

    private void listarHabitaciones() {
        LinkedList<Habitacion> habitaciones = agencia.listarHabitaciones();
        if (habitaciones.isEmpty()) {
            System.out.println("No hay habitaciones registradas.");
            return;
        }
        for (Habitacion habitacion : habitaciones) {
            String hotel = habitacion.getMiHotel() == null ? "Sin hotel"
                    : habitacion.getMiHotel().getNombre() + " (ID " + habitacion.getMiHotel().getId() + ")";
            System.out.printf("ID: %d | Número: %s | Tipo: %s | Capacidad: %d | Precio/noche: %.2f | Hotel: %s%n",
                    habitacion.getId(), habitacion.getNumero(), habitacion.getTipo(), habitacion.getCapacidad(),
                    habitacion.getPrecioNoche(), hotel);
        }
    }

    private void editarHabitacion() {
        if (agencia.listarHabitaciones().isEmpty()) {
            System.out.println("No hay habitaciones para editar.");
            return;
        }
        if (agencia.listarHoteles().isEmpty()) {
            System.out.println("No hay hoteles registrados para asociar.");
            return;
        }
        listarHabitaciones();
        int id = ConsolaUtils.leerEntero("ID de la habitación que desea editar: ");
        if (agencia.buscarHabitacionPorId(id) == null) {
            System.out.println("No existe una habitación con ese ID.");
            return;
        }
        Hotel hotel = seleccionarHotel();
        if (hotel == null) {
            return;
        }
        Habitacion actualizada = new Habitacion(id, ConsolaUtils.leerTexto("Número: "),
                ConsolaUtils.leerTexto("Tipo: "), leerPositivo("Capacidad: "),
                leerNoNegativo("Precio por noche: "), hotel);
        System.out.println(agencia.actualizarHabitacion(actualizada) ? "Habitación actualizada."
                : "No se pudo actualizar la habitación.");
    }

    private void eliminarHabitacion() {
        if (agencia.listarHabitaciones().isEmpty()) {
            System.out.println("No hay habitaciones para eliminar.");
            return;
        }
        listarHabitaciones();
        int id = ConsolaUtils.leerEntero("ID de la habitación que desea eliminar: ");
        System.out.println(agencia.eliminarHabitacionPorId(id) ? "Habitación eliminada."
                : "No se pudo eliminar: revise el ID y sus reservas asociadas.");
    }

    private void asociarHabitacionAHotel() {
        if (agencia.listarHabitaciones().isEmpty()) {
            System.out.println("No hay habitaciones registradas para asociar.");
            return;
        }
        if (agencia.listarHoteles().isEmpty()) {
            System.out.println("No hay hoteles registrados para asociar.");
            return;
        }
        listarHabitaciones();
        int idHabitacion = ConsolaUtils.leerEntero("ID de la habitación: ");
        if (agencia.buscarHabitacionPorId(idHabitacion) == null) {
            System.out.println("No existe una habitación con ese ID.");
            return;
        }
        Hotel hotel = seleccionarHotel();
        if (hotel != null) {
            System.out.println(agencia.asociarHabitacionAHotel(idHabitacion, hotel.getId())
                    ? "Habitación asociada al hotel."
                    : "No se pudo asociar la habitación.");
        }
    }

    private Municipio seleccionarMunicipio() {
        LinkedList<Municipio> municipios = agencia.listarMunicipios();
        if (municipios.isEmpty()) {
            System.out.println("No hay municipios registrados.");
            return null;
        }
        listarMunicipios();
        int id = ConsolaUtils.leerEntero("ID del municipio: ");
        Municipio municipio = agencia.buscarMunicipioPorId(id);
        if (municipio == null) {
            System.out.println("No existe un municipio con ese ID.");
        }
        return municipio;
    }

    private Hotel seleccionarHotel() {
        LinkedList<Hotel> hoteles = agencia.listarHoteles();
        if (hoteles.isEmpty()) {
            System.out.println("No hay hoteles registrados.");
            return null;
        }
        listarHoteles();
        int id = ConsolaUtils.leerEntero("ID del hotel: ");
        Hotel hotel = agencia.buscarHotelPorId(id);
        if (hotel == null) {
            System.out.println("No existe un hotel con ese ID.");
        }
        return hotel;
    }

    private int leerIdNuevo(String mensaje, int tipo) {
        while (true) {
            int id = ConsolaUtils.leerEntero(mensaje);
            boolean existe;
            if (tipo == 1) {
                existe = agencia.buscarMunicipioPorId(id) != null;
            } else if (tipo == 2) {
                existe = agencia.buscarHotelPorId(id) != null;
            } else {
                existe = agencia.buscarHabitacionPorId(id) != null;
            }
            if (id > 0 && !existe) {
                return id;
            }
            System.out.println("El ID debe ser positivo y no estar registrado.");
        }
    }

    private int leerEstrellas() {
        while (true) {
            int estrellas = ConsolaUtils.leerEntero("Estrellas (1-5): ");
            if (estrellas >= 1 && estrellas <= 5) {
                return estrellas;
            }
            System.out.println("Las estrellas deben estar entre 1 y 5.");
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

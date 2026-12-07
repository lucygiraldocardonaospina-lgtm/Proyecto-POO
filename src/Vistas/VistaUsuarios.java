package Vistas;

import Modelos.Cliente;
import Modelos.Guia;
import Servicios.Agencia;

public class VistaUsuarios {
    private final Agencia agencia;

    public VistaUsuarios(Agencia agencia) {
        this.agencia = agencia;
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n--- Gestión de Usuarios ---");
            System.out.println("1. Gestionar clientes");
            System.out.println("2. Gestionar guías");
            System.out.println("0. Volver");
            opcion = leerOpcion(0, 2);
            if (opcion == 1) {
                menuClientes();
            } else if (opcion == 2) {
                menuGuias();
            }
        } while (opcion != 0);
    }

    private void menuClientes() {
        int opcion;
        do {
            System.out.println("\n--- Clientes ---");
            System.out.println("1. Crear");
            System.out.println("2. Listar");
            System.out.println("3. Editar");
            System.out.println("4. Eliminar");
            System.out.println("0. Volver");
            opcion = leerOpcion(0, 4);
            if (opcion == 1) {
                crearCliente();
            } else if (opcion == 2) {
                listarClientes();
            } else if (opcion == 3) {
                editarCliente();
            } else if (opcion == 4) {
                eliminarCliente();
            }
        } while (opcion != 0);
    }

    private void menuGuias() {
        int opcion;
        do {
            System.out.println("\n--- Guías ---");
            System.out.println("1. Crear");
            System.out.println("2. Listar");
            System.out.println("3. Editar");
            System.out.println("4. Eliminar");
            System.out.println("0. Volver");
            opcion = leerOpcion(0, 4);
            if (opcion == 1) {
                crearGuia();
            } else if (opcion == 2) {
                listarGuias();
            } else if (opcion == 3) {
                editarGuia();
            } else if (opcion == 4) {
                eliminarGuia();
            }
        } while (opcion != 0);
    }

    private void crearCliente() {
        int id = leerIdNuevo(true);
        String documento = ConsolaUtils.leerTexto("Documento: ");
        if (agencia.buscarClientePorDocumento(documento) != null) {
            System.out.println("Ya existe un cliente con ese documento.");
            return;
        }
        Cliente cliente = new Cliente(id, documento, ConsolaUtils.leerTexto("Nombre: "),
                ConsolaUtils.leerTexto("Correo: "), ConsolaUtils.leerTexto("Teléfono: "),
                ConsolaUtils.leerTexto("Contraseña: "), ConsolaUtils.leerTexto("Dirección: "));
        System.out.println(agencia.agregarCliente(cliente) ? "Cliente creado." : "No se pudo crear el cliente.");
    }

    private void listarClientes() {
        if (agencia.listarClientes().isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        for (Cliente cliente : agencia.listarClientes()) {
            System.out.printf("ID: %d | Documento: %s | Nombre: %s | Correo: %s | Teléfono: %s | Dirección: %s%n",
                    cliente.getId(), cliente.getDocumento(), cliente.getNombre(), cliente.getCorreo(),
                    cliente.getTelefono(), cliente.getDireccion());
        }
    }

    private void editarCliente() {
        if (agencia.listarClientes().isEmpty()) {
            System.out.println("No hay clientes para editar.");
            return;
        }
        listarClientes();
        int id = ConsolaUtils.leerEntero("ID del cliente que desea editar: ");
        Cliente actual = agencia.buscarClientePorId(id);
        if (actual == null) {
            System.out.println("No existe un cliente con ese ID.");
            return;
        }
        String documento = ConsolaUtils.leerTexto("Documento: ");
        Cliente porDocumento = agencia.buscarClientePorDocumento(documento);
        if (porDocumento != null && porDocumento.getId() != id) {
            System.out.println("Otro cliente ya tiene ese documento.");
            return;
        }
        Cliente actualizado = new Cliente(id, documento, ConsolaUtils.leerTexto("Nombre: "),
                ConsolaUtils.leerTexto("Correo: "), ConsolaUtils.leerTexto("Teléfono: "),
                ConsolaUtils.leerTexto("Contraseña: "), ConsolaUtils.leerTexto("Dirección: "));
        System.out.println(agencia.actualizarCliente(actualizado) ? "Cliente actualizado."
                : "No se pudo actualizar el cliente.");
    }

    private void eliminarCliente() {
        if (agencia.listarClientes().isEmpty()) {
            System.out.println("No hay clientes para eliminar.");
            return;
        }
        listarClientes();
        int id = ConsolaUtils.leerEntero("ID del cliente que desea eliminar: ");
        System.out.println(agencia.eliminarClientePorId(id) ? "Cliente eliminado."
                : "No existe un cliente con ese ID.");
    }

    private void crearGuia() {
        int id = leerIdNuevo(false);
        String documento = ConsolaUtils.leerTexto("Documento: ");
        if (agencia.buscarGuiaPorDocumento(documento) != null) {
            System.out.println("Ya existe un guía con ese documento.");
            return;
        }
        Guia guia = new Guia(id, documento, ConsolaUtils.leerTexto("Nombre: "),
                ConsolaUtils.leerTexto("Correo: "), ConsolaUtils.leerTexto("Teléfono: "),
                ConsolaUtils.leerTexto("Contraseña: "), ConsolaUtils.leerTexto("Licencia: "),
                ConsolaUtils.leerTexto("Idiomas: "));
        System.out.println(agencia.agregarGuia(guia) ? "Guía creado." : "No se pudo crear el guía.");
    }

    private void listarGuias() {
        if (agencia.listarGuias().isEmpty()) {
            System.out.println("No hay guías registrados.");
            return;
        }
        for (Guia guia : agencia.listarGuias()) {
            System.out.printf("ID: %d | Documento: %s | Nombre: %s | Correo: %s | Teléfono: %s"
                            + " | Licencia: %s | Idiomas: %s%n",
                    guia.getId(), guia.getDocumento(), guia.getNombre(), guia.getCorreo(),
                    guia.getTelefono(), guia.getLicencia(), guia.getIdiomas());
        }
    }

    private void editarGuia() {
        if (agencia.listarGuias().isEmpty()) {
            System.out.println("No hay guías para editar.");
            return;
        }
        listarGuias();
        int id = ConsolaUtils.leerEntero("ID del guía que desea editar: ");
        Guia actual = agencia.buscarGuiaPorId(id);
        if (actual == null) {
            System.out.println("No existe un guía con ese ID.");
            return;
        }
        String documento = ConsolaUtils.leerTexto("Documento: ");
        Guia porDocumento = agencia.buscarGuiaPorDocumento(documento);
        if (porDocumento != null && porDocumento.getId() != id) {
            System.out.println("Otro guía ya tiene ese documento.");
            return;
        }
        Guia actualizado = new Guia(id, documento, ConsolaUtils.leerTexto("Nombre: "),
                ConsolaUtils.leerTexto("Correo: "), ConsolaUtils.leerTexto("Teléfono: "),
                ConsolaUtils.leerTexto("Contraseña: "), ConsolaUtils.leerTexto("Licencia: "),
                ConsolaUtils.leerTexto("Idiomas: "));
        System.out.println(agencia.actualizarGuia(actualizado) ? "Guía actualizado."
                : "No se pudo actualizar el guía.");
    }

    private void eliminarGuia() {
        if (agencia.listarGuias().isEmpty()) {
            System.out.println("No hay guías para eliminar.");
            return;
        }
        listarGuias();
        int id = ConsolaUtils.leerEntero("ID del guía que desea eliminar: ");
        System.out.println(agencia.eliminarGuiaPorId(id) ? "Guía eliminado."
                : "No existe un guía con ese ID.");
    }

    private int leerIdNuevo(boolean cliente) {
        while (true) {
            int id = ConsolaUtils.leerEntero("ID: ");
            if (id > 0 && (cliente ? agencia.buscarClientePorId(id) : agencia.buscarGuiaPorId(id)) == null) {
                return id;
            }
            System.out.println("El ID debe ser positivo y no estar registrado.");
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

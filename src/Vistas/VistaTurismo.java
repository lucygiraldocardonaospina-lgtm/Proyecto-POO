package Vistas;

import Modelos.ActividadGuia;
import Modelos.ActividadPlan;
import Modelos.ActividadTuristica;
import Modelos.Guia;
import Modelos.Municipio;
import Modelos.Plan;
import Servicios.Agencia;

import java.util.LinkedList;

public class VistaTurismo {
    private final Agencia agencia;

    public VistaTurismo(Agencia agencia) {
        this.agencia = agencia;
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n--- Gestión de Turismo ---");
            System.out.println("1. Gestionar actividades turísticas");
            System.out.println("2. Gestionar planes");
            System.out.println("3. Asociar actividad a plan");
            System.out.println("4. Asignar guía a actividad");
            System.out.println("5. Retirar actividad de un plan");
            System.out.println("6. Listar o retirar asignación de guía");
            System.out.println("0. Volver");
            opcion = leerOpcion(0, 6);
            if (opcion == 1) {
                menuActividades();
            } else if (opcion == 2) {
                menuPlanes();
            } else if (opcion == 3) {
                asociarActividadAPlan();
            } else if (opcion == 4) {
                asignarGuia();
            } else if (opcion == 5) {
                retirarActividadDePlan();
            } else if (opcion == 6) {
                gestionarAsignacionesGuia();
            }
        } while (opcion != 0);
    }

    private void menuActividades() {
        int opcion;
        do {
            System.out.println("\n--- Actividades turísticas ---");
            System.out.println("1. Crear");
            System.out.println("2. Listar");
            System.out.println("3. Editar");
            System.out.println("4. Eliminar");
            System.out.println("0. Volver");
            opcion = leerOpcion(0, 4);
            if (opcion == 1) {
                crearActividad();
            } else if (opcion == 2) {
                listarActividades();
            } else if (opcion == 3) {
                editarActividad();
            } else if (opcion == 4) {
                eliminarActividad();
            }
        } while (opcion != 0);
    }

    private void menuPlanes() {
        int opcion;
        do {
            System.out.println("\n--- Planes ---");
            System.out.println("1. Crear");
            System.out.println("2. Listar");
            System.out.println("3. Editar");
            System.out.println("4. Eliminar");
            System.out.println("0. Volver");
            opcion = leerOpcion(0, 4);
            if (opcion == 1) {
                crearPlan();
            } else if (opcion == 2) {
                listarPlanes();
            } else if (opcion == 3) {
                editarPlan();
            } else if (opcion == 4) {
                eliminarPlan();
            }
        } while (opcion != 0);
    }

    private void crearActividad() {
        Municipio municipio = seleccionarMunicipio();
        if (municipio == null) {
            return;
        }
        int id = leerIdNuevo("ID de la actividad: ", agencia.getActividadesTuristicas());
        ActividadTuristica actividad = new ActividadTuristica(id, ConsolaUtils.leerTexto("Nombre: "),
                ConsolaUtils.leerTexto("Descripción: "), leerPositivoDouble("Duración en horas: "),
                leerNoNegativo("Precio: "), municipio);
        if (agencia.agregarActividadTuristica(actividad)) {
            municipio.agregarActividad(actividad);
            System.out.println("Actividad creada y asociada al municipio.");
        } else {
            System.out.println("No se pudo crear la actividad.");
        }
    }

    private void listarActividades() {
        LinkedList<ActividadTuristica> actividades = agencia.getActividadesTuristicas();
        if (actividades == null || actividades.isEmpty()) {
            System.out.println("No hay actividades registradas.");
            return;
        }
        for (ActividadTuristica actividad : actividades) {
            if (actividad != null) {
                String municipio = actividad.getMiMunicipio() == null ? "Sin municipio"
                        : actividad.getMiMunicipio().getNombre() + " (ID " + actividad.getMiMunicipio().getId() + ")";
                System.out.printf("ID: %d | %s | Duración: %.2f h | Precio: %.2f | Municipio: %s%n",
                        actividad.getId(), actividad.getNombre(), actividad.getDuracionHoras(),
                        actividad.getPrecio(), municipio);
            }
        }
    }

    private void editarActividad() {
        if (agencia.getActividadesTuristicas().isEmpty()) {
            System.out.println("No hay actividades para editar.");
            return;
        }
        listarActividades();
        ActividadTuristica actividad = buscarActividad(ConsolaUtils.leerEntero("ID de la actividad: "));
        if (actividad == null) {
            System.out.println("No existe una actividad con ese ID.");
            return;
        }
        Municipio municipio = seleccionarMunicipio();
        if (municipio == null) {
            return;
        }
        Municipio anterior = actividad.getMiMunicipio();
        actividad.setNombre(ConsolaUtils.leerTexto("Nombre: "));
        actividad.setDescripcion(ConsolaUtils.leerTexto("Descripción: "));
        actividad.setDuracionHoras(leerPositivoDouble("Duración en horas: "));
        actividad.setPrecio(leerNoNegativo("Precio: "));
        actividad.setMiMunicipio(municipio);
        if (anterior != null && anterior.getMisActividades() != null) {
            anterior.eliminarActividad(actividad);
        }
        municipio.agregarActividad(actividad);
        System.out.println("Actividad actualizada.");
    }

    private void eliminarActividad() {
        if (agencia.getActividadesTuristicas().isEmpty()) {
            System.out.println("No hay actividades para eliminar.");
            return;
        }
        listarActividades();
        ActividadTuristica actividad = buscarActividad(ConsolaUtils.leerEntero("ID de la actividad: "));
        if (actividad == null) {
            System.out.println("No existe una actividad con ese ID.");
            return;
        }
        boolean relacionada = actividad.getMisActividadesPlan() != null
                && !actividad.getMisActividadesPlan().isEmpty();
        relacionada = relacionada || actividad.getMisActividadesGuia() != null
                && !actividad.getMisActividadesGuia().isEmpty();
        if (relacionada) {
            System.out.println("No se puede eliminar: la actividad está asociada a planes o guías.");
            return;
        }
        if (actividad.getMiMunicipio() != null) {
            actividad.getMiMunicipio().eliminarActividad(actividad);
        }
        System.out.println(agencia.eliminarActividadTuristica(actividad)
                ? "Actividad eliminada." : "No se pudo eliminar la actividad.");
    }

    private void crearPlan() {
        int id = leerIdNuevo("ID del plan: ", agencia.getPlanes());
        Plan plan = new Plan(id, ConsolaUtils.leerTexto("Nombre: "),
                ConsolaUtils.leerTexto("Descripción: "), ConsolaUtils.leerBoolean("¿Es personalizado? (S/N): "));
        System.out.println(agencia.agregarPlan(plan) ? "Plan creado." : "No se pudo crear el plan.");
    }

    private void listarPlanes() {
        LinkedList<Plan> planes = agencia.getPlanes();
        if (planes == null || planes.isEmpty()) {
            System.out.println("No hay planes registrados.");
            return;
        }
        for (Plan plan : planes) {
            if (plan != null) {
                int cantidad = plan.getMisActividadesPlan() == null ? 0 : plan.getMisActividadesPlan().size();
                System.out.printf("ID: %d | %s | Personalizado: %s | Actividades: %d%n",
                        plan.getId(), plan.getNombre(), plan.isPersonalizado() ? "Sí" : "No", cantidad);
            }
        }
    }

    private void editarPlan() {
        if (agencia.getPlanes().isEmpty()) {
            System.out.println("No hay planes para editar.");
            return;
        }
        listarPlanes();
        Plan plan = buscarPlan(ConsolaUtils.leerEntero("ID del plan: "));
        if (plan == null) {
            System.out.println("No existe un plan con ese ID.");
            return;
        }
        plan.setNombre(ConsolaUtils.leerTexto("Nombre: "));
        plan.setDescripcion(ConsolaUtils.leerTexto("Descripción: "));
        plan.setPersonalizado(ConsolaUtils.leerBoolean("¿Es personalizado? (S/N): "));
        System.out.println("Plan actualizado.");
    }

    private void eliminarPlan() {
        if (agencia.getPlanes().isEmpty()) {
            System.out.println("No hay planes para eliminar.");
            return;
        }
        listarPlanes();
        Plan plan = buscarPlan(ConsolaUtils.leerEntero("ID del plan: "));
        if (plan == null) {
            System.out.println("No existe un plan con ese ID.");
            return;
        }
        if (plan.getMisPlanesViaje() != null && !plan.getMisPlanesViaje().isEmpty()) {
            System.out.println("No se puede eliminar: el plan está incluido en viajes.");
            return;
        }
        if (plan.getMisActividadesPlan() != null) {
            for (ActividadPlan actividadPlan : plan.getMisActividadesPlan()) {
                if (actividadPlan != null && actividadPlan.getMiActividad() != null) {
                    actividadPlan.getMiActividad().eliminarActividadPlan(actividadPlan);
                }
            }
        }
        if (plan.getMisActividadesPlan() != null) {
            plan.getMisActividadesPlan().clear();
        }
        System.out.println(agencia.eliminarPlan(plan) ? "Plan eliminado." : "No se pudo eliminar el plan.");
    }

    private void asociarActividadAPlan() {
        Plan plan = seleccionarPlan();
        if (plan == null) {
            return;
        }
        ActividadTuristica actividad = seleccionarActividad();
        if (actividad == null) {
            return;
        }
        int id = leerIdNuevo("ID de la asociación: ", obtenerAsociaciones(plan));
        int orden = leerPositivo("Orden dentro del plan: ");
        ActividadPlan asociacion = new ActividadPlan(id, orden);
        asociacion.setMiPlan(plan);
        asociacion.setMiActividad(actividad);
        if (plan.agregarActividadPlan(asociacion)) {
            actividad.agregarActividadPlan(asociacion);
            System.out.println("Actividad asociada al plan.");
        } else {
            System.out.println("No se pudo asociar la actividad.");
        }
    }

    private void asignarGuia() {
        ActividadTuristica actividad = seleccionarActividad();
        if (actividad == null) {
            return;
        }
        LinkedList<Guia> guias = agencia.getGuias();
        if (guias == null || guias.isEmpty()) {
            System.out.println("No hay guías registrados.");
            return;
        }
        for (Guia guia : guias) {
            if (guia != null) {
                System.out.printf("ID: %d | %s | Licencia: %s%n", guia.getId(), guia.getNombre(), guia.getLicencia());
            }
        }
        Guia guia = buscarGuia(ConsolaUtils.leerEntero("ID del guía: "));
        if (guia == null) {
            System.out.println("No existe un guía con ese ID.");
            return;
        }
        int id = leerIdNuevo("ID de la asignación: ", actividad.getMisActividadesGuia());
        ActividadGuia asignacion = new ActividadGuia(id, ConsolaUtils.leerFechaHora("Fecha y hora (AAAA-MM-DD HH:mm): "),
                ConsolaUtils.leerTexto("Rol del guía: "));
        asignacion.setMiActividad(actividad);
        asignacion.setMiGuia(guia);
        if (actividad.agregarActividadGuia(asignacion)) {
            guia.agregarActividadGuia(asignacion);
            System.out.println("Guía asignado a la actividad.");
        } else {
            System.out.println("No se pudo asignar el guía.");
        }
    }

    private void retirarActividadDePlan() {
        Plan plan = seleccionarPlan();
        if (plan == null) {
            return;
        }
        if (plan.getMisActividadesPlan() == null || plan.getMisActividadesPlan().isEmpty()) {
            System.out.println("El plan no tiene actividades asociadas.");
            return;
        }
        for (ActividadPlan asociacion : plan.getMisActividadesPlan()) {
            if (asociacion != null) {
                ActividadTuristica actividad = asociacion.getMiActividad();
                System.out.printf("ID asociación: %d | Orden: %d | Actividad: %s%n",
                        asociacion.getId(), asociacion.getOrden(),
                        actividad == null ? "No disponible" : actividad.getNombre());
            }
        }
        int id = ConsolaUtils.leerEntero("ID de la asociación que desea retirar: ");
        ActividadPlan seleccionada = null;
        for (ActividadPlan asociacion : plan.getMisActividadesPlan()) {
            if (asociacion != null && asociacion.getId() == id) {
                seleccionada = asociacion;
            }
        }
        if (seleccionada == null) {
            System.out.println("No existe esa asociación en el plan.");
            return;
        }
        plan.eliminarActividadPlan(seleccionada);
        if (seleccionada.getMiActividad() != null) {
            seleccionada.getMiActividad().eliminarActividadPlan(seleccionada);
        }
        System.out.println("Actividad retirada del plan.");
    }

    private void gestionarAsignacionesGuia() {
        LinkedList<ActividadGuia> asignaciones = new LinkedList<>();
        if (agencia.getActividadesTuristicas() != null) {
            for (ActividadTuristica actividad : agencia.getActividadesTuristicas()) {
                if (actividad != null && actividad.getMisActividadesGuia() != null) {
                    for (ActividadGuia asignacion : actividad.getMisActividadesGuia()) {
                        if (asignacion != null && !asignaciones.contains(asignacion)) {
                            asignaciones.add(asignacion);
                        }
                    }
                }
            }
        }
        if (asignaciones.isEmpty()) {
            System.out.println("No hay asignaciones de guías.");
            return;
        }
        for (ActividadGuia asignacion : asignaciones) {
            ActividadTuristica actividad = asignacion.getMiActividad();
            Guia guia = asignacion.getMiGuia();
            System.out.printf("ID: %d | Guía: %s | Actividad: %s | Fecha: %s | Rol: %s%n",
                    asignacion.getId(), guia == null ? "No disponible" : guia.getNombre(),
                    actividad == null ? "No disponible" : actividad.getNombre(),
                    asignacion.getFechaHora(), asignacion.getRol());
        }
        if (ConsolaUtils.leerBoolean("¿Desea retirar una asignación? (S/N): ")) {
            int id = ConsolaUtils.leerEntero("ID de la asignación: ");
            ActividadGuia seleccionada = null;
            for (ActividadGuia asignacion : asignaciones) {
                if (asignacion.getId() == id) {
                    seleccionada = asignacion;
                }
            }
            if (seleccionada == null) {
                System.out.println("No existe una asignación con ese ID.");
            } else {
                if (seleccionada.getMiActividad() != null) {
                    seleccionada.getMiActividad().eliminarActividadGuia(seleccionada);
                }
                if (seleccionada.getMiGuia() != null) {
                    seleccionada.getMiGuia().eliminarActividadGuia(seleccionada);
                }
                System.out.println("Asignación retirada.");
            }
        }
    }

    private LinkedList<ActividadPlan> obtenerAsociaciones(Plan plan) {
        if (plan.getMisActividadesPlan() == null) {
            plan.setMisActividadesPlan(new LinkedList<ActividadPlan>());
        }
        return plan.getMisActividadesPlan();
    }

    private ActividadTuristica buscarActividad(int id) {
        for (ActividadTuristica actividad : agencia.getActividadesTuristicas()) {
            if (actividad != null && actividad.getId() == id) {
                return actividad;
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

    private Guia buscarGuia(int id) {
        for (Guia guia : agencia.getGuias()) {
            if (guia != null && guia.getId() == id) {
                return guia;
            }
        }
        return null;
    }

    private Municipio seleccionarMunicipio() {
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
        Municipio municipio = buscarMunicipio(ConsolaUtils.leerEntero("ID del municipio: "));
        if (municipio == null) {
            System.out.println("No existe un municipio con ese ID.");
        }
        return municipio;
    }

    private Municipio buscarMunicipio(int id) {
        return agencia.buscarMunicipioPorId(id);
    }

    private Plan seleccionarPlan() {
        if (agencia.getPlanes() == null || agencia.getPlanes().isEmpty()) {
            System.out.println("No hay planes registrados.");
            return null;
        }
        listarPlanes();
        Plan plan = buscarPlan(ConsolaUtils.leerEntero("ID del plan: "));
        if (plan == null) {
            System.out.println("No existe un plan con ese ID.");
        }
        return plan;
    }

    private ActividadTuristica seleccionarActividad() {
        if (agencia.getActividadesTuristicas() == null || agencia.getActividadesTuristicas().isEmpty()) {
            System.out.println("No hay actividades registradas.");
            return null;
        }
        listarActividades();
        ActividadTuristica actividad = buscarActividad(ConsolaUtils.leerEntero("ID de la actividad: "));
        if (actividad == null) {
            System.out.println("No existe una actividad con ese ID.");
        }
        return actividad;
    }

    private int leerIdNuevo(String mensaje, LinkedList<?> registros) {
        while (true) {
            int id = ConsolaUtils.leerEntero(mensaje);
            boolean existe = false;
            if (registros != null) {
                for (Object registro : registros) {
                    if (registro instanceof ActividadTuristica && ((ActividadTuristica) registro).getId() == id
                            || registro instanceof Plan && ((Plan) registro).getId() == id
                            || registro instanceof ActividadPlan && ((ActividadPlan) registro).getId() == id
                            || registro instanceof ActividadGuia && ((ActividadGuia) registro).getId() == id) {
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

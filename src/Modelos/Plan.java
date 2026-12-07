package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class Plan implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String nombre;
    private String descripcion;
    private boolean personalizado;
    private LinkedList<ActividadPlan> misActividadesPlan;
    private LinkedList<PlanViaje> misPlanesViaje;

    public Plan(int id, String nombre, String descripcion, boolean personalizado) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.personalizado = personalizado;
        this.misActividadesPlan = new LinkedList<>();
        this.misPlanesViaje = new LinkedList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isPersonalizado() {
        return personalizado;
    }

    public void setPersonalizado(boolean personalizado) {
        this.personalizado = personalizado;
    }

    public LinkedList<ActividadPlan> getMisActividadesPlan() {
        return misActividadesPlan;
    }

    public void setMisActividadesPlan(LinkedList<ActividadPlan> misActividadesPlan) {
        this.misActividadesPlan = misActividadesPlan;
    }

    public LinkedList<PlanViaje> getMisPlanesViaje() {
        return misPlanesViaje;
    }

    public void setMisPlanesViaje(LinkedList<PlanViaje> misPlanesViaje) {
        this.misPlanesViaje = misPlanesViaje;
    }

    // Agrega una actividad de plan si no es nula ni está repetida.
    public boolean agregarActividadPlan(ActividadPlan actividadPlan) {
        if (actividadPlan == null || misActividadesPlan == null || misActividadesPlan.contains(actividadPlan)) {
            return false;
        }
        return misActividadesPlan.add(actividadPlan);
    }

    // Elimina una actividad de plan de esta lista.
    public boolean eliminarActividadPlan(ActividadPlan actividadPlan) {
        return actividadPlan != null && misActividadesPlan != null && misActividadesPlan.remove(actividadPlan);
    }

    // Agrega un plan de viaje si no es nulo ni está repetido.
    public boolean agregarPlanViaje(PlanViaje planViaje) {
        if (planViaje == null || misPlanesViaje == null || misPlanesViaje.contains(planViaje)) {
            return false;
        }
        return misPlanesViaje.add(planViaje);
    }

    // Elimina un plan de viaje de esta lista.
    public boolean eliminarPlanViaje(PlanViaje planViaje) {
        return planViaje != null && misPlanesViaje != null && misPlanesViaje.remove(planViaje);
    }

    // cantidad actividades por plan para viajes viajes que tienen almenos un trayecto terrestre
    public int cantidadActividadesPlanConViajeTrayectoTerrestre () {
        if (misPlanesViaje == null || misActividadesPlan == null) {
            return 0;
        }
        boolean tieneViajeTerrestre = false;
        for (PlanViaje planViaje : misPlanesViaje) {
            if (!tieneViajeTerrestre && planViaje != null && planViaje.getMiViaje() != null
                    && planViaje.getMiViaje().tieneTrayectoTerrestre()) {
                tieneViajeTerrestre = true;
            }
        }
        if (!tieneViajeTerrestre) {
            return 0;
        }
        int cantidad = 0;
        LinkedList<ActividadPlan> actividadesContadas = new LinkedList<>();
        for (ActividadPlan actividad : misActividadesPlan) {
            if (actividad != null && !actividadesContadas.contains(actividad)) {
                actividadesContadas.add(actividad);
                cantidad++;
            }
        }
        return cantidad;
    }

    public boolean tieneActividad (String nombreActividad) {
        for (ActividadPlan AP : misActividadesPlan){
            if (AP.getMiActividad() != null && AP.getMiActividad().getNombre().equalsIgnoreCase(nombreActividad)){
                return true;
            }
        }
        return false;
    }

    public boolean fueContratadoPorClienteConMasDeUnViaje () {
        for (PlanViaje PV : misPlanesViaje){
            if (PV.getMiViaje() != null){
                for (RegistroViaje RV : PV.getMiViaje().getMisRegistroViajes()){
                    if (RV.getMiCliente() != null && RV.getMiCliente().clienteTieneMasDeUnViaje()){
                        return true;
                    }
                }
            }
        }
        return false;
    }

}

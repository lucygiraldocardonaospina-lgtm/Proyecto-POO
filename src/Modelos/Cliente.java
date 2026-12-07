package Modelos;

import java.util.LinkedList;

public class Cliente extends Usuario {
    private static final long serialVersionUID = 1L;

    private String direccion;
    private LinkedList<RegistroViaje> misViajes;


    public Cliente(int id, String documento, String nombre, String correo, String telefono, String contrasena,
                   String direccion) {
        super(id, documento, nombre, correo, telefono, contrasena);
        this.direccion = direccion;
        this.misViajes = new LinkedList<>();

    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public LinkedList<RegistroViaje> getMisViajes() {
        return misViajes;
    }

    public void setMisViajes(LinkedList<RegistroViaje> misViajes) {
        this.misViajes = misViajes;
    }

    // Agrega un registro de viaje si no es nulo ni está repetido.
    public boolean agregarRegistroViaje(RegistroViaje registroViaje) {
        if (registroViaje == null || misViajes == null || misViajes.contains(registroViaje)) {
            return false;
        }
        return misViajes.add(registroViaje);
    }

    // Elimina un registro de viaje de esta lista.
    public boolean eliminarRegistroViaje(RegistroViaje registroViaje) {
        return registroViaje != null && misViajes != null && misViajes.remove(registroViaje);
    }

    @Override
    public String getRol() {
        return "Cliente";
    }

    public double costoTrayectosAereoXCliente () {
        double respuesta = 0;
        if (misViajes == null) {
            return respuesta;
        }
        LinkedList<Viaje> viajesContados = new LinkedList<>();
        for (RegistroViaje registro : misViajes) {
            if (registro != null && registro.getMiViaje() != null
                    && !viajesContados.contains(registro.getMiViaje())) {
                viajesContados.add(registro.getMiViaje());
                respuesta += registro.getMiViaje().costoTrayectoTipoVuelo();
            }
        }
        return respuesta;
    }

    public boolean clienteTieneMasDeUnViaje () {
        if (misViajes == null) {
            return false;
        }
        LinkedList<Viaje> viajesUnicos = new LinkedList<>();
        for (RegistroViaje registro : misViajes) {
            if (registro != null && registro.getMiViaje() != null
                    && !viajesUnicos.contains(registro.getMiViaje())) {
                viajesUnicos.add(registro.getMiViaje());
            }
        }
        return viajesUnicos.size() > 1;
    }

    public boolean usoAerolinea(String nombreAerolinea) {
        if (nombreAerolinea == null || nombreAerolinea.trim().isEmpty() || misViajes == null) {
            return false;
        }
        String aerolineaBuscada = nombreAerolinea.trim();
        for (RegistroViaje registro : misViajes) {
            if (registro != null && registro.getMiViaje() != null
                    && registro.getMiViaje().getMisItinerariosTransporte() != null) {
                for (ItinerarioTransporte itinerario : registro.getMiViaje().getMisItinerariosTransporte()) {
                    if (itinerario != null && itinerario.esAereo()
                            && itinerario.getMiServicioTransporte() != null
                            && itinerario.getMiServicioTransporte().getMiVehiculo() instanceof Aeronave) {
                        Aeronave aeronave = (Aeronave) itinerario.getMiServicioTransporte().getMiVehiculo();
                        if (aeronave.getMiAerolinea() != null && aeronave.getMiAerolinea().getNombre() != null
                                && aeronave.getMiAerolinea().getNombre().trim().equalsIgnoreCase(aerolineaBuscada)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public boolean hizoActividadEnMunicipioEspecifico (String nombreMunicipio){
        if (nombreMunicipio == null || nombreMunicipio.trim().isEmpty() || misViajes == null) {
            return false;
        }
        String municipioBuscado = nombreMunicipio.trim();
        for (RegistroViaje registro : misViajes) {
            if (registro != null && registro.getMiViaje() != null
                    && registro.getMiViaje().getMisPlanes() != null) {
                for (PlanViaje planViaje : registro.getMiViaje().getMisPlanes()) {
                    if (planViaje != null && planViaje.getMiPlan() != null
                            && planViaje.getMiPlan().getMisActividadesPlan() != null) {
                        for (ActividadPlan actividadPlan : planViaje.getMiPlan().getMisActividadesPlan()) {
                            if (actividadPlan != null && actividadPlan.getMiActividad() != null
                                    && actividadPlan.getMiActividad().getMiMunicipio() != null
                                    && actividadPlan.getMiActividad().getMiMunicipio().getNombre() != null
                                    && actividadPlan.getMiActividad().getMiMunicipio().getNombre()
                                    .trim().equalsIgnoreCase(municipioBuscado)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }

        return false;
    }

    public int cantidadViajes () {
        int cantidad = 0;
        for (RegistroViaje RV : misViajes){
            cantidad++;
        }
        return cantidad;
    }

    public int cantidadCarrosDiferentes () {
        LinkedList<Carro> carrosUsados = new LinkedList<>();
        for (RegistroViaje RV : misViajes){
            if (RV.getMiViaje() != null){
                for (ItinerarioTransporte I : RV.getMiViaje().getMisItinerariosTransporte()){
                    if (I.esTerrestre()){
                        Carro carro = (Carro) I.getMiServicioTransporte().getMiVehiculo();
                        if (!carrosUsados.contains(carro)){
                            carrosUsados.add(carro);
                        }
                    }
                }
            }
        }
        return carrosUsados.size();
    }
}

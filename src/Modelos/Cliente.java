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
        for (RegistroViaje R : misViajes){
            if (R.getMiViaje() != null){
                respuesta += R.getMiViaje().costoTrayectoTipoVuelo();
            }
        }
        return respuesta;
    }

    public boolean clienteTieneMasDeUnViaje () {
        int cantidad = 0;
        for(RegistroViaje R : misViajes){
            cantidad++;
        }
        if (cantidad > 1){
            return true;
        }
        return false;
    }

    public boolean usoAerolinea(String nombreAerolinea) {
        for (RegistroViaje RV : misViajes){
            if (RV.getMiViaje() != null){
                for (ItinerarioTransporte I : RV.getMiViaje().getMisItinerariosTransporte()){
                    if (I.getMiServicioTransporte().getMiVehiculo() != null){
                        if (I.getMiServicioTransporte().getMiVehiculo() instanceof Aeronave){
                            Aeronave avion = (Aeronave) I.getMiServicioTransporte().getMiVehiculo();
                            if (avion.getMiAerolinea().getNombre().equals(nombreAerolinea)){
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public boolean hizoActividadEnMunicipioEspecifico (String nombreMunicipio){
        for (RegistroViaje RV : misViajes){
            if (RV.getMiViaje() != null){
                for (PlanViaje PV: RV.getMiViaje().getMisPlanes()){
                    if (PV.getMiPlan() != null){
                        for (ActividadPlan AP : PV.getMiPlan().getMisActividadesPlan()){
                            if (AP.getMiActividad().getMiMunicipio().getNombre().equals(nombreMunicipio)){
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

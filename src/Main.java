import Persistencia.AlmacenamientoBinario;
import Persistencia.AlmacenamientoJSON;
import Persistencia.DatosIniciales;
import Servicios.Agencia;
import Vistas.MenuPrincipal;

public class Main {
    public static void main(String[] args) {
        AlmacenamientoBinario almacenamientoBinario = new AlmacenamientoBinario();
        AlmacenamientoJSON almacenamientoJSON = new AlmacenamientoJSON();
        try {
            Agencia agencia;
            if (almacenamientoBinario.existe()) {
                agencia = almacenamientoBinario.cargar();
                if (estaVacia(agencia) && almacenamientoJSON.existe()) {
                    Agencia agenciaJson = almacenamientoJSON.cargar();
                    if (!estaVacia(agenciaJson)) {
                        agencia = agenciaJson;
                    }
                }
            } else if (almacenamientoJSON.existe()) {
                agencia = almacenamientoJSON.cargar();
            } else {
                agencia = new Agencia();
            }
            if (estaVacia(agencia)) {
                agencia = DatosIniciales.crearAgenciaDemostracion();
            }
            almacenamientoBinario.guardar(agencia);
            almacenamientoJSON.guardar(agencia);
            new MenuPrincipal(agencia).iniciar();
            almacenamientoBinario.guardar(agencia);
            almacenamientoJSON.guardar(agencia);
        } catch (Exception e) {
            System.err.println("No se pudo cargar o guardar la información de la agencia: " + e.getMessage());
        }
    }

    private static boolean estaVacia(Agencia agencia) {
        return agencia == null
                || agencia.getClientes().isEmpty()
                && agencia.getGuias().isEmpty()
                && agencia.getMunicipios().isEmpty()
                && agencia.getHoteles().isEmpty()
                && agencia.getHabitaciones().isEmpty()
                && agencia.getAerolineas().isEmpty()
                && agencia.getPlanes().isEmpty()
                && agencia.getActividadesTuristicas().isEmpty()
                && agencia.getViajes().isEmpty();
    }
}

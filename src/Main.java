import Servicios.Agencia;
import Vistas.MenuPrincipal;

public class Main {
    public static void main(String[] args) {
        Agencia agencia = new Agencia();
        new MenuPrincipal(agencia).iniciar();
    }
}

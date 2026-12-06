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

    @Override
    public String getRol() {
        return "Cliente";
    }
}

package Modelos;

import java.util.LinkedList;

public class Guia extends Usuario {
    private static final long serialVersionUID = 1L;

    private String licencia;
    private String idiomas;
    private LinkedList<ActividadGuia> misActividades;

    public Guia(int id, String documento, String nombre, String correo, String telefono, String contrasena,
                String licencia, String idiomas) {
        super(id, documento, nombre, correo, telefono, contrasena);
        this.licencia = licencia;
        this.idiomas = idiomas;
        this.misActividades = new LinkedList<>();
    }

    public String getLicencia() {
        return licencia;
    }

    public void setLicencia(String licencia) {
        this.licencia = licencia;
    }

    public String getIdiomas() {
        return idiomas;
    }

    public void setIdiomas(String idiomas) {
        this.idiomas = idiomas;
    }

    public LinkedList<ActividadGuia> getActividades() {
        return misActividades;
    }

    public LinkedList<ActividadGuia> getMisActividades() {
        return misActividades;
    }

    public void setMisActividades(LinkedList<ActividadGuia> misActividades) {
        this.misActividades = misActividades;
    }

    // Agrega una actividad de guía si no es nula ni está repetida.
    public boolean agregarActividadGuia(ActividadGuia actividadGuia) {
        if (actividadGuia == null || misActividades == null || misActividades.contains(actividadGuia)) {
            return false;
        }
        return misActividades.add(actividadGuia);
    }

    // Elimina una actividad de guía de esta lista.
    public boolean eliminarActividadGuia(ActividadGuia actividadGuia) {
        return actividadGuia != null && misActividades != null && misActividades.remove(actividadGuia);
    }

    @Override
    public String getRol() {
        return "Guia";
    }
}

package Modelos;

import java.time.LocalDate;

public class ActividadGuia {

    private Guia miGuia;
    private ActividadTuristica miActividad;
    private int id;
    private LocalDate fechaHora;
    private String rol;


    public ActividadGuia(int id, LocalDate fechaHora, String rol) {
        this.id = id;
        this.fechaHora = fechaHora;
        this.rol = rol;
    }

    public Guia getMiGuia() {
        return miGuia;
    }

    public void setMiGuia(Guia miGuia) {
        this.miGuia = miGuia;
    }

    public ActividadTuristica getMiActividad() {
        return miActividad;
    }

    public void setMiActividad(ActividadTuristica miActividad) {
        this.miActividad = miActividad;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDate fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}

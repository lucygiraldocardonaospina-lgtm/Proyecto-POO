package Modelos;

import java.io.Serializable;
import java.time.LocalDateTime;

public class ActividadGuia implements Serializable {
    private static final long serialVersionUID = 1L;

    private Guia miGuia;
    private ActividadTuristica miActividad;
    private int id;
    private LocalDateTime fechaHora;
    private String rol;


    public ActividadGuia(int id, LocalDateTime fechaHora, String rol) {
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

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}

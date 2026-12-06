package Modelos;

import java.io.Serializable;
import java.time.LocalDate;

public class RegistroViaje implements Serializable {
    private static final long serialVersionUID = 1L;

    private Cliente miCliente;
    private Viaje miViaje;
    private int id;
    private LocalDate fechaRegistro;
    private boolean esTitular;
    private int numeroPersonas;


    public RegistroViaje(int id, LocalDate fechaRegistro, boolean esTitular, int numeroPersonas) {
        this.id = id;
        this.fechaRegistro = fechaRegistro;
        this.esTitular = esTitular;
        this.numeroPersonas = numeroPersonas;
    }

    public Cliente getMiCliente() {
        return miCliente;
    }

    public void setMiCliente(Cliente miCliente) {
        this.miCliente = miCliente;
    }

    public Viaje getMiViaje() {
        return miViaje;
    }

    public void setMiViaje(Viaje miViaje) {
        this.miViaje = miViaje;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public boolean isEsTitular() {
        return esTitular;
    }

    public void setEsTitular(boolean esTitular) {
        this.esTitular = esTitular;
    }

    public int getNumeroPersonas() {
        return numeroPersonas;
    }

    public void setNumeroPersonas(int numeroPersonas) {
        this.numeroPersonas = numeroPersonas;
    }
}

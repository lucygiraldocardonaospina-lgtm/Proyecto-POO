package Modelos;

import Interfaces.ProveedorTransporte;

public class Carro extends Vehiculo {
    private static final long serialVersionUID = 1L;

    private String color;
    private Hotel miHotel;

    public Carro(int id, String placa, String marca, String modelo, int capacidad, String color, Hotel hotel) {
        super(id, placa, marca, modelo, capacidad);
        this.color = color;
        this.miHotel = hotel;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Hotel getMiHotel() {
        return miHotel;
    }

    public void setMiHotel(Hotel miHotel) {
        this.miHotel = miHotel;
    }

    @Override
    public ProveedorTransporte getProveedor() {
        return miHotel;
    }

    @Override
    public String getTipoTransporte() {
        return "Terrestre";
    }
}

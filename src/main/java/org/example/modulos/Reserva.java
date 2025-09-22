package org.example.modulos;
import java.util.Date;
public class Reserva {


    private int idReserva;
    private Cliente cliente;
    private pelicula pelicula;
    private Asiento asiento;
    private String fecha;

    public Reserva() {
    }

    public Reserva(int idReserva, Cliente cliente, pelicula pelicula, Asiento asiento, String fecha) {
        this.idReserva = idReserva;
        this.cliente = cliente;
        this.pelicula = pelicula;
        this.asiento = asiento;
        this.fecha = fecha;

    }

    public int getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public pelicula getPelicula() {
        return pelicula;
    }

    public void setPelicula(pelicula pelicula) {
        this.pelicula = pelicula;
    }

    public Asiento getAsiento() {
        return asiento;
    }

    public void setAsiento(Asiento asiento) {
        this.asiento = asiento;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    @Override
    public String toString() {
        return "Reserva{" +
                "idReserva=" + idReserva +
                ", cliente=" + cliente +
                ", pelicula=" + pelicula +
                ", asiento=" + asiento +
                ", fecha='" + fecha + '\'' +
                '}';
    }

}

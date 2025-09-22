package org.example.modulos;

public class Sala {

    private int  numero;
    private int capacidad;
    private String tipo;
    private String sonido; //(Dolby Atmos, Surround 7.1).
    private String ubicacion;
    private int  temperatura;
    private boolean disponible;
    private boolean tieneAccesoDiscapacitados;

    public Sala() {
    }

    public Sala(int numero, int capacidad, String tipo, String sonido, String ubicacion, int temperatura, boolean disponible, boolean tieneAccesoDiscapacitados) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.sonido = sonido;
        this.ubicacion = ubicacion;
        this.temperatura = temperatura;
        this.disponible = disponible;
        this.tieneAccesoDiscapacitados = tieneAccesoDiscapacitados;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getSonido() {
        return sonido;
    }

    public void setSonido(String sonido) {
        this.sonido = sonido;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public int getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(int temperatura) {
        this.temperatura = temperatura;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public boolean isTieneAccesoDiscapacitados() {
        return tieneAccesoDiscapacitados;
    }

    public void setTieneAccesoDiscapacitados(boolean tieneAccesoDiscapacitados) {
        this.tieneAccesoDiscapacitados = tieneAccesoDiscapacitados;
    }

    @Override
    public String toString() {
        return "Sala{" +
                "numero=" + numero +
                ", capacidad=" + capacidad +
                ", tipo='" + tipo + '\'' +
                ", sonido='" + sonido + '\'' +
                ", ubicacion='" + ubicacion + '\'' +
                ", temperatura=" + temperatura +
                ", disponible=" + disponible +
                ", tieneAccesoDiscapacitados=" + tieneAccesoDiscapacitados +
                '}';
    }

}

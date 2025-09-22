package org.example.modulos;

public class Asiento {

    private String fila;
    private int numero;
    private boolean esVIP;
    private boolean esReclinable;
    private boolean tienePortavasos;
    private double precioExtra;
    private String estado;
    private String color;


    public Asiento() {
    }

    public Asiento(String fila, int numero, boolean esVIP, boolean esReclinable, boolean tienePortavasos, double precioExtra, String estado, String color) {
        this.fila = fila;
        this.numero = numero;
        this.esVIP = esVIP;
        this.esReclinable = esReclinable;
        this.tienePortavasos = tienePortavasos;
        this.precioExtra = precioExtra;
        this.estado = estado;
        this.color = color;
    }


    public String getFila() {
        return fila;
    }

    public void setFila(String fila) {
        this.fila = fila;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public boolean isEsVIP() {
        return esVIP;
    }

    public void setEsVIP(boolean esVIP) {
        this.esVIP = esVIP;
    }

    public boolean isEsReclinable() {
        return esReclinable;
    }

    public void setEsReclinable(boolean esReclinable) {
        this.esReclinable = esReclinable;
    }

    public boolean isTienePortavasos() {
        return tienePortavasos;
    }

    public void setTienePortavasos(boolean tienePortavasos) {
        this.tienePortavasos = tienePortavasos;
    }

    public double getPrecioExtra() {
        return precioExtra;
    }

    public void setPrecioExtra(double precioExtra) {
        this.precioExtra = precioExtra;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "Asiento{" +
                "fila='" + fila + '\'' +
                ", numero=" + numero +
                ", color='" + color + '\'' +
                ", esReclinable=" + esReclinable +
                ", estado='" + estado + '\'' +
                ", tienePortavasos=" + tienePortavasos +
                ", esVIP=" + esVIP +
                ", precioExtra=" + precioExtra +
                '}';
    }

}


package org.example.modulos;

public class Cliente {

    private String nombre;
    private String documento;
    private String correo;
    private String telefono;
    private int  edad;
    private String genero;
    private boolean esmiembro;
    private String consumoFrecuente;


    public Cliente() {
    }

    public Cliente(String nombre, String documento, String correo, String telefono, int edad, String genero, boolean esmiembro, String consumoFrecuente) {
        this.nombre = nombre;
        this.documento = documento;
        this.correo = correo;
        this.telefono = telefono;
        this.edad = edad;
        this.genero = genero;
        this.esmiembro = esmiembro;
        this.consumoFrecuente = consumoFrecuente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public boolean isEsmiembro() {
        return esmiembro;
    }

    public void setEsmiembro(boolean esmiembro) {
        this.esmiembro = esmiembro;
    }

    public String getConsumoFrecuente() {
        return consumoFrecuente;
    }

    public void setConsumoFrecuente(String consumoFrecuente) {
        this.consumoFrecuente = consumoFrecuente;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nombre='" + nombre + '\'' +
                ", documento='" + documento + '\'' +
                ", correo='" + correo + '\'' +
                ", telefono='" + telefono + '\'' +
                ", edad=" + edad +
                ", genero='" + genero + '\'' +
                ", esMiembro=" + esmiembro +
                ", consumoFrecuente='" + consumoFrecuente + '\'' +
                '}';
    }

}

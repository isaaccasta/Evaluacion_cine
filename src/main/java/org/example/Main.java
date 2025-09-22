package org.example;

import org.example.modulos.Cliente;
import org.example.modulos.pelicula;
import org.example.modulos.Sala;
import org.example.modulos.Asiento;
import org.example.modulos.Reserva;
public class Main {
    public static void main(String[] args) {

        Cliente c1 = new Cliente();
        c1.setNombre("Paco");
        c1.setDocumento("10102842");
        c1.setCorreo("pacocgoku@gmail.com");
        c1.setTelefono("301545082");
        c1.setEdad(20);
        c1.setGenero("Masculino");
        c1.setEsmiembro(true);
        c1.setConsumoFrecuente("Palomitas");

        Cliente c2 = new Cliente("Luis Pérez", "654321", "luis@mail.com", "312987654", 30, "Masculino", false, "Nachos");


        pelicula p1 = new pelicula();
        p1.setTitulo("incepcion");
        p1.setGenero("ciencia ficcion");
        p1.setDuracion(148);
        p1.setDirector("bleesd");
        p1.setIdioma("español");
        p1.setanioestreno(2020);
        p1.setPais("colombia");
        p1.setClasificacion("pg-13");

        pelicula p2 = new pelicula("dios de la guerra", "accion", 90, "Christopher Nolan", "español", 2010, "EE.UU", "pg-13");

        Sala s1 = new Sala();
        s1.setNumero(2);
        s1.setCapacidad(30);
        s1.setTipo("3D");
        s1.setSonido("sorround 7.1");
        s1.setUbicacion("piso 2");
        s1.setTemperatura(20);
        s1.setDisponible(true);
        s1.setTieneAccesoDiscapacitados(false);

        Sala s2 = new Sala(1, 120, "Imax", "dolby atmos", "piso 1", 22, false, true);

        Asiento AS1 = new Asiento();
        AS1.setFila("B");
        AS1.setNumero(10);
        AS1.setColor("negro");
        AS1.setEsReclinable(false);
        AS1.setEstado("ocupado");
        AS1.setTienePortavasos(true);
        AS1.setEsVIP(false);
        AS1.setPrecioExtra(0.0);


        Asiento AS2 = new Asiento("A", 20, true, true, false, 15000, "disponible", "gris");


        Reserva r1 = new Reserva();
        r1.setIdReserva(1);
        r1.setCliente(c1);
        r1.setPelicula(p1);
        r1.setAsiento(AS1);
        r1.setFecha("2025-09-22");

        Reserva r2 = new Reserva(2, c2, p2, AS2, "2025-09-23");

        System.out.println(c1);
        System.out.println(c2);

        System.out.println(p1);
        System.out.println(p2);

        System.out.println(s1);
        System.out.println(s2);

        System.out.println(AS1);
        System.out.println(AS2);

        System.out.println(r1);
        System.out.println(r2);


    }


}

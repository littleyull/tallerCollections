package soporte;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        MesaDeAyuda mesa = new MesaDeAyuda();

        mesa.agregarTicket(new Ticket("Error crítico en servidor", Severidad.CRITICA, LocalDateTime.now().minusHours(2)));
        mesa.agregarTicket(new Ticket("Solicitud de soporte menor", Severidad.BAJA, LocalDateTime.now().minusDays(1)));
        mesa.agregarTicket(new Ticket("Problema con impresora", Severidad.MEDIA, LocalDateTime.now().minusHours(3)));
        mesa.agregarTicket(new Ticket("Falla de red", Severidad.CRITICA, LocalDateTime.now().minusHours(1)));
        mesa.agregarTicket(new Ticket("Actualización de software", Severidad.ALTA, LocalDateTime.now().minusMinutes(30)));

        System.out.println("Atendiendo tickets en orden de prioridad:");
        while (mesa.hayTickets()) {
            System.out.println(mesa.atenderTicket());
        }
    }
}


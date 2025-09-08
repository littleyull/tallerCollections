package soporte;

import java.util.PriorityQueue;

public class MesaDeAyuda {
    private PriorityQueue<Ticket> cola;

    public MesaDeAyuda() {
        this.cola = new PriorityQueue<>();
    }

    public void agregarTicket(Ticket ticket) {
        cola.offer(ticket);
    }

    public Ticket atenderTicket() {
        return cola.poll();
    }

    public boolean hayTickets() {
        return !cola.isEmpty();
    }
}


package Problema4Segundo;

import java.util.LinkedList;
import java.util.Queue;

public class TicketingSystem {
    private Queue<Ticket> ticketQueue;
    private int nextId;

    public TicketingSystem() {
        this.ticketQueue = new LinkedList<>();
        this.nextId = 1001; // Starting ID
    }

    public void addTicket(String description) {
        Ticket newTicket = new Ticket(nextId, description);
        ticketQueue.add(newTicket);
        nextId++;
    }

    public Ticket processTicket() {
        return ticketQueue.poll();
    }

    public Ticket viewNextTicket() {
        return ticketQueue.peek();
    }

    public void displayAllTickets() {
        Object[] tempArray = ticketQueue.toArray();
        for (int i = 0; i < tempArray.length; i++) {
            System.out.println(tempArray[i]);
        }
    }
}
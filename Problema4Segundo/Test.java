package Problema4Segundo;

public class Test {
    public static void main(String[] args) {
        TicketingSystem system = new TicketingSystem();

        System.out.println("--- Adding Tickets ---");
        system.addTicket("Ink is empty on printer.");
        system.addTicket("Payment failed.");
        system.addTicket("Need restart password.");

        System.out.println("\n--- Current Queue ---");
        system.displayAllTickets();

        System.out.println("\nNext ticket in line: " + system.viewNextTicket());

        System.out.println("\n--- Processing Tickets ---");
        System.out.println("Processed: " + system.processTicket());
        System.out.println("Processed: " + system.processTicket());

        System.out.println("\n--- Remaining Tickets ---");
        system.displayAllTickets();
    }
}
import java.util.List;

public class TicketManager {

    // Methode zum Löschen eines Tickets
    public void deleteTicket(List<TicketTyp> tickets, int ticketId) {
        TicketTyp ticketToDelete = null;

        // Suchen des Tickets mit der angegebenen ID
        for (TicketTyp ticket : tickets) {
            if (ticket instanceof Datum && ((Datum) ticket).getId() == ticketId) {
                ticketToDelete = ticket;
                break;
            }
        }

        if (ticketToDelete != null) {
            tickets.remove(ticketToDelete);  // Ticket aus der Liste entfernen
            System.out.println("\nTicket mit ID " + ticketId + " wurde erfolgreich gelöscht.");
        } else {
            System.out.println("\nKein Ticket mit dieser ID gefunden.");
        }
    }

    public void prozessTickets(List<TicketTyp> tickets) {
        for (TicketTyp ticket : tickets) {
            if (tickets.isEmpty()) {
                System.out.println("Es wurden keine Tickets gefunden.");
            } else {
                if (ticket instanceof Datum) {
                    ((Datum) ticket).anzeigen();
                }
                System.out.println("|----------------------------------------------------------------|");
            }
        }
    }
}


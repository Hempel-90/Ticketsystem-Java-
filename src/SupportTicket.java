public class SupportTicket extends Datum implements TicketTyp {

    private static final long serialVersionUID = 1L;  // UID damit die Serialisierung und Deserialisierung richtig funktioniert.
    private String beschreibungSupport;

    public SupportTicket() {
        super(0, "keine Beschreibung vorhanden", "Offen", 0, "0"); 
        this.beschreibungSupport = "Keine Beschreibung";
    }


    public SupportTicket(int id, String beschreibung, String status, int prioritaet, String datum, String beschreibungSupport)  {
        super(id, beschreibung, status, prioritaet, datum);
        this.beschreibungSupport = beschreibungSupport;
    }


    @Override
    public void anzeigen() {
        super.anzeigen();  
        System.out.println("\tTicket-Typ:\tSupport Ticket");
        System.out.println("\tBeschreibung:" + getTicketDetails());
    }

    @Override
    public String getTicketDetails() {
        return "\t" + beschreibungSupport;
    }

    @Override
    public String getTicketType() {
        return "Support";
    }
} 
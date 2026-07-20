public class StandardTicket extends Datum implements TicketTyp {

    private static final long serialVersionUID = 1L; // UID damit die Serialisierung und Deserialisierung richtig funktioniert.
    private String beschreibungStandard;

    public StandardTicket() {
        super(0, "keine Beschreibung vorhanden", "Offen", 0, "0"); 
        this.beschreibungStandard = "Keine Beschreibung";
    }

    public StandardTicket(int id, String beschreibung, String status, int prioritaet, String datum, String beschreibungStandard) {
        super(id, beschreibung, status, prioritaet, datum);
        this.beschreibungStandard = beschreibungStandard;
    }

    
    @Override
    public void anzeigen() {
        super.anzeigen();  
        System.out.println("\tTicket-Typ:\tStandard Ticket");
        System.out.println("\tBeschreibung:" + getTicketDetails());
    }

    @Override
    public String getTicketDetails() {
        return "\t" + beschreibungStandard;
    }

    @Override

    public String getTicketType() {
       return "Standard";
    }
}

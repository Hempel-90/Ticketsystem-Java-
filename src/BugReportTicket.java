public class BugReportTicket extends Datum implements TicketTyp {

    private static final long serialVersionUID = 1L;  // UID damit die Serialisierung und Deserialisierung richtig funktioniert.
    private String beschreibungBugReport;

    public BugReportTicket() {
        super(0, "keine Beschreibung vorhanden", "Offen", 0, "0"); 
        this.beschreibungBugReport = "Keine Beschreibung";
    }


    public BugReportTicket(int id, String beschreibung, String status, int prioritaet, String datum, String beschreibungBugReport)  {
        super(id, beschreibung, status, prioritaet, datum);
        this.beschreibungBugReport = beschreibungBugReport;
    }

    @Override
    public void anzeigen() {
        super.anzeigen();  
        System.out.println("\tTicket-Typ:\tBugReport Ticket");
        System.out.println("\tBeschreibung:" + getTicketDetails());
    }


    @Override
    public String getTicketDetails() {
        return "\t" + beschreibungBugReport;
    }

    @Override
    public String getTicketType() {
        return "Bug Report";
    }
} 
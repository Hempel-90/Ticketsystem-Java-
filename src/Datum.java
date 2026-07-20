public class Datum extends Ticket {

    // zusätzliches Attribut (Datum):

    private String datum;

    // Konstruktor mit super zum hinzufügen des zusätzlichen Attributs (Datum):

    public Datum(int id, String beschreibung, String status, int prioritaet, String datum) {
        super(id, beschreibung, status, prioritaet);
        this.datum = datum;
    }

    // Getter und Setter für Datum:

    public String getDatum() {
        return datum;
    }

    public void setDatum(String datum) {
        this.datum = datum;
    }

    // Überschreiben der Methode anzeigen() zum hinzufügen des Attributs (Datum):
    
    @Override
    public void anzeigen() {
        System.out.println("|----------------------------------------------------------------|");
        System.out.println("\tID:\t\t" + id + "\n\tBetreff:\t" + beschreibung + "\n\tStatus:\t\t" + status + "\n\tPriorität:\t" + prioritaet + "\n\tErstellt am:\t" + datum);
    }

}
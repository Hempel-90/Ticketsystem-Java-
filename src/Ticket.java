import java.io.Serializable;

// Klasse Ticketsystem

public class Ticket implements Serializable {

    private static final long serialVersionUID = 1L; // UID damit die Serialisierung und Deserialisierung richtig funktioniert.

// Attribute: 

    protected int id;
    protected String beschreibung;
    protected String status;
    protected int prioritaet;

// Konstruktor:    

    public Ticket(int id, String beschreibung, String status, int prioritaet) {
        this.id = id;
        this.beschreibung = beschreibung;
        this.status = status;
        this.prioritaet = prioritaet;
    }

//-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

// Setter und Getter:

// Getter:

    public int getId() {
        return id;
    }

    public String getBeschreibung() {
        return beschreibung;
    }

    public String getStatus() {
        return status;
    }

    public int getPrioritaet() {
        return prioritaet;
    }

// Setter:

    public void setId(int id) {
        this.id = id;
    }

    public void setBeschreibung(String beschreibung) {
        this.beschreibung = beschreibung;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setPrioritaet(int prioritaet) {
        this.prioritaet = prioritaet;
    }
    
//------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

//Methoden:

    public void anzeigen() {
        System.out.println("|----------------------------------------------------------------|");
        System.out.println("\tID:\t\t" + id + "\n\tBetreff:\t" + beschreibung + "\n\tStatus:\t\t" + status + "\n\tPriorität:\t" + prioritaet);
        System.out.println("|----------------------------------------------------------------|");
    }

    public void delete() {
        this.id = 0;
        this.beschreibung = "keine Beschreibung vorhanden";
        this.status = "Offen";
        this.prioritaet = 0;
    }

}
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class MainTicket {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


    // Laden der gespeicherten Tickets:

        List<TicketTyp> tickets = loadTickets();


    // Anzeigen der geladenen Tickets:

        TicketManager ticketManager = new TicketManager();
        ticketManager.prozessTickets(tickets);

//-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

    // Schleife für Fragen zum erstellen, bearbeiten und löschen von Tickets und Eingabe des Benutzers:

        while (true) {
            System.out.println("\nWas möchten Sie tun?\n");
            System.out.println("1 - Neues Ticket erstellen");
            System.out.println("2 - Ticket bearbeiten");
            System.out.println("3 - Ticket löschen");
            System.out.println("4 - Beenden");
            System.out.print("\nIhre Wahl: ");
            String antwort = scanner.nextLine();

            if (antwort.equalsIgnoreCase("4")) {
                break; 
            }

            if (antwort.equalsIgnoreCase("1")) {
                createNewTicket(scanner, tickets, ticketManager);
            } else if (antwort.equalsIgnoreCase("2")) {
                editTicket(scanner, tickets, ticketManager);
            } else if (antwort.equalsIgnoreCase("3")) {
                deleteTicket(scanner, tickets, ticketManager);
            } else {
                System.out.println("\nUngültige Eingabe. Bitte versuchen Sie es erneut.");
            }
        }
        scanner.close();
    }

//-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

    // Erstellen von einem neuen Ticket:

        private static void createNewTicket(Scanner scanner, List<TicketTyp> tickets, TicketManager ticketManager) {

        // Benutzereingabe für Ticket-Typ-Auswahl:

            int ticketTypWahl = 0;

            while (ticketTypWahl < 1 || ticketTypWahl > 3) {
                System.out.println("\nBitte wählen Sie den Ticket-Typ:\n");
                System.out.print("\n1 - Standard Ticket");
                System.out.print("\n2 - Support Ticket");
                System.out.print("\n3 - Bug Report Ticket");
                System.out.print("\nIhre Wahl: ");

                while (!scanner.hasNextInt()) {
                    System.out.println("Ungültige Eingabe. Bitte geben Sie eine Zahl ein.");
                    scanner.next(); // Verbrauch ungültiger Eingabe
                }

                ticketTypWahl = scanner.nextInt();
                scanner.nextLine(); // Konsumiert das restliche Newline-Zeichen

            if (ticketTypWahl < 1 || ticketTypWahl > 3) {
                System.out.println("\nUngültige Auswahl. Bitte wählen Sie eine der angegebenen Optionen.");
                }
            }

    // Benutzereingabe für Ticket-Daten:

        // Benutzereingabe für Ticket-ID mit Validierung (nur Zahlen erlaubt):

            int id = 0;
            while (id <= 0) {
                System.out.print("\nBitte geben Sie die Ticket-ID ein (nur Zahlen): ");

                while (!scanner.hasNextInt()) {
                    System.out.println("Ungültige Eingabe. Bitte geben Sie eine gültige Zahl für die Ticket-ID ein.");
                    scanner.next(); // Verbrauch ungültiger Eingabe
            }

                    id = scanner.nextInt();
                    scanner.nextLine(); // Konsumiert das restliche Newline-Zeichen

                    if (id <= 0) {
                        System.out.println("Die Ticket-ID muss eine positive Zahl sein.");
                    }
            }

            System.out.print("\nBetreff: ");
            String beschreibung = scanner.nextLine();


        // Status mit Validierung:

            String status = "";

            while (!status.equals("1") && !status.equals("2") && !status.equals("3")) {
                System.out.println("\nWählen Sie den Status des Tickets:\n");
                System.out.println("1 - Offen");
                System.out.println("2 - In Bearbeitung");
                System.out.println("3 - Geschlossen");
                System.out.print("\nIhre Wahl: ");
                status = scanner.nextLine();
        
                switch (status) {
                    case "1":
                        status = "Offen";
                        break;
                    case "2":
                        status = "In Bearbeitung";
                        break;
                    case "3":
                        status = "Geschlossen";
                        break;
                    default:
                        System.out.println("Ungültige Eingabe. Bitte wählen Sie 1, 2 oder 3.");
                }
            }


        // Priorität mit Validierung auf den Bereich 1-10:

            int prioritaet = 0;

            while (prioritaet < 1 || prioritaet > 10) {
                System.out.print("\nBitte geben Sie die Priorität des Tickets ein (1-10): ");

                while (!scanner.hasNextInt()) {
                    System.out.println("Ungültige Eingabe. Bitte geben Sie eine Zahl ein.");
                    scanner.next(); // Verbrauch ungültiger Eingabe
                }

                prioritaet = scanner.nextInt();
                scanner.nextLine();

                    if (prioritaet < 1 || prioritaet > 10) {
                        System.out.println("\nUngültige Priorität. Bitte geben Sie eine Zahl zwischen 1 und 10 ein.");
                    }
            }          

            
        // Beschreibung für die verschiedenen Ticket-Typen:

            String spezifischeBeschreibung = ""; 
            if (ticketTypWahl == 1) {
                System.out.print("\nBeschreibung für das Standard-Ticket: ");
                spezifischeBeschreibung = scanner.nextLine();
            } else if (ticketTypWahl == 2) {
                System.out.print("\nBeschreibung für das Support-Ticket: ");
                spezifischeBeschreibung = scanner.nextLine();  
            } else if (ticketTypWahl == 3) {
                System.out.print("\nBeschreibung für das Bug-Report-Ticket: ");
                spezifischeBeschreibung = scanner.nextLine(); 
            }


        // Aktuelles Datum verwenden:

            LocalDate currentDate = LocalDate.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
            String datum = currentDate.format(formatter);  // Formatieren des Datums


        // Ticket je nach Auswahl erstellen:

            TicketTyp ticket = null;
            switch (ticketTypWahl) {
                case 1:
                    ticket = new StandardTicket(id, beschreibung, status, prioritaet, datum, spezifischeBeschreibung);
                    break;
                case 2:
                    ticket = new SupportTicket(id, beschreibung, status, prioritaet, datum, spezifischeBeschreibung);
                    break;
                case 3:
                    ticket = new BugReportTicket(id, beschreibung, status, prioritaet, datum, spezifischeBeschreibung);
                    break;
                default:
                    System.out.println("\nUngültige Auswahl. Standard Ticket wird erstellt.");
                    ticket = new StandardTicket(id, beschreibung, status, prioritaet, datum, spezifischeBeschreibung);
                    break;
            }


        // Hinzufügen des erstellten Tickets zur Liste:

            tickets.add(ticket);
            System.out.println("\nTicket erfolgreich erstellt!");


        // Anzeigen der erstellten Tickets sofort nach der Erstellung:

            ticketManager.prozessTickets(tickets);


        // Speichern der Tickets:

            saveTickets(tickets);
        }

//-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

    // Bearbeiten von bestehenden Tickets:

        private static void editTicket(Scanner scanner, List<TicketTyp> tickets, TicketManager ticketManager) {
            System.out.println("\nGeben Sie die ID des Tickets ein, das Sie bearbeiten möchten:");

            while (!scanner.hasNextInt()) {
                System.out.println("Ungültige Eingabe. Bitte geben Sie eine gültige Zahl ein.");
                scanner.next(); 
            }

            int ticketId = scanner.nextInt();
            scanner.nextLine(); 
        

        // Ticket mit der angegebenen ID finden:

            TicketTyp ticketToEdit = null;

            for (TicketTyp ticket : tickets) {
                if (ticket instanceof Datum && ((Datum) ticket).getId() == ticketId) {
                    ticketToEdit = ticket;
                    break;
                }
            }
        
            if (ticketToEdit != null) {
                Datum ticketDatum = (Datum) ticketToEdit; 
        
                System.out.println("\nTicket gefunden: ");
                ticketDatum.anzeigen(); 
                System.out.println("|----------------------------------------------------------------|"); 
        

            // Bearbeiten der Ticket-Daten:

                System.out.println("\nWas möchten Sie ändern?\n");
                System.out.println("1 - Beschreibung");
                System.out.println("2 - Status");
                System.out.println("3 - Priorität");
                System.out.print("\nIhre Wahl: ");

                while (!scanner.hasNextInt()) {
                    System.out.println("Ungültige Eingabe. Bitte geben Sie eine Zahl ein.");
                    scanner.next(); // Verbrauch ungültiger Eingabe
                }

                int editChoice = scanner.nextInt();
                scanner.nextLine();  // Konsumiert das Restzeichen
        
                switch (editChoice) {
                    case 1:
                        System.out.print("\nNeue Beschreibung: ");
                        String newDescription = scanner.nextLine();
                        ticketDatum.setBeschreibung(newDescription); // Zum bearbeiten der Ticket-Beschreibung
                        break;


                // Status mit vordefinierten Auswahlmöglichkeiten:

                    case 2:
                        String newStatus = "";

                        while (!newStatus.equals("1") && !newStatus.equals("2") && !newStatus.equals("3")) {
                            System.out.println("\nWählen Sie einen neuen Status:\n");
                            System.out.println("1 - Offen");
                            System.out.println("2 - In Bearbeitung");
                            System.out.println("3 - Geschlossen");
                            System.out.print("\nIhre Wahl: ");
                            newStatus = scanner.nextLine();

                            switch (newStatus) {
                                case "1":
                                    ticketDatum.setStatus("Offen");
                                    break;
                                case "2":
                                    ticketDatum.setStatus("In Bearbeitung");
                                    break;
                                case "3":
                                    ticketDatum.setStatus("Geschlossen");
                                    break;
                                default:
                                    System.out.println("Ungültige Eingabe. Bitte wählen Sie 1, 2 oder 3.");
                                }
                            }
                        break; 

                    case 3:
                        System.out.print("\nNeue Priorität (1-10): ");
                        while (!scanner.hasNextInt()) {
                            System.out.println("Ungültige Eingabe. Bitte geben Sie eine gültige Zahl ein.");
                            scanner.next(); // Verbrauch ungültiger Eingabe
                        }
                        int newPriority = scanner.nextInt();
                        scanner.nextLine();  
                        ticketDatum.setPrioritaet(newPriority); // Zum bearbeiten der Ticket-Priorität
                        break;

                    default:
                        System.out.println("\nUngültige Auswahl. Keine Änderungen vorgenommen.");
                }
        
                System.out.println("\nTicket erfolgreich bearbeitet!");
        

            // Ticket nach der Bearbeitung anzeigen:

                ticketDatum.anzeigen();
                System.out.println("|----------------------------------------------------------------|");
        

            // Speichern der geänderten Tickets in der .dat Datei:

                saveTickets(tickets);
            } else {
                System.out.println("\nKein Ticket mit dieser ID gefunden.");
            }
        }

//-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

    // Ticket löschen:

        private static void deleteTicket(Scanner scanner, List<TicketTyp> tickets, TicketManager ticketManager) {
            System.out.print("\nGeben Sie die ID des Tickets ein, das Sie löschen möchten: ");
            
            while (!scanner.hasNextInt()) {
                System.out.println("Ungültige Eingabe. Bitte geben Sie eine gültige Zahl ein.");
                scanner.next(); // Verbrauch ungültiger Eingabe
            }

            int ticketId = scanner.nextInt();
            scanner.nextLine();

            ticketManager.deleteTicket(tickets, ticketId);  // Ticket löschen
            saveTickets(tickets);  // Geänderte Liste speichern
        }

//-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

    // Speichern und aufrufen von erstellten Tickets in einer seperaten Datei:


        // Speichert die Tickets in einer .dat Datei:

            public static void saveTickets(List<TicketTyp> tickets) {
                String filePath = "tickets.dat"; 
                
                try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
                    oos.writeObject(tickets);  // Liste von Tickets in der Datei speichern
                    System.out.println("\nDas Ticket wurde erfolgreich gespeichert.");
                } catch (IOException e) {
                    System.err.println("\nFehler beim Speichern der Tickets: " + e.getMessage());
                }
            }

        // Lädt die Tickets aus der .dat Datei:

            @SuppressWarnings("unchecked")
            public static List<TicketTyp> loadTickets() {
                String filePath = "tickets.dat";  
                List<TicketTyp> tickets = new ArrayList<>();
                File file = new File(filePath);  

                if (file.exists()) {
                    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
                        tickets = (List<TicketTyp>) ois.readObject();  
                        System.out.println("\nTickets:\n");
                    } catch (IOException | ClassNotFoundException e) {
                        System.err.println("\nFehler beim Laden der Tickets: " + e.getMessage());
                    }
                } else {
                    System.out.println("\nKeine gespeicherten Tickets gefunden. Es wird eine neue Liste erstellt.");
                }

                return tickets;
            }   
}

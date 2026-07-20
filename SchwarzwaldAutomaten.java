import java.util.InputMismatchException;
import java.util.Scanner;

public class SchwarzwaldAutomaten {

    // Afg_1a) Schaufenster auflisten
    public static void SchaufensterAnzeigen(int[] fachNr, String[] produkte, double[] preise) {
        System.out.println();
        System.out.println("==========================================");
        System.out.println("======== Schwarzwald-Warenautomat ========");
        System.out.println("==========================================");

        for (int i = 0; i < produkte.length; i++) {
            System.out.printf("=== Fach %d - %-15s %.2f Euro ===%n", fachNr[i], produkte[i], preise[i]);
        }
        System.out.println("==========================================");
    }

    // Helper-Methode, zur Vermeidung mehrerer try-catch
    public static int sichereIntEingabe(Scanner sc) {
        while (true) {
            try {
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Ungültiges Zeichen! Bitte Zahl eingeben.");
                sc.next();
            }
            
        }
    }

    public static double sichereDoubleEingabe(Scanner sc) {
        while (true) {
            try {
                return sc.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Ungültiger Betrag!");
                sc.next();
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] fachNr = { 1, 2, 3, 4, 5 };
        String[] produkte = { "Wasser", "Fanta", "Cola", "Chips", "Schokolade" };
        double[] preise = { 2.00, 2.75, 3.30, 4.00, 5.00 };

        // 3a) Endlosschleife für Produktauswahl
        while (true) { 

            SchaufensterAnzeigen(fachNr, produkte, preise);

            // Afg_1b) Produktauswahl einlesen
            System.out.print("\nBitte Produkt auswählen (1-5): ");
            String eingabe = sc.next();

            // Afg_4a_b) Wartungsmodus aktivieren
            if (eingabe.equals("7483")) {

                boolean wartungsmodusAktiv = true;

                while (wartungsmodusAktiv) {

                    System.out.println("\n=================================");
                    System.out.println("===   *** Wartungsmodus ***   ===");
                    System.out.println("=================================");
                    System.out.println("=== 1 - Ware austauschen      ===");
                    System.out.println("=== 2 - Preis ändern          ===");
                    System.out.println("=== 3 - Ware entnehmen        ===");
                    System.out.println("=== 4 - Wartungsmodus beenden ===");
                    System.out.println("=================================");

                    int wahl = sichereIntEingabe(sc);

                    switch (wahl) {

                        // Ware austauschen/ hinzufügen
                        case 1:
                            System.out.print("\n1 - Ware austauschen (1-5): ");
                            int f1 = sichereIntEingabe(sc) - 1;

                            if (f1 < 0 || f1 >= produkte.length) {
                                System.out.println("Ungültige Fachnummer!");
                                break;
                            }

                            sc.nextLine();
                            System.out.print("Neue Ware: ");
                            produkte[f1] = sc.nextLine();

                            System.out.println("Ware wurde erfolgreich ausgetauscht!");
                            break;

                        // Preis einer Ware ändern
                        case 2:
                            System.out.print("2 - Preis ändern (1-5): ");
                            int f2 = sichereIntEingabe(sc) - 1;

                            if (f2 < 0 || f2 >= preise.length) {
                                System.out.println("Ungültige Fachnummer!");
                                break;
                            }

                            System.out.print("Neuer Preis: ");
                            preise[f2] = sichereDoubleEingabe(sc);

                            System.out.println("Preis wurde erfolgreich geändert!");
                            break;

                        // Ware entnehmen
                        case 3:
                            System.out.print("3 - Ware entnehmen (1-5): ");
                            int f3 = sichereIntEingabe(sc) - 1;

                            if (f3 < 0 || f3 >= produkte.length) {
                                System.out.println("Ungültige Fachnummer!");
                                break;
                            }

                            produkte[f3] = "leer";
                            preise[f3] = 0.0;

                            System.out.println("Ware wurde erfolgreich entnommen!");
                            break;

                        // Wartungsmodus beenden
                        case 4:
                            System.out.print("4 - Wartungsmodus beenden");
                            System.out.println("Wartungsmodus wird beendet...");
                            wartungsmodusAktiv = false;
                            break;

                        default:
                            System.out.println("Ungültige Auswahl.");
                    }
                }
                continue;

            }
            // 3d) Geheimcode zum Herunterfahren
            if (eingabe.equals("736493")) {
                System.out.println("\nSystem wird heruntergefahren...\n");
                break;
            }

            // 3c) Abbrechen im Hauptmenü
            if (eingabe.equals("-1")) {
                continue;
            }

            int auswahl;

            try {
                auswahl = Integer.parseInt(eingabe) - 1;
            } catch (NumberFormatException e) {
                System.out.println("Ungültiges Zeichen! Bitte nur Zahlen eingeben.");
                continue;
            }

            if (auswahl < 0 || auswahl >= produkte.length) {
                System.out.println("Ungültige Produktauswahl!");
                continue;
            }

            // Afg_1c) Produkt und Preis bestimmen
            String produktName = produkte[auswahl];
            double preis = preise[auswahl];

            if (preis == 0.0) {
                System.out.println("Fach leer.");
                continue;
            }

            // Afg_1c1) Ausgewähltes Produkt und Preis ausgeben
            System.out.println("\nGewähltes Produkt: " + produktName);
            System.out.printf("Preis: %.2f Euro%n", preis);

            // Afg_1c2) & c3) Geld einwerfen
            // 3b) Bezahlvorgang
            double geld = 0.0;

            while (geld < preis) {

                // Afg_1c3) Fehlender Geldbetrag anzeigen
                System.out.printf("\nFehlender Geldbetrag: %.2f Euro%n", preis - geld);

                // Afg_1c4) Fehlenden Geldbetrag einwerfen
                System.out.print("Fehlender Geldbetrag einwerfen oder Aktion mit Eingabe -1 abbrechen: ");
                String geldEingabe = sc.next().replace(",", ".");

                // 3c) Bezahlvorgang abbrechen
                if (geldEingabe.equals("-1")) {
                    System.out.println("\nBezahlvorgang wird abgebrochen...");
                    break;
                }

                try {
                    geld += Double.parseDouble(geldEingabe);
                } catch (NumberFormatException e) {
                    System.out.println("Ungültiger Geldbetrag!");
                }
            }

            // Afg_1c5) Wechselgeld ausgeben
            // Afg_1c6) Ware ausgeben
            if (geld >= preis) {
                double wechselgeld = geld - preis;

                if (wechselgeld > 0) {
                    System.out.printf("\nBitte entnehmen Sie Ihr Wechselgeld: %.2f Euro%n", wechselgeld);
                }

                System.out.println("Bitte entnehmen Sie Ihre Ware: " + produktName);
            }
        }
        sc.close();
    }
}

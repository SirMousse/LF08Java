package tag08.uebungPapLoesung;

import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {

        // Tierdaten (vorgegeben)
        String[] namen = {"Root", "Java", "Echo", "Loop", "Bug", "Lag"};
        String[] arten = {"Katze", "Hund", "Papagei", "Hamster", "Kaninchen", "Schildkröte"};
        int[] alter = {3, 5, 12, 1, 2, 40};
        boolean[] vermittelbar = {true, true, false, true, true, false};

        Scanner sc = new Scanner(System.in);
        // Stufe 1: Begrüßung
        System.out.println("==========================================");
        System.out.println("  ShelterOS | Tierheim \"Zum wilden Byte\"");
        System.out.println("==========================================");
        System.out.print("Wie heißt du? ");
        String name = sc.nextLine();
        System.out.println("Hallo " + name + ", willkommen im Dienst!");

        // Stufe 2 und 3: Menü mit Auswahl in einer Schleife
        String auswahl;
        do {
            zeigeMenue();
            auswahl = sc.nextLine();

            switch (auswahl) {
                case "1":
                    zeigeZeiten();      // Stufe 2, ab Stufe 4 ausgelagert
                    break;
                case "2":
                    zeigeTiere();       // Stufe 4
                    break;
                case "3":
                    statistik();        // Bonusstufe 1
                    break;
                case "4":
                    sucheTier();        // Bonusstufe 2
                    break;
                case "0":
                    // nichts tun, die Schleife endet
                    break;
                default:
                    System.out.println("Ungültige Auswahl, bitte 0 bis 4 eingeben.");
            }
        } while (!auswahl.equals("0"));

        System.out.println("Tschüss " + name + ", bis zur nächsten Schicht!");
    }

    static void zeigeMenue() {
        System.out.println();
        System.out.println("----- HAUPTMENÜ -----");
        System.out.println("[1] Öffnungszeiten anzeigen");
        System.out.println("[2] Alle Tiere anzeigen");
        System.out.println("[3] Statistik anzeigen");
        System.out.println("[4] Tier suchen");
        System.out.println("[0] Programm beenden");
        System.out.print("Deine Auswahl: ");
    }

    static void zeigeTiere() {
        System.out.println("Unsere Tiere:");
        for (int i = 0; i < namen.length; i++) {
            System.out.println("  " + (i + 1) + ". " + namen[i] + " (" + arten[i] + ")");
        }
    }

    static void sucheTier() {
        System.out.print("Welches Tier suchst du? ");
        String suchname = sc.nextLine();
        boolean gefunden = false;

        for (int i = 0; i < namen.length; i++) {
            if (namen[i].equalsIgnoreCase(suchname)) {
                System.out.println("Name:         " + namen[i]);
                System.out.println("Tierart:      " + arten[i]);
                System.out.println("Alter:        " + alter[i] + (alter[i] == 1 ? " Jahr" : " Jahre"));
                System.out.println("Vermittelbar: " + (vermittelbar[i] ? "ja" : "nein"));
                gefunden = true;
            }
        }

        if (!gefunden) {
            System.out.println("Kein Tier mit dem Namen " + suchname + " gefunden.");
        }
    }

    static void statistik() {
        int anzahlVermittelbar = 0;
        for (int i = 0; i < namen.length; i++) {
            if (vermittelbar[i]) {
                anzahlVermittelbar++;
            }
        }
        System.out.println("Tiere gesamt:       " + namen.length);
        System.out.println("Davon vermittelbar: " + anzahlVermittelbar);
    }

    static void zeigeZeiten() {
        System.out.println("Öffnungszeiten:");
        System.out.println("  Di bis Fr  14:00 bis 18:00 Uhr");
        System.out.println("  Sa         10:00 bis 14:00 Uhr");
        System.out.println("  So und Mo  geschlossen");
    }
}


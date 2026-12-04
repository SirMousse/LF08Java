package tag05;

import java.util.Scanner;

public class Schleifen {
    
    public static void main(String[] args) {
        // 1. Rückwärts zählen mit der For Schleife

        System.out.println("=== Rückwärts zählen ===");

        for(int i = 5; i > 0; i--){
            System.out.println(i);
        }

        // 2. Schrittweise zählen können

        System.out.println("\n=== In Zweierschritten zählen ===");

        for(int i = 0; i <= 10; i += 2){
            System.out.println(i);
        }

        // 3. For Schleife mit Benutzereingabe

        Scanner scanner = new Scanner(System.in);

        System.out.println("\n=== Schleife mit Benutzereingabe ===");

        System.out.print("Wie viele Tiere werden gefüttert? ");

        int tiere = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= tiere; i++){
            System.out.println("Tier Nummer " + i + " wurde gefüttert.");
        }

        System.out.println("Fütterung ist abgeschlossen!");


        // 4. Mit Schleifen rechnen

        System.out.println("\n=== Thunfisch Buchhaltung ===");

        int gesamtDosen = 0;            // Sammelvariable

        for (int tag = 1; tag <= 7; tag++){

            gesamtDosen += 3;       

            System.out.println("Tag " + tag + " | Verbrauch bisher: " + gesamtDosen);
        }

        System.out.println("Gesamtverbrauch: " + gesamtDosen);

        // 5. Schleifen und Arrays

        System.out.println("\n=== Datenbank ausgeben ===");

        String[] tiernamen = {"Günther", "Mousse", "Ben", "Joel", "Sigi", "Peter"}; // Index 0 - 4

        for (int i = 0; i < tiernamen.length; i++){             // tiername.length = 5

            System.out.println("Tier " + (i+1) + ": " + tiernamen[i]);      // 1 Durchgang: 0 + 1 = 1 | [i] = Index?
                                                                            // Tier 1: Günther
                                                                            // 2 Durchgang: 1 + 1 = 2 | [i] -> 1 = [1]
                                                                            // Tier 2: Mousse

        }

        // 6. Arrays auch mit Schleifen befüllen

        System.out.println("\n=== Neues Tier Registrieren");

        String[] neuesTier = new String[3];

        // Schleife nimmt Werte im Array auf
        for (int i = 0; i < neuesTier.length; i ++){        // Index 2 -> length = 3 | i < 3

            System.out.println("Name von Tier " + (i +1) + ": ");       // 1. Durchgang: 0 + 1 = 1
                                                                        // 2. Durchgang: 1 + 1 = 2
                                                                        // 3. Durchgang: 2 + 1 = 3
            
            neuesTier[i] = scanner.nextLine();              // Index 0 = Proffesor Schnurrbert | Index 1 = Darth Hamster
                                                            // Index 2 = Obi Wan Kaninchen
        }

        System.out.println("\nRegistrierung abgeschlossen");

        // Schleife gibt mir die gespeicherten Werte im Array aus
        for (int i = 0; i < neuesTier.length; i++){

            System.out.println(neuesTier[i]);
        }

        // 7. For each Schleifen

        // Syntax
        // for (Datentyp variable : array){
        //      Anweisung;
        // }

        // String[] tiernamen = {"Günther", "Mousse", "Ben", "Joel", "Sigi"};

        for (String tiername : tiernamen){                          // for (Datentyp Laufvariable in Array)
            System.out.println(tiername + " ist anwesend");
        }

        // 8. Schleifen mit Bedingungen kombinieren

        System.out.println("\n=== Individuelle Tierbetreung ===");

        for(String tiername : tiernamen){

            if (tiername.equalsIgnoreCase("Günther")){
                System.out.println("Günther: Weltherrschaft wird vorbereitet!");
            } else if (tiername.equalsIgnoreCase("Mousse")){
                System.out.println("Mousse: Bitte keinen Käse füttern!");
            } else if (tiername.equalsIgnoreCase("Ben")) {
                System.out.println("Ben: Vorsicht hat hunger!!! Kann beissen!");
            } else if (tiername.equalsIgnoreCase("Joel")){
                System.out.println("Joel: Abstand halten! Kann bei zu niedriger Distanz zum Gitter mit Gegenständen werfen!");
            } else if (tiername.equalsIgnoreCase("Sigi")){
                System.out.println("Sigi: Nach Mitternacht zu füttern kann Lebensbedrohlich werden! VERBOTEN!!!");
            } else {
                System.out.println(tiername + " ist unauffällig!");
            }
        }

        // 9. Break -> Die Schleife wird vorzeitig beendet

        System.out.println("\n=== Günther Suche ===");

        String[] suchliste = {"Niklas", "Ralf", "Hozhabr", "Günther", "Yana"};

        for (String name : suchliste){

            System.out.println("Überprüfe: " + name);

            if (name.equalsIgnoreCase("Günther")){
                System.out.println("Günther wurde gefunden");
                System.out.println("Bitte Thunfisch bereitstellen!");

                break;
            }
        }

        System.out.println("Suche abgeschlossen!");

        // 10. Continue -> Einen Durchlauf überspringen

        System.out.println("\n=== Badetag ===");

        for (String tiername : tiernamen){

            if (tiername.equalsIgnoreCase("Günther")){
                System.out.println("Günther wird übersprungen!");
                System.out.println("Lebensgefahr für jeden Menschen!");

                continue;
            }

            System.out.println(tiername + " wird gebadet!");

            // break = die gesamte aktuelle Schleife wird beendet!

            // continue = nur der aktuelle Durchlauf wird übersprungen!

        
        }

        // 11. Verschachtelte for Schleifen

        System.out.println("\n=== Futterplatzkontrolle ===");

        // Äußere Schleife
        for (int raum = 1; raum <= 3; raum++){
            
            System.out.println("Betrete Raum: " + raum);

            // Innere Schleife
            for (int platz = 1; platz <= 4; platz++){
                System.out.println("Raum " + raum + " | Futterplatz " + platz + " überprüft!");
            }
        }

        scanner.close();
    }

    
}

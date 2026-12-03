package tag04;

import java.util.Scanner;

public class Schleifen {
    public static void main(String[] args) {
        // 1. Warum brauchen wir Schleifen?

        System.out.println("Günther erhält eine Dose Thunfisch!");
        System.out.println("Günther erhält eine Dose Thunfisch!");
        System.out.println("Günther erhält eine Dose Thunfisch!");
        System.out.println("Günther erhält eine Dose Thunfisch!");
        System.out.println("Günther erhält eine Dose Thunfisch!");

        // 2. While-Schleife

        // while = SOLANGE

        // Syntax
        // while (Bedingung){
        //      Anweisungen;
        // }

        System.out.println("\n=== While Schleife ===");

        int thunfischDosen = 0;

        while (thunfischDosen < 5){

            thunfischDosen++;
            System.out.println("Günther erhält Dose " + thunfischDosen);

        }

        System.out.println("Günther wurde gefüttert!");
        System.out.println("Günther ist trotzdem unzufrieden.");

        // 3. While Schleife mit Countdown

        System.out.println("\n=== Server Neustarten ===");

        int countdown = 5;

        while (countdown > 0) {

            System.out.println("Neustart in: " + countdown);

            countdown--;
            // Falls man es genau eine Sekunde runterzählen lassen möchte
            // try{
            //     Thread.sleep(1000);
            // } catch (Exception e){
            //     Thread.currentThread().interrupt();
            //     System.out.println("Die Wartezeit wurde unterbrochen");
            // }
        }

        System.out.println("SERVER REBOOT!");
        System.out.println("ERROR: Günther sitzt noch auf dem Server!");

        // 4. Do-While Schleife

        // do-while Schleife wird IMMER mindestens einmal ausgeführt

        // Syntax:
        // do {
        //      Anweisungen;
        // } while (Bedingung);

        System.out.println("\n=== Do While Schleife ===");

        int mousseHunger = 0;

        do {

            System.out.println("Mousse erhält einen Snack");
            
        } while (mousseHunger > 0);

        // 5. Do While Schleife mit Scanner
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n=== Eingabevalidierung ===");

        int anzahlTiere;

        do{

            System.out.print("Wie viele Tiere werden gefüttert? ");
            anzahlTiere = scanner.nextInt();

            if (anzahlTiere < 0){
                System.out.println("Error: Negative Tiere wurden nicht gefunden!");
            }

        } while (anzahlTiere < 0);
            
        System.out.println("Anzahl der Tiere: " + anzahlTiere);

        // 6. For Schleife

        // Syntax:
        // for (Startwert; Bedingung; Aktualisierung){
        //      Anweisung
        // }

        // Startwert
        // int i = 0

        // Bedingung
        // i < 5

        // Aktualisierung
        // i++

        System.out.println("\n=== For Schleifen ===");

        for (int i = 0; i < 5 ; i++){
            System.out.println("Schleifendurchlauf: " + i);
        }


    }
}

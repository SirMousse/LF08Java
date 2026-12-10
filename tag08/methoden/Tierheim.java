package tag08.methoden;

public class Tierheim {

    String name;
    // 1. Methode erstellen
    // Ziel = Was soll die Methode können? -> Methodendefinition

    // Klassenmethode
    // Aufbau:
    // public static void methodenName (Parameter){
    //      Anweisung
    // }
    public static void oeffnungszeiten(){
    // public = die Methode darf von anderen Programmteilen verwendet werden
    // static = wird benötigt, damit wir die Methode direkt aus der ebenfalls
    //          statischen main Methode aufrufen können
    // void   = Methode gibt keinen Wert zurück
    // oeffnungszeiten = ein Name der Methode (beschreibt was die Methode tun soll)
    // ()     = dadrin können später Parameter stehen

        // Methodenrumpf
        System.out.println("=== Öffnungszeiten ===");
        System.out.println("Montag bis Freitag");
        System.out.println("08:00 bis 18:00 Uhr");
        System.out.println("Günther arbeitet grundsätzlich nicht!");
    }

    // Methoden können auch Rückgabewerte haben - return
    public static int berechneFuttermenge(int tiere, int grammProTier){
    // public   = Öffentlich zugänglich
    // static   = Klassenmethode
    // int      = Rückgabetyp
    // berechneFuttermenge = Methodename
    // int tiere = Erster Parameter
    // int grammProTier = Zweiter Parameter

        // Berechnung die wir durchführen
        int gesamt = tiere * grammProTier;      // 5 * 200 = 1000

        return gesamt;
        // = gibt uns das Ergebnis zurück
    }

    // Informationen über einen Hund ausgeben
    public static void hundInformation(Hund hund){

        System.out.println("=== Hundeakte ===");

        System.out.println("Name: " + hund.getName());

        System.out.println("Alter: " + hund.getAlter());
    }

    // Information über eine Katze
    public static void katzeInformation(Katze katze){

        System.out.println("=== Katzenakte ===");

        System.out.println("Name: " + katze.getName());

        System.out.println("Alter: " + katze.getAlter());
    }
}

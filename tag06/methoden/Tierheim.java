package tag06.methoden;

public class Tierheim {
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
}

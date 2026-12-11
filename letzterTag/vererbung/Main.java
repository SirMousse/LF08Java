package letzterTag.vererbung;

public class Main{

    public static void main(String[] args){

        // // Objekt der Klasse Tier erstellen
        // Tier tier = new Tier("Bob", 5);

        // // Methoden aufrufen
        // tier.vorstellen();

        // tier.schlafen();

        // Objekt der Unterklasse erstellen
        // Hund hund = new Hund("Mousse", 6);

        // // Upcasting
        // Tier tier1 = hund;

        // Geerbten Methoden
        // hund.vorstellen();

        // hund.schlafen();

        // Geerbten Getter aufrufen
        // System.out.println(hund.getName());

        // System.out.println(hund.getAlter());

        // Eigene Methode der Unterklasse Hund testen
        // hund.bellen();

        // Objekt der Unterklasse (Katze) erstellen
        // Katze katze = new Katze("Günther", 1);

        // Geerbten Methoden
        // katze.vorstellen();

        // katze.schlafen();

        // Eigene Methode der Unterklasse Katze testen
        // katze.miauen();

        // Laute Testen
        // hund.lautGeben();
        // katze.lautGeben();

        // katze.vorstellen();

        // Polymorphie
        Tier tier1 = new Hund("Mousse", 6);

        Tier tier2 = new Katze("Günther", 1);

        // Testen ob Methoden aufgerufen werden können
        tier1.lautGeben();

        tier2.lautGeben();

        // Grenzen der Polymorphie testen
        tier1.lautGeben();
        tier1.schlafen();
        tier1.vorstellen();
        // tier1.bellen(); -> kennt Java nicht

        // MERKSATZ ZUR POLYMORPHIE
        // ... der Referneztyp entscheidet, welche Methode wir aufrufen dürfen.
        // Der tatsächliche Objekttyp entscheidet bei überschriebenen Objektmethoden,
        // welche Implementierung ausgeführt wird!

        Tier[] tiere ={
            new Hund ("Mousse", 5),
            new Katze ("Günther", 1),
            new Hund("Sniffington", 3),
            new Katze("Lord Thunfisch", 2)
        };

        // Array mit einer For Schleife durchlaufen
        for (int i = 0; i < tiere.length; i++){
            tiere[i].lautGeben();
        }

        // Array mit einer For Each Schleife ausgeben lassen
        for (Tier tier: tiere){
            tier.lautGeben();
        }

        // Methodenaufruf
        tierInformation(tier2);
        
    }

    // Schritt 1: Neue Methode außerhalb der main-Methode erstellen
    // ABER innerhalb der Klasse Main
    public static void tierInformation(Tier tier){
        System.out.println("=== Tierakte ===");
        System.out.println("Name: " + tier.getName());
        System.out.println("Alter: " + tier.getAlter());

        tier.lautGeben();

        System.out.println("=========================");
    }
    // Ende der tierInformation Methode
}
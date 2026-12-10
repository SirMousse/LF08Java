package tag08.methoden;

public class Main {
    public static void main(String[] args) {
        // Attribute: Was hat ein Objekt? (Name, Alter)
        // Methoden: Was kann ein Objekt? (miauen, bellen)
        // Klasse: Wie ist ein Objekt aufgebaut
        // Objekt: Das konkrete Exemplar einer Klasse

        // Siehe Tierheim.java Schritt 2
        // Methode auzurufen
        // Klassenmethode aufrufen
        // klassenname.methodenName();
        Tierheim.oeffnungszeiten();

        // Objekt erstellen
        Hund hund = new Hund("Mousse", 6);
        // Hund    = Datentyp
        // hund    = Referenz 
        // new     = Erstellt ein neues Objekt
        // Hund()  = Konstruktor 
        Katze katze = new Katze("Günther", 1);

        // Objektmethode aufrufen
        hund.vorstellen();
        hund.bellen();

        katze.vorstellen();
        katze.miauen();
        // Methoden können öfters aufgerufen werden!
        katze.miauen();

        // Methoden aber mit Schleifen kombinieren
        for (int i = 0; i < 5; i++){
            hund.bellen();
        }

        //Methodenaufruf mit Argument
        // Argument
        // ... steht beim Methodenaufruf
        // ... konkreter Wert
        // hund.fressen("Hähnchen"); -> Hähnchen = das Argument
        hund.fressen("Hähnchen");
        hund.fressen("Käse");
        hund.fressen("die Hausaufgaben");

        // Methode mit mehreren Parametern
        // Methodenaufruf mit mehreren Argumenten
        katze.fuettern("Thunfisch", 30);
        // !!! Reihenfolge muss unebdingt beachtet werden!!!

        katze.betreuen("Peter", 30, true);
        katze.betreuen("Ralf", 45, true);
        katze.betreuen("Ann", 15, false);

        // Methode aufrufen zum Eigenschaften verändern
        hund.geburtstag();
        hund.geburtstag();

        // 1. Methodenaufruf
        // int futtermenge = neu angelegte Variable
        // Katze = Klasse / Datei
        // berechneFuttermenge = ist unsere Rechnung
        // 5 ud 200 = Argumente
        int futtermenge = Tierheim.berechneFuttermenge(5, 200);

        System.out.println("Benötigtes Futter: " + futtermenge + " Gramm");

        // Eigenschaften direkt verändern
        // hund.name = "Kartoffelsalat"; // Fehler durch Datenkapselung
        // hund.alter = -500;   // Fehler durch Datenkapselung

        hund.vorstellen();

        // Getter aufrufen und Rückgabewert speichern für Hund
        String hundename = hund.getName();
        int hundealter = hund.getAlter();

        // Getter aufrufen und Rückgabewert speichern für Katze
        String katzenname = katze.getName();
        int katzenalter = katze.getAlter();

        // Werte ausgeben für Hund
        System.out.println(hundename);
        System.out.println(hundealter);

        // Werte ausgeben für Katze
        System.out.println(katzenname);
        System.out.println(katzenalter);

        // Alten Namen ausgeben des Hundes
        System.out.println(hund.getName());

        // Alten Namen ausgeben der Katze
        System.out.println(katze.getName());

        // Neuen Namen setzen für Hund
        hund.setName("Sniffigton");

        // Neuen Namen setzen für katze
        katze.setName("Thunfisch Lord");

        // Neuen Name jetzt ausgeben für den Hund
        System.out.println(hund.getName());

        // Neuen Name jetzt ausgeben für Katze
        System.out.println(katze.getName());

        // Alter verändern für Hund
        hund.setAlter(5);

        // Alter verändern für Katze
        katze.setAlter(1);

        // Hund vorstellen lassen
        hund.vorstellen();

        // Katze vorstellen lassen
        katze.vorstellen();

        Hund komischerHund = new Hund("Zombie", -500);

        komischerHund.vorstellen();

        // Test für die Katze
        katze.setName("Lord Thunfisch");

        System.out.println(katze.getName());

        Katze komischeKatze = new Katze("", -10 );

        komischeKatze.vorstellen();

        // Information im Tierheim anzeigen
        Tierheim.hundInformation(hund);
        Tierheim.katzeInformation(katze);

        // Methodenüberladung testen
        hund.fressen();

        hund.fressen("Käse");

        hund.fressen("Hähnchen", 200);

        // Methoden anhand Signatur unterscheiden
        hund.fressen("Leberwurst");
        hund.fressen(-25);

        // Reihenfolge der Argumente
        // hund.fressen("Käseauflauf", -150);
        // hund.fressen(200, "Lachs");

        // Aufrufen der Methode, wo mehrere Methoden enthalten sind
        hund.tagesablauf();
    }
}

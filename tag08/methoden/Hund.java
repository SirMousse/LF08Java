package tag08.methoden;

public class Hund {
    
    // Attribute (Eigenschafte)
    // String name;
    // int alter;

    // Datenkaspselung mit private
    // ... bedeutet, dass wir den direkten zugriff auf unsere Daten einschränken und kontrollieren können.
    private String name;
    private int alter;

    // Konstruktor
    // public Hund(String name, int alter){
    //     // this.name = Eigenschaft unseres Objekt
    //     // name = Übergebenes Parameter

    //     this.name = name;
    //     // this.name = name; -> Speichert das Parameter im Objekt
    //     this.alter = alter;
    //     }

        // Konstruktor verbessern
        public Hund(String name, int alter){

            // Standartwerte festlegen
            this.name = "Unbekannt";
            this.alter = 0;

            // Setter mit Validierung verwenden
            setName(name);
            setAlter(alter);
        }

        // Methode 
        public void bellen() {
            System.out.println(name + " macht Wuff!");
        }

        // Methode
        public void vorstellen(){
            System.out.println("Hallo ich bin " + name + " und bin " + alter + " Jahre alt!");
        }

        // Methoden ohne Parameter
        public void schlafen(){
            System.out.println(name + " schläft!");
            System.out.println("Bitte nicht stören!");
        }

        // Methoden mit Parametern
        // Parameter
        // ... steht in der tatsächlichen Methodendefintion drin
        // ... ist ein Platzhalter
        // public void fressen(String futter){
        //     // String futter -> Parameter
        //     System.out.println(name + " frisst " + futter);
        // }

        // Methoden können Attribute verändern
        public void geburtstag(){

            alter++;

            System.out.println(name + " hat Geburtstag!");

            System.out.println("Neues Alter: " + alter);
        }

        // Getter -> gibt uns den Namen unseres Hundes zurück
        public String getName(){
        // public -> von außen aufrufbar
        // String -> Datentyp des Rückgabewertes
        // getName -> Name unserer Methode
        // ()     -> keine Parameter notwendig
        

            return name;
            // return name; -> gibt den Namen zurück
        }

        
        // Getter - gibt das Alter unseres Hundes zurück
        public int getAlter(){

            return alter;
        }

        // Setter - Verändert den Namen unseres Hundes
        // public void setName(String name){
        // public -> von außen aufrufbar
        // void -> kein Rückgabewert
        // setName -> Name unserer Methode
        // String name -> Parameter für den neuen Namen
        

            // this.name = name;
            // this.name = name; -> Speichert den neuen Namen 
            // this.name -> Attribut des Objekts
            // name -> Übergebener Parameter
        // }

        // Setter Validierung des Namens
        public void setName(String name){

            // Überprüfen ob ein Name vorhanden ist
            if (name != null && !name.isBlank()){
            // null -> keine Objektrefernz vorhanden (leer)
            // isBlank() -> prüft ob leerer Text oder nur Leerraum

                //Name gespeichert
                this.name = name;
            
            } else {

                System.out.println("Der Name darf nicht leer sein!");
                System.out.println("Auch ein Hund braucht einen Namen");
            }
        }

        // Setter - Verändert das Alter unseres Hundes (negative Zahlen okay)
        // public void setAlter(int alter){

        //     this.alter = alter;
        // }

        // Setter mit Validierung
        // Validierung
        // ... bedeutet, wir überrüfen, ob ein Wert unseren 
        //      Anforderungen entspricht
        public void setAlter(int alter){

            // Überprüfen ob es ein gültiges Alter ist
            if (alter >= 0 && alter <= 32){

                // Gültiger Wert wird gespeichert
                this.alter = alter;
            
            } else {

                // Ungültiger Wert wird nicht gespeichert 
                System.out.println("Ungültiges Alter!");
                System.out.println("Zeitreisen sind verboten!");
            }
        }

        // Methodenüberladung (eng. Method Overloading)
        // ... liegt vor, wenn mehrere Methoden denselben Namen besitzen,
        //     sich aber in ihren Parameterlisten unterscheiden

        // Methodenüberladung Variante 1
        // Methode ohne Parameter
        // public void fressen(){
        //     System.out.println(name + " frisst irgendetwas!");
        // }

        // Methodenüberladung Variante 2
        // Methode mit Parametern
        // public void fressen(String futter){
        // // Methodensignatur
        // // public void -> Nicht Bestandteil der Methodensignatur
        // // fressen -> Name der Methodensignatur
        // // (String futter) -> Parameterliste der Methodensignatur
        // // = fressen(String) -> Methodensignatur
        //     System.out.println(name + " frisst " + futter);
        // }

        // Methodenüberladung Variante 3
        // Methode mit zwei Parametern
        // public void fressen(String futter, int menge){
        //     System.out.println(name + " frisst " + menge + " Gramm " + futter);
        // }

        // Methodenüberladung 
        // mit Unterschiedlichen Datentypen
        // public void fressen(int menge){
        //     System.out.println(name + " frisst " + menge + " Gramm Hundefutter!");
        // }


        // Reihenfolge der Parameter ist wichtig
        // public void fressen(int menge, String futter){
        //     System.out.println(name + " möchte " + menge + " Gramm " + futter + " aber schnell!");
        // }

        // DRY = Don't Repeat Yourself! (Wiederhole dich nicht unnötig!)

        // Variante 1 - Keine Information
        public void fressen(){
            // Standartfutter und Standardmenge
            fressen("Hundefutter", 100);    // Interner Methodenaufruf
        }

        // Variante 2 - Nur das Futter
        public void fressen(String futter){
            // Übergeben das Futter und einen Standardmenge
            fressen(futter, 150);
        }

        // Variante 3 - Nur die Menge
        public void fressen(int menge){
            // Übergeben Standardfutter und einen bestimmte Menge
            fressen("Hähnchen", menge);
        }

        // Variante 4 - Zentrale Methode mit Validierung
        public void fressen(String futter, int menge){

            // Überprüfung ob die Menge gültig ist
            if (menge > 0){

                System.out.println("Fütterungszeit");

                System.out.println(name + " frisst " + menge + " Gramm " + futter);
            
            } else {

                System.out.println("Ungültige Futtermenge!");

                System.out.println(name + " kann keine negative Menge fressen!");
            }
        }

        // Methoden sinnvoll miteinander kombinieren
    
        // Methode, die andere Methoden aufruft
        public void tagesablauf(){

            System.out.println("=== Ein Tag mit " + name + " ===");

            vorstellen();

            fressen("Hähnchen mit Reis", 400);

            bellen();

            schlafen();

            bellen();

            fressen("Hundefutter", 350);

            System.out.println("=== FEIERABEND ===");
        }


}

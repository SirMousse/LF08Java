package tag07.methoden;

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
        public void fressen(String futter){
            // String futter -> Parameter
            System.out.println(name + " frisst " + futter);
        }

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


}

package tag08.methoden;

public class Katze{
    
    // Attribute (Eigenschaften) / Datenkapselung
    private String name;
    private int alter;

    // Konstruktor verbessern
    public Katze(String name, int alter){
        
        // Standartwerte festlegen
        this.name = "Unbekannt";
        this.alter = 0;

        // Setter mit Validierung
        setName(name);
        setAlter(alter);
    }

    // Methode
    public void miauen(){
        System.out.println(name + " macht Miau!");
    }

    // Methode
    public void vorstellen(){
        System.out.println("Hallo ich bin " + name + " und bin " + alter + " Jahre alt!");
    }

    // Methoden mit mehreren Parametern

    public void fuettern(String futter, int menge){
        System.out.println(name + " bekommt " + menge + " Gramm " + futter);
    }

    // Parameter können unter unterschiedliche Datentypen haben
    public void betreuen(String futterSklave, int minuten, boolean streicheln){

        System.out.println(futterSklave + " bretreut " + name);

        System.out.println("Dauer: " + minuten + " Minuten");

        if (streicheln){

            System.out.println(name + " wird gestreichelt!");

        } else {

            System.out.println(name + " hat keine Lust auf dich!");
        }
    }

    // Getter für den Namen der Katze
    public String getName(){
        return name;
    }

    // Getter für das Alter der Katze
    public int getAlter(){
        return alter;
    }

    // Setter für den Namen der Katze
    public void setName(String name){

        // Überprüfe ob ein Name vorhanden ist
        if (name != null && !name.isBlank()){

            //Name gespeichert
            this.name = name;
        
        } else {

            System.out.println("Der Name darf nicht leer sein!");
            System.out.println("Auch eine Katze braucht einen Namen!");
        } 
    }

    // Setter für das Alter der Katze
    public void setAlter(int alter){

        // Überprüfung ob es ein gültiges Alter ist
        if (alter >= 0 && alter <= 39){

            // Gültigen Wert speichern
            this.alter = alter;
        
        } else {

            // Ungültiger Wert wird nicht gespeichert 
            System.out.println("Ungültiges Alter!");
            System.out.println("Zeitreisen sind verboten!");
        }
    }
}

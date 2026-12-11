package letzterTag.vererbung;

// das ist unsere Oberklasse
// ... hier schreiben wir gemeinsame Fähigkeiten und Eigenschaften hinein

// Vererbung
// ... ist ein Konzept der objektorientierten Programmierung, bei dem eine Unterklasse (hund bzw. Katze für uns)
//     Eigenschaften und Methoden einer Oberklasse (Tier) übernehmen und um eigene Funktionen erweitern kann.

// BEACHTE:
// Ein Hund kann nicht automatisch miauen, nur weil die Klasse Katze ebenfalls von Tier erbt!
// Unterklasse erben von ihrer Oberklasse, nicht von ihren Geschwisterklassen!
// -> Geschwisterklassen in unserem Fall sind die Unterklassen Hund.java und Katze.java
public class Tier {
    
    // Attribute (Eigenschaften)
    private String name;
    private int alter;

    // Konstruktor
    public Tier(String name, int alter){

        this.name = name;
        this.alter = alter;
    }

    // Getter für Namen
    public String getName(){
        return name;
    }

    // Getter für das Alter
    public int getAlter(){
        return alter;
    }

    // Gemeinsame Methode aller Tiere
    public void vorstellen(){
        System.out.println("Hallo, ich bin " + name + " und bin " + alter + " Jahre alt!");
    }

    // Gemeinsame Methode aller Tiere
    public void schlafen(){
        System.out.println(name + " schläft!");
        System.out.println("Energiesparmodus aktiviert!");
    }

    // Allgemeine Methode für Tiergeräusche
    public void lautGeben(){
        System.out.println(name + " macht ein Geräusch!");
    }
}

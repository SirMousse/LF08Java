package tag07.methoden;

public class Katze{
    
    // Attribute (Eigenschaften)
    String name;
    int alter;

    // Konstruktor
    public Katze(String name, int alter){
        this.name = name;
        this.alter = alter;
    }

    // Methode
    public void miauen(){
        System.out.println(name + " macht Miau!");
    }

    // Methode
    public void vorstellen(){
        System.out.println("Hallo ich bin " + name + " und bin" + alter + " Jahre alt!");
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

    
}

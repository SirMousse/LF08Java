package tag06.methoden;

public class Katze {
    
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
}

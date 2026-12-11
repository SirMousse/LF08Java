package letzterTag.vererbung;

// extends = Erbt von bzw. erweitert
public class Hund extends Tier{
    
    // Konstruktor der Unterklasse (eng. Subclass)
    public Hund(String name, int alter){

        // Konstrukot der Oberklasse (eng. Superclass) aufrufen
        super(name, alter);
        //super(...) -> Konstruktor der Oberklasse anzusprechen
    }

    // Eigene Methode hinzufügen zur Unterklasse
    public void bellen(){
        System.out.println(getName() + " macht Wuff!");
    }

    // Methode der Oberklasse überschreiben
    @Override   // Annotation
    public void lautGeben(){
        bellen();
    }

}

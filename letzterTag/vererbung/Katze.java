package letzterTag.vererbung;

public class Katze extends Tier {
    
    // Konstruktor der Unterklasse
    public Katze(String name, int alter){

        // Konstruktor der Oberklasse
        super(name, alter);
    }

    // Eigene Methode der Unterklasse
    public void miauen(){
        System.out.println(getName() + " macht Miau!");
    }

    // Methode der Oberklasse überschreiben
    @Override
    public void lautGeben(){
        miauen();
    }

    // Geerbte Methoden erweitern mit super
    @Override
    public void vorstellen(){

        // Ursprüngliche Methode der Oberklasse aufrufen
        super.vorstellen();

        // Eigene Funktion ergänzen
        System.out.println("Ich bin ein großer Stubentiger!");
        System.out.println("Menschen sind mein Personal!");
    }
}

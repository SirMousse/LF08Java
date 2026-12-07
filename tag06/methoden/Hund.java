package tag06.methoden;

public class Hund {
    
    // Attribute (Eigenschafte)
    String name;
    int alter;

    // Konstruktor
    public Hund(String name, int alter){
        // this.name = Eigenschaft unseres Objekt
        // name = Übergebenes Parameter

        this.name = name;
        // this.name = name; -> Speichert das Parameter im Objekt
        this.alter = alter;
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
}

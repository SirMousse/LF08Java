package tag02;
import java.math.BigDecimal;

public class Datentypen {
    public static void main(String[] args){
        String name = "Root";   // Text
        int alter = 7;          // ganze Zahl
        double gewicht = 6.5;   // Kommazahl (Gleitkommazahl)
        char gehege = 'A';      // einzelner UTF-16-Codewert, einfache Anführungszeichen
        boolean vermittelt = false; // Wahrheitswerte: true oder false

        System.out.println("Name: " + name);
        System.out.println("Alter: " + alter);
        System.out.println("Gewicht:" + gewicht + " kg");
        System.out.println("Gehege: " + gehege);
        System.out.println("Vermittelt: " + vermittelt);

        // Andere Datentypen die verwendet werden können
        byte kleineZahl = 100;   // -128 bis 127
        short mittlerZahlen = 30000; // -32768 bis 32767 
        long grosseZahlen = 3000000000L;    // Sehr sehr sehr große Zahlen. Das L kennzeichnet ein long-Literal
        float messwert = 4.2f;  // Gleitkommazahl mit ca. 7 signifikanten Dezimalstellen 
        System.out.println(kleineZahl + ", " + mittlerZahlen + ", " + grosseZahlen + ", " + messwert);

        // final: Nach der ersten Zuweisung nicht erneut zuweisen
        final int tageProWoche = 7;
        System.out.println(tageProWoche);

        // Für Geldbeträge wird BigDecimal verwendet, da float sowie double zu Rundungsfehlern führen können
        // Problem mit double
        double zahl1 = 0.1;
        double zahl2 = 0.2;

        System.out.println(zahl1 + zahl2);

        // BigDecimal nutzen
        BigDecimal zahl3 = new BigDecimal("0.1");
        BigDecimal zahl4 = new BigDecimal("0.2");

        BigDecimal ergebnis = zahl3.add(zahl4);     // Addieren (+)
        System.out.println(ergebnis);

        BigDecimal ergebnis2 = zahl3.subtract(zahl4);     // Subtraktion (-)
        System.out.println(ergebnis2);

        BigDecimal ergebnis3 = zahl3.multiply(zahl4);     // Multiplikation (*)
        System.out.println(ergebnis3);

        BigDecimal ergebnis4 = zahl3.divide(zahl4);     // Division (/)
        System.out.println(ergebnis4);
    }
}

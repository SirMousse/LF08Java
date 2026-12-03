package tag04;

// 1. Schritt um den Scanner zu benutzen
import java.util.Scanner;

public class Benutzereingaben {
    
    public static void main(String[] args){
    
        // 1. Was ist ein Scanner?
    Scanner scanner = new Scanner(System.in);
    // Scanner           = Der Datentyp unserer Variablen
    // scanner           = Der Nasme unserer Variabeln (Dürften da auch einen anderen nutzen)
    // =                 = Weißt der Variablen den EWert zu
    // new Scanner (...) = Erstellt ein neues Scanner Objekt
    // System.in         = Die Standardeingabe unseres Programmes

    // 2. Unsere erste Benutzereingabe

    System.out.println("=== 2. Erste Benutzereingab ===");

    System.out.print("Wie heißt du?");

    String benutzer = scanner.nextLine();

    System.out.println("Hallo " + benutzer + "!");
    

    // 3. Texte Einlesen -> nextLine()

    System.out.println();
    System.out.println("=== 3. Tieraufnahme ===");

    System.out.print("Wie heißt das Tier? ");
    String name = scanner.nextLine();

    System.out.print("Welche Tierart? ");
    String art = scanner.nextLine();

    System.out.println("Name: " + name);
    System.out.println("Tierart: " + art);

    // nextLine() = Text mit Trennzeichen akzeptiert
    // next() = nur ein Wort/ Zeichen bis zum Trennzeichen (Bsp.: Leerzeichen)

    // 4. Zahlen einlesen -> nextInt

    System.out.println();
    System.out.println("=== 4. Zahlen einlesen ===");

    System.out.print("Wie alt bist du? ");
    int alter = scanner.nextInt();

    scanner.nextLine();

    System.out.println("Ich bin " + alter + " Jahre alt.");

    // 5. Die NextLine Falle

    System.out.println();
    System.out.println("=== 5. Die nextLine Falle ===");

    System.out.print("Wie viele Tiere werden aufgenommen? ");
    int anzahl = scanner.nextInt();
    
    scanner.nextLine();

    System.out.print("Welches Futter wird benötigt? ");
    String futter = scanner.nextLine();

    System.out.println("Anzahl der Tiere: " + anzahl);
    System.out.println("Futter: " + futter);

    // 6. Eingabe Prüfen

    System.out.println();
    System.out.println("=== 6. Eingabe prüfen ===");

    System.out.print("Wie alt ist dein Hund? ");
    int hund = scanner.nextInt();

    scanner.nextLine();

    if (hund < 0){
        System.out.println("Ungültiges Alter!");
        System.out.println("Dein Hund ist noch auf Zeitreise!");
    } else if (hund == 0) {
        System.out.println("Dein Hund ist ein Welpe im Kampfmodus!");
    } else if (hund >= 10){
        System.out.println("Senior Developer Status erreicht!");
    } else {
        System.out.println("Dein Hund lebt sein bestes Leben gerade!");
    }
    }
}

package tag04;

public class Arrays {
    public static void main(String[] args) {
        // 1. Warum brauchen wir Arrays

        System.out.println("=== 1. Ohne Arrays ===");

        String tier1 = "Root";
        String tier2 = "Java";
        String tier3 = "Loop";
        
        System.out.println(tier1);
        System.out.println(tier2);
        System.out.println(tier3);

        // 2. Was ist ein Array?

        System.out.println();
        System.out.println("=== 2. Unser erstes Array ===");

        String[] namen = {"Root", "Java" , "Loop"};
        // String   = Datentyp
        // []       = zeigen uns an, das es sich um ein Array handelt
        // namen    = Name unserer Array Variable
        // =        = Zuweisung
        // {"Root", "Java" , "Loop"} = Die Werte, die im Array gespeichert werden

        // 3. Einzelne Arrays auslesen

        // Allgemeiner Aufbau:
        // arrayName[Index]

        System.out.println();
        System.out.println("=== 3. Elemente auslesen ===");

        System.out.println(namen[0]);
        System.out.println(namen[1]);
        System.out.println(namen[2]);

        // 4. Elemente zu verändern
        System.out.println();
        System.out.println("=== 4. Elemente verändern ===");

        System.out.println("Vorher: " + namen[1]);

        namen[1] = "Echo";

        System.out.println("Danach: " + namen[1]);

        // 5. Plätze festlegen
        // Java legt jetzt fest das unser Array 10 Plätze zur verfügung hat
        String[] tiere = new String[10];

        tiere[0] = "Hund";
        tiere[1] = "Katze";
        tiere[2] = "Hamster";
        tiere[3] = "Schlange";
        tiere[4] = "Kaninchen";

        String[] helden = {"Barbar", "Druiden", "Paladin"};

        String[] neueHelden = new String[helden.length + 1];
        System.out.println(helden[2]);
        // For Schleife einbauen müssen -> Werte vom Array helden auf neueHelden umgeschrieben
        neueHelden[3] = "Zauberin";
        System.out.println(neueHelden[3]);

        // 6. Wie lang ist unser Array?

        System.out.println();
        System.out.println("=== 5. Länge eines Arrays ===");

        System.out.println("Anzahl der Plätze: " + namen.length);

        int letzterIndex = namen.length - 1;

        System.out.println("Letzter Index: " + letzterIndex);
        System.out.println("Letzte Tier: " + namen[letzterIndex]);
    }
}

package letzterTag.gui;

// Schritt 1
import javax.swing.*;       // Benutzeroberfläche
import java.awt.*;          // Layout
import java.util.Random;    // Zufallszahl

public class WuerfelSimulator {
    
    public static void main(String[] args){

        // Schritt 2 : Fenster
        JFrame fenster = new JFrame("Würfelsimulator");

        fenster.setSize(400, 300);
        fenster.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenster.setLayout(new GridLayout(2, 1));                // 2 = Zeilen | 1 = Spalte
        fenster.setVisible(true);

        // Schritt 3: Anzeige und Buttons erstellen
        JLabel anzeige = new JLabel("Würfel jetzt!");

        anzeige.setHorizontalAlignment(JLabel.CENTER);
        anzeige.setFont(new Font("Arial", Font.BOLD, 30));

        JButton button = new JButton("Würfeln");

        fenster.add(anzeige);
        fenster.add(button);

        // Schritt 4: Würfelfunktion programmieren
        Random zufall = new Random();

        button.addActionListener(e ->{

            int zahl = zufall.nextInt(6) + 1;

            anzeige.setText("Gewürfelt: " + zahl);
        });
    }
}

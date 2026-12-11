package letzterTag.gui;

import javax.swing.*;

public class Inventar {
    public static void main(String[] args){
        // Neues Fenster zu erschaffen
        JFrame fenster = new JFrame();

        // Titel in unserem Fenster haben
        fenster.setTitle("Mein Inventar");

        //Größe des Fenster festsetzen
        fenster.setSize(600, 400);  // breite, höhe

        // Beendet Programm beim Schließen
        fenster.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // "Rucksack" erstellen
        JPanel panel = new JPanel();

        JLabel label = new JLabel("Dein Inventar");
        JButton button = new JButton("Öffnen");

        panel.add(label);
        panel.add(button);

        fenster.add(panel);

        // Platzierung des Fensters in der Mitte meines Bildschirmes
        fenster.setLocationRelativeTo(null);

        // Mach das ganze sichtbar
        fenster.setVisible(true);
    }
}

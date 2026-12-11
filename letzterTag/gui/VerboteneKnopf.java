package letzterTag.gui;

import javax.swing.*;

public class VerboteneKnopf {
    
    public static void main(String[] args){
        // Neues Fenster zu erschaffen
        JFrame fenster = new JFrame();

        // Titel in unserem Fenster haben
        fenster.setTitle("Der verbotene Knopf");

        //Größe des Fenster festsetzen
        fenster.setSize(600, 400);  // breite, höhe

        // Beendet Programm beim Schließen
        fenster.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Button einfügen
        JButton button = new JButton("Nicht drücken");

        fenster.add(button);

        // Platzierung des Fensters in der Mitte meines Bildschirmes
        fenster.setLocationRelativeTo(null);

        // Mach das ganze sichtbar
        fenster.setVisible(true);
    }
}

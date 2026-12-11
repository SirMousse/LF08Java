package letzterTag.gui;

import javax.swing.*;

public class MagischeInnenschrift {
    public static void main(String[] args){

        // Neues Fenster zu erschaffen
        JFrame fenster = new JFrame();

        // Titel in unserem Fenster haben
        fenster.setTitle("Abenteuer");

        //Größe des Fenster festsetzen
        fenster.setSize(600, 400);  // breite, höhe

        // Beendet Programm beim Schließen
        fenster.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Text einsetzen
        JLabel label = new JLabel("Willkommen, Abenteurer!");

        fenster.add(label);

        // Text verändern
        label.setText("Ein wilder Bug erscheint!");

        String text = label.getText();

        

        // Platzierung des Fensters in der Mitte meines Bildschirmes
        fenster.setLocationRelativeTo(null);

        // Mach das ganze sichtbar
        fenster.setVisible(true);
    }
}

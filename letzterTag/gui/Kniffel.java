package letzterTag.gui;

// Schritt 1
import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class Kniffel {
    
    public static void main(String[] args) {
        
        // Schritt 2: Fenster und Layout
        JFrame fenster = new JFrame("Kniffel Simulator");

        fenster.setSize(600, 300);
        fenster.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenster.setLayout(new GridLayout(4, 1));                // 4 = Zeilen | 1 = Spalte
        fenster.setVisible(true);

        // Schritt 3: Arrays für die fünf Würfel zu erstellen

        JLabel[] wuerfel = new JLabel[5];

        JCheckBox[] halten = new JCheckBox[5];

        int[] zahlen = new int[5];

        // Schritt 4:

        JPanel wuerfelPanel = new JPanel(new GridLayout(1, 5));

        JPanel haltenPanel = new JPanel(new GridLayout(1, 5));

        for (int i = 0; i < 5 ; i++){

            wuerfel[i] = new JLabel("?", JLabel.CENTER);

            wuerfel[i].setFont(new Font("Arial", Font.BOLD, 40));

            halten[i] = new JCheckBox("Halten");
            halten[i].setEnabled(false);

            wuerfelPanel.add(wuerfel[i]);
            haltenPanel.add(halten[i]);
        }

        fenster.add(wuerfelPanel);
        fenster.add(haltenPanel);

        // Schritt 5: Buttons und Würfelzähler erstellen
        JButton werfen = new JButton("Würfeln");

        JButton neu = new JButton("Neue Runde");

        JLabel info = new JLabel("Verbleibende Würfe: 3", JLabel.CENTER);

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(werfen);
        buttonPanel.add(neu);

        fenster.add(info);
        fenster.add(buttonPanel);

        int[] versuche = {0};

        Random zufall = new Random();

        // Schritt 6: Würfelfunktion programmieren

        werfen.addActionListener(e ->{

            for (int i = 0; i < 5; i++){
                if(!halten[i].isSelected()){
                    zahlen[i] = zufall.nextInt(6) + 1;

                    wuerfel[i].setText("" + zahlen[i]);
                }
            halten[i].setEnabled(true);    
            }

            versuche[0]++;

            info.setText("Verbleibende Würfe: " + (3- versuche[0]));

            if (versuche[0] == 3){
                werfen.setEnabled(false);

                for(int i = 0; i <5; i++){
                    halten[i].setEnabled(false);
                }
            }
        });

        // Schritt 7: Neue Runde programmieren
        neu.addActionListener(e ->{

            versuche[0] = 0;

            for(int i = 0; i < 5; i++){

                zahlen[i]= 0;

                wuerfel[i].setText("?");

                halten[i].setSelected(false);
                halten[i].setEnabled(false);
            }

            info.setText("Verbleinde Würfel: 3");

            werfen.setEnabled(true);
        });

        // Schritt 8: Kniffel erkennen
        boolean kniffel = true;

        for (int i = 1; i < 5; i++){

            if(zahlen[i] != zahlen[0]){
                kniffel = false;
            }
        }

        if (kniffel){
            JOptionPane.showMessageDialog(fenster, "KNIFFEL");
        }
    }
}

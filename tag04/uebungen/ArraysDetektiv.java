package Tag05.Aufgaben;

public class ArraysDetektiv {
    public static void main(String[] args) {
/*
==================================================
DETEKTIV-ARRAY-CHALLENGE
Übungsaufgaben zu Arrays und Schleifen
==================================================
*/


/*
==================================================
Aufgabe 1 - Die ersten Hinweise
==================================================
*/

int[] hinweise = {3, 5, 2, 7, 4};

/*
Jede Zahl beschreibt die Anzahl der Hinweise
an einem Tatort.

Aufgaben:
- Gib alle Werte aus.
- Berechne die Gesamtzahl der Hinweise.
*/


/*
==================================================
Aufgabe 2 - Die Verdächtigen
==================================================
*/

int[] verdaechtige = new int[6];

/*
Jede Zahl beschreibt den Verdachtsgrad eines Verdächtigen.

Trage selbst 6 Werte ein.

Aufgaben:
- Gib alle Werte aus.
- Berechne die Summe.
- Bestimme den höchsten Verdachtsgrad.
*/


/*
==================================================
Aufgabe 3 - Die Fingerabdrücke
==================================================
*/

int[] fingerabdruecke = {12, 8, 15, 4, 19, 6, 10};

/*
Jede Zahl beschreibt die Anzahl der gefundenen
Fingerabdrücke an einem Tatort.

Aufgaben:
- Gib alle Werte aus.
- Berechne die Gesamtzahl.
- Bestimme den höchsten Wert.
*/


/*
==================================================
Aufgabe 4 - Die Ermittler
==================================================
*/

int[] faelle = new int[8];

/*
Jede Zahl beschreibt die Anzahl gelöster Fälle
eines Ermittlers.

Trage selbst Werte ein.

Aufgaben:
- Gib alle Werte aus.
- Berechne die Summe.
- Berechne den Durchschnitt.
- Bestimme Maximum und Minimum.
*/


/*
==================================================
Aufgabe 5 - Die Tatorte
==================================================
*/

int[] spuren = {12, 8, 15, 4, 19, 6, 10, 14};

/*
Jede Zahl beschreibt die Anzahl der Spuren
an einem Tatort.

Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Gib alle Tatorte mit mehr als 10 Spuren aus.
- Zähle diese.
*/


/*
==================================================
Aufgabe 6 - Die Beweisstücke
==================================================
*/

int[] beweise = new int[10];

/*
Trage selbst 10 Werte ein.

Aufgaben:
- Gib alle Werte aus.
- Berechne die Summe.
- Bestimme Maximum und Minimum.
*/


/*
==================================================
Aufgabe 7 - Die Überwachungskameras
==================================================
*/

int[] aufnahmen = {55, 32, 74, 18, 91, 43, 27, 65, 81, 39};

/*
Jede Zahl beschreibt die Anzahl der ausgewerteten
Videoaufnahmen.

Aufgaben:
- Berechne den Durchschnitt.
- Gib alle Werte über dem Durchschnitt aus.
- Zähle alle Werte über 50.
*/


/*
==================================================
Aufgabe 8 - Die Zeugenaussagen
==================================================
*/

int[] zeugen = new int[12];

/*
Jede Zahl beschreibt die Anzahl wichtiger Aussagen.

Trage selbst Werte ein.

Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Gib alle Werte über dem Durchschnitt aus.
*/


/*
==================================================
Aufgabe 9 - Die Ermittlungen
==================================================
*/

int[] ermittlungen = {120, 85, 140, 60, 95, 180, 45, 210, 70, 165, 90, 130};

/*
Jede Zahl beschreibt den Zeitaufwand einer Ermittlung.

Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Bestimme Maximum und Minimum.
- Gib alle Werte über 100 aus.
- Zähle diese.
*/


/*
==================================================
Aufgabe 10 - Das Labor
==================================================
*/

int[] analysen = new int[15];

/*
Jede Zahl beschreibt die Dauer einer Analyse.

Trage selbst Werte ein.

Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Bestimme Maximum und Minimum.
*/


/*
==================================================
Aufgabe 11 - Die Verfolgung
==================================================
*/

int[] minuten = {35, 42, 18, 75, 90, 26, 54, 81, 67, 23, 49, 94, 58, 37, 71};

/*
Jede Zahl beschreibt die Dauer einer Verfolgung.

Aufgaben:
- Gib alle Werte über 60 aus.
- Gib alle Werte unter 40 aus.
- Zähle beide Gruppen.
*/


/*
==================================================
Aufgabe 12 - Die Ermittlungsakten
==================================================
*/

int[] akten = new int[16];

/*
Jede Zahl beschreibt die Anzahl der Seiten einer Akte.

Trage selbst Werte ein.

Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Gib alle geraden Werte aus.
*/


/*
==================================================
Aufgabe 13 - Die Fahndung
==================================================
*/

int[] fahndung = {18, 24, 9, 31, 12, 40, 16, 28,
                  35, 20, 15, 27, 22, 38, 14, 30};

/*
Jede Zahl beschreibt die Anzahl überprüfter Hinweise.

Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Gib alle Werte über dem Durchschnitt aus.
- Zähle alle Werte unter 20.
*/


/*
==================================================
Aufgabe 14 - Das Polizeirevier
==================================================
*/

int[] einsaetze = new int[20];

/*
Jede Zahl beschreibt die Anzahl der Einsätze.

Trage selbst Werte ein.

Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Bestimme Maximum und Minimum.
- Gib alle Werte über dem Durchschnitt aus.
*/


/*
==================================================
Aufgabe 15 - Die Tresore
==================================================
*/

int[] codes = {12, 45, 8, 63, 91, 27, 34, 76, 18,
               55, 39, 82, 14, 60, 97, 24, 48, 71};

/*
Jede Zahl beschreibt die Anzahl der getesteten Codes.

Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Gib alle Werte zwischen 30 und 70 aus.
- Zähle diese.
*/


/*
==================================================
Aufgabe 16 - Die Detektei
==================================================
*/

int[] kunden = new int[25];

/*
Jede Zahl beschreibt die Anzahl der Kunden
pro Woche.

Trage selbst Werte ein.

Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Bestimme Maximum und Minimum.
- Gib alle Werte größer als 100 aus.
- Gib alle Werte kleiner als 50 aus.
- Gib alle geraden Werte aus.
*/


/*
==================================================
Aufgabe 17 - Der große Kriminalfall
==================================================
*/

int[] beweisPunkte = {250, 180, 340, 420, 95, 510, 390, 280, 640,
                      470, 150, 560, 320, 710, 205, 430, 380, 600,
                      175, 490, 300, 660, 240, 530, 700};

/*
Jede Zahl beschreibt die Stärke der Beweislage.

Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Bestimme Maximum und Minimum.
- Gib alle Werte über dem Durchschnitt aus.
- Gib alle Werte unter dem Durchschnitt aus.
- Zähle alle Werte größer als 500.
- Zähle alle Werte kleiner als 200.
*/


/*
==================================================
Aufgabe 18 - Der Serienfall
==================================================
*/

int[] serienfall = new int[30];

/*
Trage selbst 30 Werte ein.

Löse anschließend:

- Gib alle Werte aus.
- Berechne die Summe.
- Berechne den Durchschnitt.
- Bestimme das Maximum.
- Bestimme das Minimum.
- Gib alle Werte über dem Durchschnitt aus.
- Gib alle Werte unter dem Durchschnitt aus.
- Gib alle geraden Werte aus.
- Gib alle ungeraden Werte aus.
- Zähle alle Werte größer als 500.
- Zähle alle Werte kleiner als 100.
- Zähle alle Werte zwischen 200 und 400.
- Gib aus, wie oft das Maximum vorkommt.
- Gib aus, wie oft das Minimum vorkommt.
*/


/*
==================================================
Bonus - Der Meisterdetektiv
==================================================
*/

int[] kriminalfaelle = new int[30];

/*
Trage selbst 30 Werte ein.

Löse alle Aufgaben nur mit Arrays und Schleifen.

Aufgaben:

- Gib alle Werte aus.
- Berechne die Summe.
- Berechne den Durchschnitt.
- Bestimme Maximum.
- Bestimme Minimum.
- Gib alle Werte über dem Durchschnitt aus.
- Gib alle Werte unter dem Durchschnitt aus.
- Gib alle Werte zwischen 100 und 300 aus.
- Gib alle geraden Werte aus.
- Gib alle ungeraden Werte aus.
- Zähle alle Werte größer als 500.
- Zähle alle Werte kleiner als 100.
- Zähle alle Werte zwischen 200 und 400.
- Zähle alle geraden Werte.
- Zähle alle ungeraden Werte.
- Gib aus, wie oft das Maximum vorkommt.
- Gib aus, wie oft das Minimum vorkommt.
- Gib aus, wie viele Werte größer als das Minimum sind.
- Gib aus, wie viele Werte kleiner als das Maximum sind.
*/


    }
}

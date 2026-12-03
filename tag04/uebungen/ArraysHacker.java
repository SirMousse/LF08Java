package Tag05.Aufgaben;

public class ArraysHacker {
    public static void main(String[] args) {

/*
==================================================
HACKER-ARRAY-CHALLENGE
Übungsaufgaben zu Arrays und Schleifen
==================================================
*/


/*
==================================================
Aufgabe 1 - Die ersten Passwörter
==================================================
*/

int[] passwortLaengen = {8, 12, 6, 10, 14};

/*
Jede Zahl beschreibt die Länge eines Passworts.

Aufgaben:
- Gib alle Werte aus.
- Berechne die Summe aller Passwortlängen.
*/


/*
==================================================
Aufgabe 2 - Die Server
==================================================
*/

int[] serverLast = new int[6];

/*
Trage selbst 6 Auslastungswerte ein.

Aufgaben:
- Gib alle Werte aus.
- Berechne die Summe.
- Bestimme die höchste Auslastung.
*/


/*
==================================================
Aufgabe 3 - Die Loginversuche
==================================================
*/

int[] loginVersuche = {12, 8, 15, 4, 19, 6, 10};

/*
Jede Zahl beschreibt die Anzahl der Loginversuche
an einem System.

Aufgaben:
- Gib alle Werte aus.
- Berechne die Gesamtzahl.
- Bestimme den höchsten Wert.
*/


/*
==================================================
Aufgabe 4 - Das geheime Netzwerk
==================================================
*/

int[] signalStaerke = new int[8];

/*
Trage selbst 8 Signalwerte ein.

Aufgaben:
- Gib alle Werte aus.
- Berechne die Summe.
- Berechne den Durchschnitt.
- Bestimme Maximum und Minimum.
*/


/*
==================================================
Aufgabe 5 - Die Datenpakete
==================================================
*/

int[] datenpakete = {12, 8, 15, 4, 19, 6, 10, 14};

/*
Jede Zahl beschreibt die Anzahl übertragener Datenpakete.

Aufgaben:
- Berechne die Gesamtzahl.
- Berechne den Durchschnitt.
- Gib alle Werte über 10 aus.
- Zähle diese Werte.
*/


/*
==================================================
Aufgabe 6 - Die Sicherheitscodes
==================================================
*/

int[] sicherheitsCodes = new int[10];

/*
Trage selbst 10 Werte ein.

Aufgaben:
- Gib alle Werte aus.
- Berechne die Summe.
- Bestimme Maximum und Minimum.
*/


/*
==================================================
Aufgabe 7 - Die Firewall
==================================================
*/

int[] firewallLast = {55, 32, 74, 18, 91, 43, 27, 65, 81, 39};

/*
Jede Zahl beschreibt die Auslastung eines Firewall-Bereichs.

Aufgaben:
- Berechne den Durchschnitt.
- Gib alle Werte über dem Durchschnitt aus.
- Zähle alle Werte über 50.
*/


/*
==================================================
Aufgabe 8 - Der Datenverkehr
==================================================
*/

int[] datenverkehr = new int[12];

/*
Trage selbst 12 Werte ein.

Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Gib alle Werte über dem Durchschnitt aus.
*/


/*
==================================================
Aufgabe 9 - Verdächtige Zugriffe
==================================================
*/

int[] zugriffe = {120, 85, 140, 60, 95, 180, 45, 210, 70, 165, 90, 130};

/*
Jede Zahl beschreibt die Anzahl verdächtiger Zugriffe.

Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Bestimme Maximum und Minimum.
- Gib alle Werte über 100 aus.
- Zähle diese Werte.
*/


/*
==================================================
Aufgabe 10 - Der Serverraum
==================================================
*/

int[] temperaturen = new int[15];

/*
Trage selbst 15 Temperaturwerte ein.

Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Bestimme Maximum und Minimum.
*/


/*
==================================================
Aufgabe 11 - Die Portscanner
==================================================
*/

int[] portScans = {35, 42, 18, 75, 90, 26, 54, 81, 67, 23, 49, 94, 58, 37, 71};

/*
Aufgaben:
- Gib alle Werte über 60 aus.
- Gib alle Werte unter 40 aus.
- Zähle beide Gruppen.
*/


/*
==================================================
Aufgabe 12 - Die verschlüsselten Dateien
==================================================
*/

int[] dateiGroessen = new int[16];

/*
Trage selbst 16 Dateigrößen ein.

Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Gib alle geraden Werte aus.
*/


/*
==================================================
Aufgabe 13 - Die Benutzerkonten
==================================================
*/

int[] benutzerAktivitaet = {18, 24, 9, 31, 12, 40, 16, 28,
                            35, 20, 15, 27, 22, 38, 14, 30};

/*
Jede Zahl beschreibt die Aktivität eines Benutzerkontos.

Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Gib alle Werte über dem Durchschnitt aus.
- Zähle alle Werte unter 20.
*/


/*
==================================================
Aufgabe 14 - Das Botnetz
==================================================
*/

int[] bots = new int[20];

/*
Trage selbst 20 Werte ein.

Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Bestimme Maximum und Minimum.
- Gib alle Werte über dem Durchschnitt aus.
*/


/*
==================================================
Aufgabe 15 - Die Rechenleistung
==================================================
*/

int[] rechenleistung = {12, 45, 8, 63, 91, 27, 34, 76, 18,
                        55, 39, 82, 14, 60, 97, 24, 48, 71};

/*
Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Gib alle Werte zwischen 30 und 70 aus.
- Zähle diese Werte.
*/


/*
==================================================
Aufgabe 16 - Die Proxyserver
==================================================
*/

int[] proxyLast = new int[25];

/*
Trage selbst 25 Werte ein.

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
Aufgabe 17 - Der große Angriff
==================================================
*/

int[] anfragen = {250, 180, 340, 420, 95, 510, 390, 280, 640,
                  470, 150, 560, 320, 710, 205, 430, 380, 600,
                  175, 490, 300, 660, 240, 530, 700};

/*
Jede Zahl beschreibt die Anzahl der Anfragen
an einen Server.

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
Aufgabe 18 - Die Cyberabwehr
==================================================
*/

int[] abwehrWerte = new int[30];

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
Aufgabe 19 - Die Rechenzentren
==================================================
*/

int[] serverLeistung = {150, 220, 95, 310, 180, 400, 125, 275, 350,
                        200, 450, 160, 290, 380, 110, 500, 240, 330};

/*
Aufgaben:
- Berechne die gesamte Leistung.
- Berechne den Durchschnitt.
- Bestimme Maximum und Minimum.
- Gib alle Werte über 300 aus.
- Zähle alle Werte unter 150.
*/


/*
==================================================
Aufgabe 20 - Die Datenbanken
==================================================
*/

int[] datenbankGroessen = new int[20];

/*
Trage selbst 20 Werte ein.

Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Bestimme Maximum und Minimum.
- Gib alle Werte zwischen 100 und 300 aus.
- Zähle alle Werte über 500.
*/


/*
==================================================
Aufgabe 21 - Die Hackergruppen
==================================================
*/

int[] faehigkeit = {45, 70, 33, 82, 91, 28, 64, 77, 50, 39,
                    88, 55, 73, 41, 96, 25, 68, 84, 59, 47};

/*
Jede Zahl beschreibt den Fähigkeitswert einer Hackergruppe.

Aufgaben:
- Berechne den Durchschnitt.
- Gib alle Werte über dem Durchschnitt aus.
- Zähle alle Werte über dem Durchschnitt.
- Gib alle Werte zwischen 50 und 80 aus.
- Bestimme Maximum und Minimum.
*/


/*
==================================================
Aufgabe 22 - Die Systemreaktionen
==================================================
*/

int[] reaktionszeit = new int[22];

/*
Trage selbst 22 Reaktionszeiten ein.

Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Bestimme Maximum und Minimum.
- Gib alle Werte kleiner als 10 aus.
- Gib alle Werte größer als 50 aus.
*/


/*
==================================================
Aufgabe 23 - Die Bedrohungsstufen
==================================================
*/

int[] bedrohung = {15, 60, 25, 80, 40, 95, 10, 55, 70, 30,
                   85, 20, 65, 50, 90, 35, 75, 5, 45, 100,
                   22, 68, 48, 78};

/*
Aufgaben:
- Berechne den Durchschnitt.
- Gib alle Werte über 70 aus.
- Zähle alle Werte unter 30.
- Bestimme Maximum und Minimum.
- Berechne die Summe.
*/


/*
==================================================
Aufgabe 24 - Das globale Netzwerk
==================================================
*/

int[] netzwerkLast = new int[25];

/*
Trage selbst 25 Werte ein.

Aufgaben:
- Gib alle Werte aus.
- Berechne Summe und Durchschnitt.
- Bestimme Maximum und Minimum.
- Gib alle Werte über dem Durchschnitt aus.
- Gib alle Werte unter dem Durchschnitt aus.
- Zähle beide Gruppen.
*/


/*
==================================================
Aufgabe 25 - Der Angriff auf das Rechenzentrum
==================================================
*/

int[] angriff = {120, 340, 250, 460, 180, 520, 310, 90, 410,
                 270, 600, 150, 380, 220, 490, 130, 550, 290,
                 360, 200, 470, 110, 330, 580, 240, 400};

/*
Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Bestimme Maximum und Minimum.
- Gib alle Werte über 400 aus.
- Zähle alle Werte zwischen 200 und 400.
- Gib alle Werte unter dem Durchschnitt aus.
*/


/*
==================================================
Aufgabe 26 - Das Darknet
==================================================
*/

int[] darknetAktivitaet = new int[27];

/*
Trage selbst 27 Werte ein.

Aufgaben:
- Berechne Summe, Durchschnitt, Minimum und Maximum.
- Gib alle geraden Werte aus.
- Gib alle ungeraden Werte aus.
- Zähle alle Werte über 500.
- Zähle alle Werte unter 100.
- Gib alle Werte zwischen 200 und 400 aus.
*/


/*
==================================================
Aufgabe 27 - Die große Datenbank
==================================================
*/

int[] datenmenge = {50, 120, 75, 300, 450, 90, 600, 250, 180,
                    720, 130, 500, 80, 340, 410, 200, 660, 290,
                    100, 550, 230, 470, 60, 390, 800, 150, 520, 270};

/*
Aufgaben:
- Berechne die Summe.
- Berechne den Durchschnitt.
- Bestimme Maximum und Minimum.
- Gib alle Werte über dem Durchschnitt aus.
- Zähle alle Werte über 500.
- Zähle alle Werte unter 100.
- Gib alle Werte zwischen 200 und 400 aus.
- Zähle alle geraden Werte.
- Zähle alle ungeraden Werte.
*/


/*
==================================================
Aufgabe 28 - Die Netzwerküberwachung
==================================================
*/

int[] ueberwachung = new int[30];

/*
Trage selbst 30 Werte ein.

Aufgaben:
- Gib alle Werte aus.
- Berechne die Summe.
- Berechne den Durchschnitt.
- Bestimme Maximum und Minimum.
- Gib alle Werte über dem Durchschnitt aus.
- Gib alle Werte unter dem Durchschnitt aus.
- Zähle alle Werte größer als 500.
- Zähle alle Werte kleiner als 100.
- Zähle alle Werte zwischen 200 und 400.
- Gib alle geraden Werte aus.
- Gib alle ungeraden Werte aus.
*/


/*
==================================================
Aufgabe 29 - Die große Cyberattacke
==================================================
*/

int[] cyberattacke = {145, 320, 85, 470, 230, 610, 95, 380, 520, 175,
                      290, 700, 110, 450, 260, 590, 75, 340, 480, 205,
                      630, 155, 400, 275, 540, 125, 360, 680, 190, 500};

/*
Aufgaben:
1. Gib alle Werte aus.
2. Berechne die Summe.
3. Berechne den Durchschnitt.
4. Bestimme das Maximum.
5. Bestimme das Minimum.
6. Gib alle Werte über dem Durchschnitt aus.
7. Gib alle Werte unter dem Durchschnitt aus.
8. Zähle alle Werte über 500.
9. Zähle alle Werte unter 100.
10. Zähle alle Werte zwischen 200 und 400.
11. Gib alle geraden Werte aus.
12. Gib alle ungeraden Werte aus.
13. Zähle alle geraden Werte.
14. Zähle alle ungeraden Werte.
15. Gib aus, wie oft das Maximum vorkommt.
16. Gib aus, wie oft das Minimum vorkommt.
*/


/*
==================================================
Aufgabe 30 - Die Abschlussmission
==================================================
*/

int[] abschlussMission = new int[30];

/*
Trage selbst 30 Werte ein.

Löse alle Aufgaben nur mit Arrays, Variablen und Schleifen.

Aufgaben:
1. Gib alle Werte aus.
2. Berechne die Summe.
3. Berechne den Durchschnitt.
4. Bestimme das Maximum.
5. Bestimme das Minimum.
6. Gib alle Werte über dem Durchschnitt aus.
7. Gib alle Werte unter dem Durchschnitt aus.
8. Gib alle Werte aus, die genau dem Durchschnitt entsprechen.
9. Zähle alle Werte über 500.
10. Zähle alle Werte unter 100.
11. Zähle alle Werte zwischen 200 und 400.
12. Gib alle geraden Werte aus.
13. Gib alle ungeraden Werte aus.
14. Zähle alle geraden Werte.
15. Zähle alle ungeraden Werte.
16. Gib aus, wie oft das Maximum vorkommt.
17. Gib aus, wie oft das Minimum vorkommt.
18. Gib aus, wie viele Werte größer als das Minimum sind.
19. Gib aus, wie viele Werte kleiner als das Maximum sind.
*/


    }
}

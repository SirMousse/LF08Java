package tag04.uebungen.benutzereingaben;

public class Hacker {
    /*
 * =============================================================
 * ÜBUNG: HACKER TERMINAL - OPERATION NULLPOINTER
 * "I'm in!" - 99 Prozent aller Hacker in Hollywood
 * =============================================================
 *
 * BEARBEITUNGSZEIT: 30 Minuten
 *
 * LERNZIELE:
 *
 * - Benutzereingaben mit Scanner
 * - Variablen und Datentypen
 * - Rechenoperatoren
 * - Vergleichsoperatoren
 * - if, else if und else
 * - Logische Operatoren (&&, ||, !)
 * - Stringvergleiche
 *
 * =============================================================
 * DIE GESCHICHTE
 * =============================================================
 *
 * Willkommen im geheimen Hacker-Kollektiv "NullPointer".
 *
 * Euer Hauptquartier befindet sich im Keller eines
 * ehemaligen Computerladens.
 *
 * Eure technische Ausstattung:
 *
 * - 17 Monitore mit grüner Schrift
 * - Ein mechanisches Keyboard mit 140 Dezibel
 * - Ein Server, der durch einen Ventilator gekühlt wird
 * - 48 Dosen Energy-Drink
 * - Eine Gummiente für schwierige Debugging-Situationen
 *
 * Euer Anführer trägt den Decknamen "Root".
 *
 * Niemand kennt seine wahre Identität.
 * Manche behaupten, er sei ein Informatiklehrer.
 *
 * Eure erste Mission besteht darin, ein Hacker-Terminal
 * für eine virtuelle Trainingsumgebung zu programmieren.
 *
 * Das Terminal soll Hacker registrieren, Zugangsdaten
 * überprüfen und simulierte Missionen bereitstellen.
 *
 * Es handelt sich ausschließlich um eine Spielsimulation.
 * Es werden keine echten Computersysteme angegriffen.
 *
 * =============================================================
 * AUFGABE 1 - HACKER REGISTRIERUNG (5 Minuten)
 * =============================================================
 *
 * Erstellt eine Java-Klasse namens HackerTerminal.
 *
 * Erstellt einen Scanner und fragt folgende Daten ab:
 *
 * - Hacker-Deckname             (String)
 * - Alter                       (int)
 * - Hacker-Level von 1 bis 10   (int)
 * - Verfügbares Guthaben         (double)
 * - Anzahl der Energy-Drinks    (int)
 * - Administratorstatus         (boolean)
 *
 * Gebt anschließend eine persönliche Begrüßung aus.
 *
 * BEISPIEL:
 *
 * INITIALIZING TERMINAL ...
 * LOADING JAVA.EXE ...
 * DOWNLOADING MORE RAM ...
 *
 * Hacker-Deckname: Dark Potato
 * Alter: 25
 * Hacker-Level: 7
 * Guthaben: 500
 * Energy-Drinks: 3
 * Administrator? false
 *
 * Willkommen, Dark Potato!
 * Deine IP-Adresse wurde von einer Gummiente verschlüsselt.
 *
 * =============================================================
 * AUFGABE 2 - DAS GEHEIME PASSWORT (5 Minuten)
 * =============================================================
 *
 * Fragt den Benutzer nach dem geheimen Passwort.
 *
 * Das korrekte Passwort lautet:
 *
 * NullPointer1337
 *
 * Der Benutzer erhält nur Zugang, wenn:
 *
 * - Das Passwort korrekt ist.
 * - Der Benutzer mindestens 18 Jahre alt ist.
 * - Das Hacker-Level zwischen 1 und 10 liegt.
 *
 * Verwendet Bedingungen und logische Operatoren.
 *
 * Bei erfolgreicher Anmeldung erscheint:
 *
 * "ACCESS GRANTED!"
 * "Willkommen im geheimen Netzwerk."
 *
 * Andernfalls erscheint:
 *
 * "ACCESS DENIED!"
 * "Bitte versuche es mit einer Karriere im Drucker-Support."
 *
 * HINWEIS:
 *
 * Strings werden mit equals() verglichen.
 *
 * ACHTUNG:
 *
 * Vor der Passworteingabe habt ihr Zahlen und einen
 * boolean-Wert eingelesen.
 *
 * Denkt an die nextLine()-Falle!
 *
 * Nur bei erfolgreicher Anmeldung darf das weitere
 * Programm ausgeführt werden.
 *
 * =============================================================
 * AUFGABE 3 - HACKER-MISSION AUSWÄHLEN (5 Minuten)
 * =============================================================
 *
 * Gebt folgendes Missionsmenü auf der Konsole aus:
 *
 * -------------------------------------------------------------
 * Nr.  Mission                  Min. Level    Belohnung
 * -------------------------------------------------------------
 * 1    Passwort-Rätsel               1         100 Credits
 * 2    Bug-Jagd                      3         250 Credits
 * 3    Firewall-Labyrinth            5         500 Credits
 * 4    Operation Gummiente           8        1000 Credits
 * -------------------------------------------------------------
 *
 * Fragt den Benutzer, welche Mission er auswählen möchte.
 *
 * Speichert die Missionsnummer als int.
 *
 * Verwendet if, else if und else, um folgende Werte
 * festzulegen:
 *
 * - Name der Mission
 * - Benötigtes Hacker-Level
 * - Höhe der Belohnung
 *
 * Bei einer ungültigen Missionsnummer erscheint:
 *
 * "ERROR 404: Mission not found."
 *
 * Überprüft anschließend, ob das Hacker-Level des
 * Benutzers für die ausgewählte Mission ausreicht.
 *
 * Falls nicht:
 *
 * "ACCESS DENIED: Dein Hacker-Level ist zu niedrig."
 * "Bitte absolviere zuerst das YouTube-Tutorial."
 *
 * Bei einer ungültigen oder nicht erlaubten Mission
 * darf keine Belohnung ausgezahlt werden.
 *
 * =============================================================
 * AUFGABE 4 - DAS HACKER-BUDGET (5 Minuten)
 * =============================================================
 *
 * Jeder professionelle Hacker benötigt selbstverständlich
 * Energy-Drinks und eine funktionierende Internetverbindung.
 *
 * Für jede erfolgreich abgeschlossene Mission entstehen
 * folgende virtuelle Kosten:
 *
 * - Ein Energy-Drink kostet 3 Credits.
 * - Die Servergebühr beträgt pauschal 50 Credits.
 *
 * Berechnet:
 *
 * Getränkekosten = Anzahl Energy-Drinks * 3
 *
 * Gesamtkosten = Getränkekosten + Servergebühr
 *
 * Gewinn = Belohnung - Gesamtkosten
 *
 * Neues Guthaben = Altes Guthaben + Gewinn
 *
 * Wenn die Anzahl der Energy-Drinks negativ ist,
 * sind die Eingaben ungültig.
 *
 * Auch das ursprüngliche Guthaben darf nicht negativ sein.
 *
 * Überprüft außerdem, ob das Guthaben ausreicht,
 * um die Missionskosten vorab zu bezahlen.
 *
 * Wenn nicht, erscheint:
 *
 * "ERROR 402: Nicht genügend Credits."
 * "Dein Hacker-Abo wurde gekündigt."
 *
 * Bei einer abgelehnten Mission bleibt das Guthaben
 * unverändert.
 *
 * =============================================================
 * AUFGABE 5 - HACKER-STATUS BESTIMMEN (5 Minuten)
 * =============================================================
 *
 * Bestimmt abhängig vom Hacker-Level einen Rang.
 *
 * Level 10:       Legendärer Root-Administrator
 * Level 8 bis 9:  Elite Hacker
 * Level 5 bis 7:  Professional Keyboard Warrior
 * Level 3 bis 4:  Junior Hacker
 * Level 1 bis 2:  Praktikant mit WLAN-Passwort
 *
 * Achtet auf die richtige Reihenfolge der Bedingungen.
 *
 * Überprüft zusätzlich den Energy-Drink-Konsum.
 *
 * 0 Energy-Drinks:
 * "WARNUNG: Hacker befindet sich im Energiesparmodus."
 *
 * 1 bis 3 Energy-Drinks:
 * "STATUS: Betriebsbereit."
 *
 * 4 bis 5 Energy-Drinks:
 * "STATUS: Overclocking aktiviert."
 *
 * Mehr als 5 Energy-Drinks:
 * "STATUS: Tastaturanschläge überschreiten Lichtgeschwindigkeit."
 *
 * Wenn der Benutzer Administrator ist, erscheint zusätzlich:
 *
 * "sudo-Modus aktiviert!"
 * "Mit großen Rechten kommt große Verantwortung."
 *
 * =============================================================
 * AUFGABE 6 - MISSIONSBERICHT (5 Minuten)
 * =============================================================
 *
 * Gebt bei einer erfolgreichen Mission einen
 * übersichtlichen Abschlussbericht aus.
 *
 * BEISPIEL EINES VOLLSTÄNDIGEN PROGRAMMABLAUFS:
 *
 * =============================================================
 *                  NULLPOINTER TERMINAL
 *                    VERSION 0.0.1
 * =============================================================
 *
 * [OK] Java Virtual Machine gestartet
 * [OK] Gummiente verbunden
 * [OK] Hollywood-Hacker-Musik geladen
 *
 * Hacker-Deckname: Dark Potato
 * Alter: 25
 * Hacker-Level: 7
 * Guthaben: 500
 * Energy-Drinks: 3
 * Administrator? false
 *
 * Passwort: NullPointer1337
 *
 * ACCESS GRANTED!
 *
 * ------------------- MISSIONEN -------------------------------
 *
 * 1. Passwort-Rätsel
 * 2. Bug-Jagd
 * 3. Firewall-Labyrinth
 * 4. Operation Gummiente
 *
 * Mission auswählen: 3
 *
 * [OK] Hacker-Level ausreichend
 * [OK] Missionskosten überprüft
 * [OK] Virtuelle Mission abgeschlossen
 *
 * =============================================================
 *                     MISSIONSBERICHT
 * =============================================================
 *
 * Hacker:          Dark Potato
 * Alter:           25
 * Level:           7
 * Rang:            Professional Keyboard Warrior
 * Administrator:   false
 *
 * Mission:         Firewall-Labyrinth
 *
 * ------------------- FINANZEN --------------------------------
 *
 * Startguthaben:   500.0 Credits
 * Belohnung:       500.0 Credits
 * Energy-Drinks:     9.0 Credits
 * Servergebühr:    50.0 Credits
 * Gesamtkosten:    59.0 Credits
 * Gewinn:          441.0 Credits
 * Neues Guthaben:  941.0 Credits
 *
 * -------------------------------------------------------------
 *
 * STATUS: MISSION SUCCESSFUL
 *
 * Root: "Gute Arbeit, Dark Potato."
 *
 * Du hast erfolgreich eine virtuelle Mission abgeschlossen.
 * Deine Mutter fragt trotzdem, wann du dein Zimmer aufräumst.
 *
 * =============================================================
 *
 * =============================================================
 * TESTFÄLLE
 * =============================================================
 *
 * TESTFALL 1 - DER PROFESSIONELLE HACKER
 *
 * Alter: 25
 * Level: 7
 * Guthaben: 500
 * Energy-Drinks: 3
 * Passwort: NullPointer1337
 * Mission: 3
 *
 * Erwartung:
 * Mission erfolgreich.
 * Gewinn: 441 Credits.
 * Neues Guthaben: 941 Credits.
 *
 * TESTFALL 2 - FALSCHES PASSWORT
 *
 * Passwort: Passwort123
 *
 * Erwartung:
 * Zugang verweigert.
 *
 * TESTFALL 3 - DER ÜBERMOTIVIERTE PRAKTIKANT
 *
 * Level: 2
 * Mission: 4
 *
 * Erwartung:
 * Hacker-Level zu niedrig.
 *
 * TESTFALL 4 - DER PLEITE-HACKER
 *
 * Guthaben: 10
 * Energy-Drinks: 3
 *
 * Erwartung:
 * Nicht genügend Credits für die Missionskosten.
 *
 * TESTFALL 5 - CHEAT ENGINE
 *
 * Level: 9999
 *
 * Erwartung:
 * Ungültiges Hacker-Level, Zugang verweigert.
 *
 * TESTFALL 6 - MISSION NOT FOUND
 *
 * Missionsnummer: 42
 *
 * Erwartung:
 * Ungültige Mission, keine Auszahlung.
 *
 * =============================================================
 * BONUS 1 - DER LEGENDÄRE HACKER 1337
 * =============================================================
 *
 * Wenn der Hacker-Deckname "1337" lautet, erhält der
 * Benutzer bei einer erfolgreichen Mission einen
 * zusätzlichen Bonus von 100 Credits.
 *
 * Ausgabe:
 *
 * "LEET HACKER DETECTED!"
 * "Dein Keyboard wurde zum Ritter geschlagen."
 *
 * =============================================================
 * BONUS 2 - ROOT IST ONLINE
 * =============================================================
 *
 * Wenn der Deckname "Root" lautet UND der Benutzer
 * Administrator ist, entfällt die virtuelle Servergebühr.
 *
 * Groß- und Kleinschreibung sollen beim Decknamen
 * keine Rolle spielen.
 *
 * Ausgabe:
 *
 * "ROOT DETECTED!"
 * "Die Buchhaltung hat Angst vor dir."
 *
 * Alle anderen Zugangsbedingungen gelten weiterhin.
 *
 * =============================================================
 * BONUS 3 - DIE GUMMIENTEN-CHALLENGE
 * =============================================================
 *
 * Stellt dem Benutzer folgende Sicherheitsfrage:
 *
 * "Was macht ein guter Entwickler, wenn sein Code nicht läuft?"
 *
 * 1. Computer aus dem Fenster werfen
 * 2. Mit einer Gummiente sprechen
 * 3. Mehr RAM herunterladen
 * 4. Den Praktikanten beschuldigen
 *
 * Bei Antwort 2 erhält der Benutzer nach erfolgreicher
 * Mission weitere 50 Credits.
 *
 * Ausgabe:
 *
 * "RUBBER DUCK DEBUGGING MASTER!"
 *
 * =============================================================
 * BONUS 4 - DAS GEHEIME HACKER-MOTTO
 * =============================================================
 *
 * Fragt den Benutzer am Ende nach seinem Hacker-Motto.
 *
 * Das Motto darf aus mehreren Wörtern bestehen.
 *
 * Verwendet nextLine().
 *
 * Beispiel:
 *
 * Dein Motto: Ich programmiere nicht, ich beschwöre Bugs.
 *
 * Gebt das Motto im Missionsbericht aus.
 *
 * Denkt erneut an die nextLine()-Falle!
 *
 * =============================================================
 * BONUS 5 - DIE DARKNET-KANTINE
 * =============================================================
 *
 * Fragt den Benutzer, ob er nach seiner Mission
 * eine Pizza bestellen möchte.
 *
 * Pizza kostet 15 Credits.
 *
 * Verwendet eine boolean-Variable.
 *
 * Wenn der Benutzer eine Pizza möchte und genügend
 * Guthaben besitzt, zieht den Preis vom Guthaben ab.
 *
 * Ausgabe:
 *
 * "PIZZA.EXE erfolgreich installiert."
 *
 * Andernfalls:
 *
 * "ERROR 404: Pizza not found."
 *
 * =============================================================
 * HINWEISE
 * =============================================================
 *
 * Ihr benötigt ausschließlich bisher behandelte Themen:
 *
 * - Scanner
 * - Variablen
 * - Datentypen
 * - Operatoren
 * - Bedingungen
 * - Stringvergleiche
 *
 * Ihr benötigt KEINE Arrays.
 * Ihr benötigt KEINE Schleifen.
 * Ihr benötigt KEINE selbst geschriebenen Methoden.
 * Ihr benötigt KEINE Netzwerkverbindungen.
 *
 * Ihr dürft davon ausgehen, dass der Benutzer bei
 * Zahleneingaben tatsächlich Zahlen eingibt.
 *
 * Eine Exception-Behandlung ist noch nicht erforderlich.
 *
 * Das festgelegte Passwort dient nur als Lernbeispiel.
 * In echten Anwendungen werden Passwörter nicht einfach
 * im Quellcode gespeichert.
 *
 * Vergesst nicht, den Scanner am Ende zu schließen.
 *
 * Die Bonusaufgaben sind freiwillig.
 *
 * =============================================================
 * VIEL ERFOLG, HACKER!
 * =============================================================
 *
 * 99 little bugs in the code,
 * 99 little bugs in the code.
 *
 * Take one down, patch it around,
 * 127 little bugs in the code.
 *
 * Mit freundlichen Grüßen
 *
 * Root
 * Chief Hacking Officer
 * Senior Keyboard Warrior
 * Certified Rubber Duck Engineer
 *
 * "It works on my machine."
 *
 * =============================================================
 */
}

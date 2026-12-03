package tag04.uebungen.arrays;

public class Hacker {
    /*
 * =============================================================
 * ÜBUNG: HACKER TERMINAL - OPERATION NULLPOINTER
 * =============================================================
 *
 * Bearbeitungszeit: ca. 30 Minuten
 *
 * LERNZIELE:
 *
 * - Arrays erstellen und befüllen
 * - Array-Elemente auslesen und verändern
 * - Array-Länge und Index verstehen
 * - Benutzereingaben mit Scanner
 * - Variablen und Datentypen
 * - Bedingungen und logische Operatoren
 * - Einfache for-Schleifen
 * - Berechnungen mit Variablen
 *
 * =============================================================
 * DIE GESCHICHTE
 * =============================================================
 *
 * Willkommen bei der geheimen Hackerorganisation NULLPOINTER.
 *
 * Ihr seid Teil einer Eliteeinheit für digitale Sicherheit.
 *
 * Zumindest steht das auf eurer Visitenkarte.
 *
 * In Wirklichkeit besteht eure Organisation aus:
 *
 * - Einem alten Laptop
 * - Drei mechanischen Tastaturen
 * - 47 leeren Energy-Drink-Dosen
 * - Einer Gummiente für schwierige Debugging-Situationen
 *
 * Euer bisheriger Administrator wurde entlassen,
 * nachdem er sein Passwort auf GitHub veröffentlicht hat.
 *
 * Das Passwort lautete übrigens "passwort".
 *
 * Eure Aufgabe ist es, ein neues Verwaltungssystem
 * für eure virtuelle Hacker-Trainingsumgebung zu entwickeln.
 *
 * Alle Missionen und Systeme sind reine Simulationen.
 * Es werden keine echten Computersysteme angegriffen.
 *
 * Projektname: HACKER TERMINAL 1.0
 * Betriebssystem: Unbekannt
 * Sicherheitsstatus: Fragwürdig
 * Koffeinstatus: Kritisch
 *
 * =============================================================
 * AUFGABE 1 - DIE HACKER-DATENBANK (5 Minuten)
 * =============================================================
 *
 * Erstellt eine Java-Klasse namens HackerTerminal
 * im Package tag04.
 *
 * Erstellt einen Scanner.
 *
 * Eure Organisation besitzt Platz für fünf Hacker.
 *
 * Erstellt ein String-Array mit fünf Plätzen.
 *
 * Die ersten drei Plätze sind bereits belegt:
 *
 * Index 0: Root
 * Index 1: Dark Potato
 * Index 2: NullPointer
 * Index 3: Frei
 * Index 4: Frei
 *
 * Erstellt zusätzlich folgende Variablen:
 *
 * - Anzahl der registrierten Hacker: 3 (int)
 * - Organisationsguthaben: 500.0       (double)
 *
 * Gebt alle vorhandenen Hacker mithilfe einer
 * for-Schleife aus.
 *
 * Achtet darauf, nur die tatsächlich belegten
 * Array-Plätze auszugeben.
 *
 * Berechnet außerdem die Anzahl der freien Plätze.
 *
 * BEISPIELAUSGABE:
 *
 * ========================================
 *         NULLPOINTER HACKER TERMINAL
 * ========================================
 *
 * [OK] Datenbank geladen
 * [OK] Gummiente verbunden
 * [OK] Energy-Drink-Vorrat erkannt
 * [ERROR] Soziale Kompetenzen nicht gefunden
 *
 * Registrierte Hacker:
 *
 * 1. Root
 * 2. Dark Potato
 * 3. NullPointer
 *
 * Mitglieder: 3
 * Kapazität: 5
 * Freie Plätze: 2
 *
 * =============================================================
 * AUFGABE 2 - NEUE HACKER REGISTRIEREN (7 Minuten)
 * =============================================================
 *
 * Zwei neue Bewerber möchten eurer Organisation beitreten.
 *
 * Fragt jeden Bewerber nach folgenden Informationen:
 *
 * - Deckname             (String)
 * - Alter                (int)
 * - Kennt Java?          (boolean)
 *
 * Der Deckname darf aus mehreren Wörtern bestehen.
 *
 * Ein Bewerber wird nur aufgenommen, wenn:
 *
 * - Er mindestens 18 Jahre alt ist.
 * - Er Java kennt.
 * - Noch ein Platz im Array verfügbar ist.
 *
 * Verwendet dafür logische Operatoren.
 *
 * Bei erfolgreicher Aufnahme:
 *
 * - Speichert den Decknamen am nächsten freien Index.
 * - Erhöht die Anzahl der registrierten Hacker.
 * - Gebt eine Erfolgsmeldung aus.
 *
 * Bei einer abgelehnten Aufnahme:
 *
 * "ACCESS DENIED!"
 * "Bitte absolviere zuerst das Java-Tutorial."
 *
 * Wenn die Organisation voll ist:
 *
 * "ERROR 507: Hacker storage exhausted."
 *
 * Wiederholt den Registrierungsvorgang mithilfe
 * einer for-Schleife für insgesamt zwei Bewerber.
 *
 * ACHTUNG:
 *
 * Nach nextBoolean() müsst ihr den Zeilenrest
 * entfernen, bevor ihr erneut nextLine() verwendet.
 *
 * BEISPIEL:
 *
 * Deckname: Darth Debugger
 * Alter: 25
 * Kennt Java? true
 *
 * ACCESS GRANTED!
 *
 * Darth Debugger wurde registriert.
 *
 * Mitglieder: 4/5
 *
 * Deckname: Lord JavaScript
 * Alter: 22
 * Kennt Java? false
 *
 * ACCESS DENIED!
 *
 * Java und JavaScript sind nicht dasselbe.
 * Die Gummiente ist enttäuscht.
 *
 * =============================================================
 * AUFGABE 3 - IDENTITÄT ÄNDERN (5 Minuten)
 * =============================================================
 *
 * Einer eurer Hacker möchte seinen Decknamen ändern.
 *
 * Angeblich klingt "Dark Potato" nicht bedrohlich genug.
 *
 * Gebt zunächst alle registrierten Hacker mit
 * ihrer Mitgliedsnummer aus.
 *
 * Beispiel:
 *
 * 1. Root
 * 2. Dark Potato
 * 3. NullPointer
 * 4. Darth Debugger
 *
 * Fragt anschließend:
 *
 * Welcher Hacker möchte seinen Decknamen ändern?
 *
 * Speichert die Auswahl als int.
 *
 * Überprüft, ob die Mitgliedsnummer gültig ist.
 *
 * Sie muss zwischen 1 und der Anzahl der
 * registrierten Hacker liegen.
 *
 * Bei einer gültigen Auswahl:
 *
 * - Gebt den bisherigen Decknamen aus.
 * - Fragt nach dem neuen Decknamen.
 * - Überschreibt das entsprechende Array-Element.
 * - Gebt eine Erfolgsmeldung aus.
 *
 * Bei einer ungültigen Auswahl:
 *
 * "ERROR 404: Hacker not found."
 *
 * ACHTUNG:
 *
 * Die Mitgliedsnummer beginnt bei 1.
 * Der Array-Index beginnt bei 0.
 *
 * Rechnet die Mitgliedsnummer entsprechend um.
 *
 * Denkt an die nextLine()-Falle nach nextInt().
 *
 * BEISPIEL:
 *
 * Mitgliedsnummer: 2
 *
 * Bisherige Identität: Dark Potato
 * Neue Identität: Supreme Potato 1337
 *
 * [OK] Identität erfolgreich geändert.
 * [OK] Bedrohlichkeit um 300 Prozent erhöht.
 *
 * =============================================================
 * AUFGABE 4 - DIE VIRTUELLE HACKER-MISSION (8 Minuten)
 * =============================================================
 *
 * Alle Hacker nehmen an einer virtuellen
 * Cybersecurity-Trainingsmission teil.
 *
 * Dabei müssen sie Programmierfehler in einer
 * simulierten Umgebung finden.
 *
 * Für jeden gefundenen Bug erhält die Organisation
 * eine virtuelle Belohnung von 25 Euro.
 *
 * Erstellt ein int-Array, in dem die Anzahl der
 * gefundenen Bugs gespeichert wird.
 *
 * Das Array soll genauso viele Plätze besitzen
 * wie das Array mit den Decknamen.
 *
 * Beide Arrays gehören logisch zusammen.
 *
 * Beispiel:
 *
 * Index       Deckname              Gefundene Bugs
 * ------------------------------------------------
 *   0         Root                        5
 *   1         Supreme Potato 1337         3
 *   2         NullPointer                 8
 *   3         Darth Debugger              4
 *   4         null                        0
 *
 * Mithilfe des gleichen Index können wir auf
 * einen Hacker und seine gefundenen Bugs zugreifen.
 *
 * Erstellt eine for-Schleife, die alle registrierten
 * Hacker durchläuft.
 *
 * Fragt bei jedem Hacker:
 *
 * Wie viele Bugs hat [Deckname] gefunden?
 *
 * Speichert die Eingabe am entsprechenden Index
 * im Bug-Array.
 *
 * Negative Werte sind nicht erlaubt.
 *
 * Bei einer negativen Eingabe:
 *
 * - Gebt eine Fehlermeldung aus.
 * - Speichert stattdessen den Wert 0.
 *
 * "ERROR: Negative Bugs sind keine Features."
 *
 * Erstellt zusätzlich eine Variable, in der ihr
 * sämtliche gefundenen Bugs zusammenrechnet.
 *
 * Berechnet anschließend:
 *
 * Belohnung = Gesamtanzahl Bugs * 25
 *
 * Addiert die Belohnung zum Organisationsguthaben.
 *
 * Allerdings benötigt jeder Hacker während der
 * Mission drei Energy-Drinks.
 *
 * Ein Energy-Drink kostet 3 Euro.
 *
 * Berechnet:
 *
 * Anzahl Energy-Drinks = Anzahl Hacker * 3
 *
 * Getränkekosten = Anzahl Energy-Drinks * 3
 *
 * Zieht die Getränkekosten vom Guthaben ab,
 * sofern genügend Guthaben vorhanden ist.
 *
 * Andernfalls bleibt das Guthaben unverändert
 * und folgende Meldung erscheint:
 *
 * "ERROR 402: Insufficient caffeine funding."
 *
 * BEISPIEL:
 *
 * Wie viele Bugs hat Root gefunden? 5
 * Wie viele Bugs hat Supreme Potato 1337 gefunden? 3
 * Wie viele Bugs hat NullPointer gefunden? 8
 * Wie viele Bugs hat Darth Debugger gefunden? 4
 *
 * Gefundene Bugs: 20
 * Belohnung: 500.0 Euro
 * Energy-Drinks: 12
 * Getränkekosten: 36.0 Euro
 *
 * Startguthaben: 500.0 Euro
 * Neues Guthaben: 964.0 Euro
 *
 * =============================================================
 * AUFGABE 5 - DER HACKER-ABSCHLUSSBERICHT (5 Minuten)
 * =============================================================
 *
 * Gebt mithilfe einer for-Schleife alle registrierten
 * Hacker und ihre gefundenen Bugs aus.
 *
 * Bestimmt zusätzlich den Rang jedes Hackers.
 *
 * -------------------------------------------------------------
 * Gefundene Bugs       Rang
 * -------------------------------------------------------------
 * 10 oder mehr         Legendary Debugger
 * 5 bis 9              Elite Hacker
 * 1 bis 4              Keyboard Warrior
 * 0                    Praktikant
 * -------------------------------------------------------------
 *
 * Verwendet if, else if und else.
 *
 * Gebt anschließend folgende Informationen aus:
 *
 * - Anzahl der registrierten Hacker
 * - Gesamtkapazität
 * - Anzahl der freien Plätze
 * - Gesamtanzahl gefundener Bugs
 * - Gesamte Belohnung
 * - Anzahl der Energy-Drinks
 * - Getränkekosten
 * - Verbleibendes Guthaben
 *
 * Wenn mindestens 20 Bugs gefunden wurden:
 *
 * "MISSION SUCCESSFUL!"
 *
 * Andernfalls:
 *
 * "MISSION INCOMPLETE!"
 * "Die Gummiente empfiehlt weitere Trainingseinheiten."
 *
 * =============================================================
 * BEISPIEL EINES ABSCHLUSSBERICHTS
 * =============================================================
 *
 * ========================================
 *          NULLPOINTER MISSION REPORT
 * ========================================
 *
 * 1. Root
 *    Bugs: 5
 *    Rang: Elite Hacker
 *
 * 2. Supreme Potato 1337
 *    Bugs: 3
 *    Rang: Keyboard Warrior
 *
 * 3. NullPointer
 *    Bugs: 8
 *    Rang: Elite Hacker
 *
 * 4. Darth Debugger
 *    Bugs: 4
 *    Rang: Keyboard Warrior
 *
 * ----------------------------------------
 *
 * Registrierte Hacker:  4
 * Gesamtkapazität:      5
 * Freie Plätze:         1
 *
 * Gefundene Bugs:      20
 * Belohnung:         500.0 Euro
 * Energy-Drinks:      12
 * Getränkekosten:     36.0 Euro
 * Guthaben:         964.0 Euro
 *
 * MISSION SUCCESSFUL!
 *
 * ========================================
 *
 * [OK] Mission abgeschlossen
 * [OK] Gummiente zufrieden
 * [OK] Bugs erfolgreich dokumentiert
 * [WARNUNG] Schlaf seit 48 Stunden nicht gefunden
 *
 * =============================================================
 * BONUS 1 - DAS ARRAY IST VOLL
 * =============================================================
 *
 * Ein legendärer Hacker möchte eurer Organisation beitreten.
 *
 * Sein Deckname lautet:
 *
 * Obi Wan Kenobug
 *
 * Wenn noch ein Platz frei ist, nehmt ihn direkt auf.
 *
 * Wenn das Array bereits vollständig belegt ist,
 * müsst ihr die Datenbank erweitern.
 *
 * Erstellt ein neues String-Array, das einen Platz
 * größer ist als das bisherige Array.
 *
 * Verwendet die bisherige Array-Länge + 1.
 *
 * Kopiert mithilfe einer for-Schleife alle bisherigen
 * Decknamen in das neue Array.
 *
 * Weist anschließend das neue Array der bisherigen
 * Array-Variable zu.
 *
 * Fügt Obi Wan Kenobug am nächsten freien Index hinzu.
 *
 * Erhöht die Anzahl der registrierten Hacker.
 *
 * Falls das Array vergrößert wurde, müsst ihr auch
 * das Bug-Array entsprechend vergrößern und kopieren.
 *
 * Der neue Hacker beginnt mit 0 gefundenen Bugs.
 * Er nimmt erst an der nächsten Mission teil.
 *
 * Gebt alle Hacker und die neue Kapazität aus.
 *
 * WICHTIG:
 *
 * Das ursprüngliche Array wurde nicht vergrößert.
 *
 * Ihr habt ein neues Array erstellt und die
 * bisherigen Werte hineinkopiert.
 *
 * "There is no bug. There is only the Force."
 *
 * =============================================================
 * BONUS 2 - DER VERSCHWUNDENE HACKER
 * =============================================================
 *
 * Root ist verschwunden.
 *
 * Vermutlich hat er versucht, Linux auf einem
 * intelligenten Kühlschrank zu installieren.
 *
 * Fragt den Benutzer nach einem Decknamen.
 *
 * Durchsucht das Array mithilfe einer for-Schleife.
 *
 * Verwendet equalsIgnoreCase() für den Vergleich.
 *
 * Erstellt eine boolean-Variable namens gefunden.
 *
 * Wenn der gesuchte Hacker gefunden wurde:
 *
 * - Gebt seinen Decknamen aus.
 * - Gebt seinen Index aus.
 * - Gebt seine Mitgliedsnummer aus.
 * - Gebt die Anzahl seiner gefundenen Bugs aus.
 * - Setzt gefunden auf true.
 * - Beendet die Suche mit break.
 *
 * Wenn der Hacker nicht gefunden wurde:
 *
 * "ERROR 404: Hacker not found."
 *
 * =============================================================
 * BONUS 3 - ADMINISTRATOR-LOGIN
 * =============================================================
 *
 * Bevor das Verwaltungssystem gestartet wird,
 * soll ein Passwort abgefragt werden.
 *
 * Das korrekte Trainingspasswort lautet:
 *
 * NullPointer1337
 *
 * Groß- und Kleinschreibung müssen berücksichtigt werden.
 *
 * Der Benutzer besitzt maximal drei Versuche.
 *
 * Verwendet eine Schleife und eine boolean-Variable.
 *
 * Bei korrektem Passwort:
 *
 * "ACCESS GRANTED!"
 * "Willkommen im geheimen Hauptquartier."
 *
 * Beendet die Passwortabfrage sofort.
 *
 * Bei falschem Passwort:
 *
 * "ACCESS DENIED!"
 *
 * Gebt die verbleibenden Versuche aus.
 *
 * Wenn alle Versuche verbraucht wurden,
 * darf das Verwaltungssystem nicht gestartet werden.
 *
 * "ACCOUNT LOCKED!"
 * "Die Gummiente hat deine Rechte entzogen."
 *
 * Hinweis:
 *
 * Das fest eingetragene Passwort dient nur dieser Übung.
 * In echten Anwendungen werden Passwörter nicht
 * auf diese Weise im Quellcode gespeichert.
 *
 * =============================================================
 * BONUS 4 - DER BESTE HACKER
 * =============================================================
 *
 * Findet mithilfe einer for-Schleife heraus,
 * welcher Hacker die meisten Bugs gefunden hat.
 *
 * Speichert dazu:
 *
 * - Die bisher höchste Anzahl gefundener Bugs
 * - Den Index des entsprechenden Hackers
 *
 * Vergleicht bei jedem Schleifendurchlauf die
 * aktuelle Bug-Anzahl mit dem bisherigen Maximum.
 *
 * Bei einem Gleichstand gewinnt der erste Hacker
 * mit der höchsten Bug-Anzahl.
 *
 * Gebt anschließend den Gewinner aus.
 *
 * ========================================
 *          HACKER OF THE MONTH
 * ========================================
 *
 * Gewinner: NullPointer
 * Gefundene Bugs: 8
 *
 * Preis:
 *
 * Eine goldene Gummiente
 * und ein kostenloser Energy-Drink.
 *
 * ========================================
 *
 * =============================================================
 * BONUS 5 - DIE GEHEIMEN SONDERRECHTE
 * =============================================================
 *
 * Bei bestimmten Decknamen sollen während der
 * Mission besondere Meldungen erscheinen.
 *
 * Root:
 *
 * "Administrator erkannt. Maximales Vertrauen."
 *
 * NullPointer:
 *
 * "WARNUNG: Existenz des Hackers nicht garantiert."
 *
 * Günther:
 *
 * "Chief Executive Cat erkannt."
 * "Weltherrschaft wird vorbereitet."
 *
 * Günther erhält außerdem fünf zusätzliche
 * virtuelle Bug-Punkte.
 *
 * Speichert diese im Bug-Array und berücksichtigt
 * sie bei der Berechnung der Belohnung.
 *
 * Lord JavaScript:
 *
 * "WARNUNG: Falsches Universum erkannt."
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * =============================================================
 * BONUS 6 - DAS INTERAKTIVE HACKER-MENÜ
 * =============================================================
 *
 * Erweitert das Programm um ein Menü.
 *
 * Das Menü soll immer wieder angezeigt werden,
 * bis der Benutzer die Option 0 auswählt.
 *
 * ========================================
 *           NULLPOINTER TERMINAL
 * ========================================
 *
 * 1. Hacker anzeigen
 * 2. Hacker registrieren
 * 3. Decknamen ändern
 * 4. Hacker suchen
 * 5. Missionsergebnisse anzeigen
 * 6. Guthaben anzeigen
 * 0. Terminal beenden
 *
 * ========================================
 *
 * Verwendet eine while- oder do-while-Schleife.
 *
 * Die Mission soll nicht automatisch erneut
 * ausgeführt oder ausgezahlt werden.
 *
 * Bei Auswahl 0:
 *
 * "DISCONNECTING..."
 * "CLEARING VIRTUAL SESSION..."
 * "RETURNING TO REAL LIFE..."
 * "ERROR 404: Real life not found."
 *
 * =============================================================
 * TESTFÄLLE
 * =============================================================
 *
 * TEST 1 - ERFOLGREICHE REGISTRIERUNG
 *
 * Beide Bewerber sind mindestens 18 Jahre alt
 * und kennen Java.
 *
 * Erwartung:
 *
 * 5 registrierte Hacker
 * 0 freie Plätze
 *
 * -------------------------------------------------------------
 *
 * TEST 2 - UNGÜLTIGER BEWERBER
 *
 * Erster Bewerber:
 * Alter: 17
 * Kennt Java: true
 *
 * Zweiter Bewerber:
 * Alter: 25
 * Kennt Java: true
 *
 * Erwartung:
 *
 * Erster Bewerber wird abgelehnt.
 * Zweiter Bewerber wird aufgenommen.
 *
 * 4 registrierte Hacker
 * 1 freier Platz
 * Keine Lücke im Array.
 *
 * -------------------------------------------------------------
 *
 * TEST 3 - UNGÜLTIGER INDEX
 *
 * Beim Ändern eines Decknamens wird die
 * Mitgliedsnummer 99 eingegeben.
 *
 * Erwartung:
 *
 * ERROR 404: Hacker not found.
 *
 * Keine ArrayIndexOutOfBoundsException.
 *
 * -------------------------------------------------------------
 *
 * TEST 4 - NEGATIVE BUG-ANZAHL
 *
 * Ein Hacker gibt -5 gefundene Bugs ein.
 *
 * Erwartung:
 *
 * Fehlermeldung.
 * Im Array wird 0 gespeichert.
 *
 * -------------------------------------------------------------
 *
 * TEST 5 - ERFOLGREICHE MISSION
 *
 * Registrierte Hacker: 5
 *
 * Gefundene Bugs:
 *
 * Root:             10
 * Dark Potato:       5
 * NullPointer:       8
 * Darth Debugger:    4
 * Binary Bob:        3
 *
 * Erwartung:
 *
 * Gefundene Bugs: 30
 * Belohnung: 750.0 Euro
 * Energy-Drinks: 15
 * Getränkekosten: 45.0 Euro
 * Neues Guthaben: 1205.0 Euro
 *
 * MISSION SUCCESSFUL!
 *
 * -------------------------------------------------------------
 *
 * TEST 6 - DIE PRAKTIKANTEN-MISSION
 *
 * Registrierte Hacker: 3
 * Alle Hacker finden 0 Bugs.
 *
 * Erwartung:
 *
 * Gefundene Bugs: 0
 * Belohnung: 0.0 Euro
 * Energy-Drinks: 9
 * Getränkekosten: 27.0 Euro
 * Neues Guthaben: 473.0 Euro
 *
 * Alle Hacker erhalten den Rang Praktikant.
 *
 * MISSION INCOMPLETE!
 *
 * =============================================================
 * HINWEISE
 * =============================================================
 *
 * Ihr benötigt ausschließlich bisher behandelte Themen:
 *
 * - Variablen
 * - Datentypen
 * - Operatoren
 * - Bedingungen
 * - Logische Operatoren
 * - Scanner
 * - Arrays
 * - Schleifen
 * - Stringvergleiche
 *
 * Ihr benötigt KEINE ArrayList.
 * Ihr benötigt KEINE selbst geschriebenen Methoden.
 * Ihr benötigt KEINE zusätzlichen Klassen.
 * Ihr benötigt KEINE Exception-Behandlung.
 * Ihr benötigt KEINE Netzwerkverbindung.
 * Ihr benötigt KEINEN schwarzen Kapuzenpullover.
 *
 * Ihr dürft davon ausgehen, dass der Benutzer
 * bei Zahleneingaben tatsächlich Zahlen eingibt.
 *
 * Achtet besonders auf:
 *
 * - Array-Indizes beginnen bei 0.
 * - .length liefert die Kapazität des Arrays.
 * - Nicht jeder Array-Platz muss belegt sein.
 * - Arrays besitzen eine feste Länge.
 * - Zusammengehörige Werte besitzen denselben Index.
 * - Strings werden mit equals() verglichen.
 * - nextLine() nach numerischen Eingaben beachten.
 *
 * Vergesst nicht, den Scanner am Ende zu schließen.
 *
 * Die Bonusaufgaben sind freiwillig.
 *
 * =============================================================
 * VIEL ERFOLG, HACKER!
 * =============================================================
 *
 * Die sieben goldenen Regeln der Organisation:
 *
 * 1. Niemals Strings mit == vergleichen.
 * 2. Niemals Passwörter auf GitHub veröffentlichen.
 * 3. Niemals auf einen ungültigen Array-Index zugreifen.
 * 4. Niemals ohne Backup arbeiten.
 * 5. Niemals die Gummiente beleidigen.
 * 6. Niemals freitags deployen.
 * 7. Niemals Java mit JavaScript verwechseln.
 *
 * =============================================================
 *
 * [OK] Training initialized
 * [OK] Keyboard detected
 * [OK] Rubber duck connected
 * [ERROR] Motivation not found
 * [OK] Caffeine injected
 *
 * HAPPY CODING!
 *
 * =============================================================
 */
}

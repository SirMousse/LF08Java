package tag04.uebungen.benutzereingaben;

public class Zelda {
    /*
 * =============================================================
 * ÜBUNG: THE LEGEND OF ZELDA - THE SCANNER OF TIME
 * Hyrule braucht einen Java-Entwickler!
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
 * Hyrule steht erneut vor einer Katastrophe.
 *
 * Ganondorf hat das Königreich übernommen.
 * Zelda wartet auf ihre Rettung.
 * Link ist seit drei Stunden damit beschäftigt,
 * fremde Töpfe zu zerstören.
 *
 * Das Master-Schwert benötigt ein Firmware-Update.
 * Das Triforce hat einen NullPointerException geworfen.
 *
 * Und Navi ruft ununterbrochen:
 *
 * "HEY! LISTEN! YOUR CODE DOES NOT COMPILE!"
 *
 * Die königliche IT-Abteilung benötigt deshalb ein neues
 * Programm zur Vorbereitung von Helden auf ihre Abenteuer.
 *
 * Eure Aufgabe ist es, ein Charakter- und Ausrüstungssystem
 * für Hyrule zu entwickeln.
 *
 * Zelda hat euch dafür 30 Minuten Zeit gegeben.
 * Link hat euch dafür einen grünen Rubin angeboten.
 *
 * =============================================================
 * AUFGABE 1 - ERSTELLE DEINEN HELDEN (5 Minuten)
 * =============================================================
 *
 * Erstellt eine Java-Klasse namens Hyrule.
 *
 * Erstellt einen Scanner und fragt folgende Informationen ab:
 *
 * - Name des Helden             (String)
 * - Anzahl der Herzen           (int)
 * - Anzahl der Rubine           (int)
 * - Besitzt das Master-Schwert? (boolean)
 * - Besitzt einen Schild?       (boolean)
 *
 * Bei den letzten beiden Fragen soll der Benutzer
 * true oder false eingeben.
 *
 * Fragt anschließend nach dem Heimatdorf des Helden.
 *
 * - Heimatdorf                  (String)
 *
 * ACHTUNG:
 *
 * Das Heimatdorf soll auch aus mehreren Wörtern
 * bestehen dürfen.
 *
 * Verwendet nextLine() und denkt daran, dass nach
 * nextBoolean() noch ein Zeilenrest vorhanden sein kann.
 *
 * Gebt anschließend eine persönliche Begrüßung aus.
 *
 * BEISPIEL:
 *
 * Willkommen in Hyrule!
 *
 * Wie lautet dein Name? Link
 * Wie viele Herzen besitzt du? 8
 * Wie viele Rubine besitzt du? 150
 * Besitzt du das Master-Schwert? true
 * Besitzt du einen Schild? true
 * Woher kommst du? Kokiri Wald
 *
 * Willkommen, Link aus Kokiri Wald!
 *
 * Navi: "HEY! LISTEN!"
 * Link: ...
 *
 * =============================================================
 * AUFGABE 2 - DER HELDENSTATUS (5 Minuten)
 * =============================================================
 *
 * Bestimmt anhand der Anzahl der Herzen den Rang des Helden.
 *
 * -------------------------------------------------------------
 * Herzen       Rang
 * -------------------------------------------------------------
 * 15 bis 20    Legendärer Held
 * 10 bis 14    Meister von Hyrule
 *  5 bis 9     Erfahrener Abenteurer
 *  1 bis 4     Topfzerstörender Praktikant
 *  0           Game Over
 * -------------------------------------------------------------
 *
 * Verwendet if, else if und else.
 *
 * Negative Herzen oder mehr als 20 Herzen sind ungültig.
 * Auch negative Rubine sind nicht erlaubt.
 *
 * Bei ungültigen Werten erscheint:
 *
 * "ERROR 400: Cheat Engine wurde erkannt!"
 *
 * Bei 0 Herzen erscheint:
 *
 * "GAME OVER!"
 * "Vielleicht hättest du doch einen Heiltrank kaufen sollen."
 *
 * Bei ungültigen Werten oder 0 Herzen darf der Held
 * weder einkaufen noch einen Dungeon betreten.
 *
 * =============================================================
 * AUFGABE 3 - DER LADEN VON HYRULE (5 Minuten)
 * =============================================================
 *
 * Bevor der Held einen Dungeon betritt, möchte er
 * Ausrüstung kaufen.
 *
 * Gebt folgendes Sortiment auf der Konsole aus:
 *
 * -------------------------------------------------------------
 * Nr.  Gegenstand                         Preis
 * -------------------------------------------------------------
 * 1    Heiltrank                          30 Rubine
 * 2    Bombe                              20 Rubine
 * 3    Pfeil                               5 Rubine
 * 4    Feenflasche                        80 Rubine
 * -------------------------------------------------------------
 *
 * Fragt den Helden:
 *
 * - Welchen Gegenstand möchtest du kaufen? (int)
 * - Wie viele möchtest du kaufen?          (int)
 *
 * Verwendet Bedingungen, um den Gegenstandsnamen
 * und den Einzelpreis festzulegen.
 *
 * Speichert beide Informationen in passenden Variablen.
 *
 * Berechnet anschließend den Gesamtpreis:
 *
 * Gesamtpreis = Einzelpreis * Anzahl
 *
 * Eine Produktnummer außerhalb von 1 bis 4 ist ungültig.
 * Eine Anzahl kleiner oder gleich 0 ist ebenfalls ungültig.
 *
 * =============================================================
 * AUFGABE 4 - RABATT UND BEZAHLUNG (5 Minuten)
 * =============================================================
 *
 * Der Händler bietet einen Mengenrabatt an.
 *
 * Wenn der Held mindestens fünf Gegenstände kauft,
 * erhält er 10 Prozent Rabatt.
 *
 * Berechnet den Rabatt und den endgültigen Gesamtpreis.
 *
 * Verwendet double für die Preisberechnung, damit auch
 * Nachkommastellen berücksichtigt werden.
 *
 * Überprüft anschließend, ob der Held genügend Rubine hat.
 *
 * Wenn genügend Rubine vorhanden sind und die Bestellung
 * gültig ist, zieht den Gesamtpreis vom Guthaben ab.
 *
 * Ausgabe:
 *
 * "Einkauf erfolgreich!"
 * "Du hast den Gegenstand erhalten!"
 * "Bitte stellt euch jetzt die Zelda-Fanfare vor."
 *
 * Wenn nicht genügend Rubine vorhanden sind:
 *
 * "ERROR 402: Nicht genügend Rubine!"
 * "Bitte zerstöre weitere Töpfe."
 *
 * Bei einer ungültigen Bestellung oder zu wenig Rubinen
 * darf kein Guthaben abgezogen werden.
 *
 * HINWEIS:
 *
 * Verwendet für das verbleibende Guthaben eine
 * double-Variable, da der Rabatt Nachkommastellen
 * verursachen kann.
 *
 * =============================================================
 * AUFGABE 5 - DER WEG ZU GANONDORF (5 Minuten)
 * =============================================================
 *
 * Der Held möchte nun Ganondorfs Schloss betreten.
 *
 * Dafür gelten folgende Spielregeln:
 *
 * - Der Held benötigt mindestens 10 Herzen.
 * - Der Held muss das Master-Schwert besitzen.
 * - Der Held muss einen Schild besitzen.
 *
 * Verwendet logische Operatoren, um diese Bedingungen
 * miteinander zu verknüpfen.
 *
 * Wenn alle Bedingungen erfüllt sind:
 *
 * "DUNGEON UNLOCKED!"
 * "Ganondorf hat den Server betreten."
 * "Bossmusik wird geladen ..."
 *
 * Andernfalls:
 *
 * "ACCESS DENIED!"
 * "Du bist noch nicht bereit für Ganondorf."
 *
 * Gebt zusätzlich aus, welche Voraussetzungen fehlen.
 *
 * Zum Beispiel:
 *
 * "Du benötigst mehr Herzen!"
 * "Dir fehlt das Master-Schwert!"
 * "Dir fehlt ein Schild!"
 *
 * HINWEIS:
 *
 * Hier können mehrere unabhängige if-Anweisungen
 * sinnvoller sein als eine einzige else-if-Kette.
 *
 * Der Einkauf verändert in dieser Übung weder die Herzen
 * noch den Besitz von Master-Schwert oder Schild.
 *
 * =============================================================
 * AUFGABE 6 - DER HELDENBERICHT (5 Minuten)
 * =============================================================
 *
 * Gebt am Ende einen übersichtlichen Charakterbogen aus.
 *
 * BEISPIEL EINES VOLLSTÄNDIGEN PROGRAMMABLAUFS:
 *
 * =============================================================
 *              THE LEGEND OF ZELDA
 *               THE SCANNER OF TIME
 * =============================================================
 *
 * [OK] Hyrule wurde geladen.
 * [OK] Master-Schwert-Treiber installiert.
 * [WARNUNG] Navi.exe konnte nicht beendet werden.
 *
 * Name: Link
 * Herzen: 12
 * Rubine: 200
 * Master-Schwert vorhanden? true
 * Schild vorhanden? true
 * Heimatdorf: Kokiri Wald
 *
 * Willkommen, Link aus Kokiri Wald!
 *
 * Dein Rang: Meister von Hyrule
 *
 * ------------------- HYRULE SHOP -----------------------------
 *
 * 1. Heiltrank       30 Rubine
 * 2. Bombe           20 Rubine
 * 3. Pfeil            5 Rubine
 * 4. Feenflasche     80 Rubine
 *
 * Gegenstand auswählen: 2
 * Anzahl: 5
 *
 * Einkauf erfolgreich!
 *
 * =============================================================
 *                     CHARAKTERBOGEN
 * =============================================================
 *
 * Name:              Link
 * Heimatdorf:        Kokiri Wald
 * Rang:              Meister von Hyrule
 * Herzen:            12
 * Master-Schwert:    true
 * Schild:            true
 *
 * ------------------- EINKAUF ---------------------------------
 *
 * Gegenstand:        Bombe
 * Anzahl:            5
 * Einzelpreis:       20 Rubine
 * Zwischensumme:     100 Rubine
 * Rabatt:            10 Rubine
 * Gesamtpreis:       90 Rubine
 * Verbleibend:       110 Rubine
 *
 * ------------------- ABENTEUER -------------------------------
 *
 * DUNGEON UNLOCKED!
 *
 * Ganondorf hat den Server betreten.
 * Bossmusik wird geladen ...
 *
 * Zelda: "Endlich!"
 * Navi: "HEY! LISTEN!"
 * Link: ...
 *
 * =============================================================
 *
 * =============================================================
 * TESTFÄLLE
 * =============================================================
 *
 * TESTFALL 1 - DER LEGENDÄRE HELD
 *
 * Herzen: 15
 * Rubine: 200
 * Master-Schwert: true
 * Schild: true
 * Gegenstand: 2
 * Anzahl: 5
 *
 * Erwartung:
 * Rang: Legendärer Held
 * Einkauf erfolgreich.
 * Restguthaben: 110 Rubine.
 * Dungeon freigeschaltet.
 *
 * TESTFALL 2 - DER PLEITE-HELD
 *
 * Herzen: 12
 * Rubine: 10
 * Master-Schwert: true
 * Schild: true
 * Gegenstand: 1
 * Anzahl: 1
 *
 * Erwartung:
 * Einkauf abgelehnt.
 * Restguthaben: 10 Rubine.
 * Dungeon trotzdem freigeschaltet.
 *
 * TESTFALL 3 - DER ÜBERMOTIVIERTE PRAKTIKANT
 *
 * Herzen: 3
 * Rubine: 100
 * Master-Schwert: false
 * Schild: false
 *
 * Erwartung:
 * Rang: Topfzerstörender Praktikant
 * Dungeon gesperrt.
 * Alle drei fehlenden Voraussetzungen werden ausgegeben.
 *
 * TESTFALL 4 - CHEAT ENGINE
 *
 * Herzen: 9999
 *
 * Erwartung:
 * Ungültige Eingabe.
 *
 * TESTFALL 5 - GAME OVER
 *
 * Herzen: 0
 *
 * Erwartung:
 * Game Over.
 * Kein Einkauf und kein Dungeon.
 *
 * TESTFALL 6 - DER VERWIRRTE KUNDE
 *
 * Gegenstand: 99
 * Anzahl: 5
 *
 * Erwartung:
 * Ungültiger Gegenstand.
 * Kein Abzug von Rubinen.
 *
 * =============================================================
 * BONUS 1 - DER FALSCHE HELD
 * =============================================================
 *
 * Wenn der eingegebene Name "Zelda" lautet, erscheint:
 *
 * "Glückwunsch! Du hast den Namen der Prinzessin gefunden."
 * "Der Typ mit der grünen Mütze heißt übrigens Link."
 *
 * Wenn der Name "Ganondorf" lautet, erscheint:
 *
 * "WARNUNG: Endgegner erkannt!"
 * "Bitte verlasse das Charaktererstellungsmenü."
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * HINWEIS:
 *
 * equalsIgnoreCase()
 *
 * =============================================================
 * BONUS 2 - DIE MAGISCHE TÜR
 * =============================================================
 *
 * Vor dem Betreten des Dungeons befindet sich eine
 * magische Tür.
 *
 * Die Tür verlangt ein geheimes Passwort.
 *
 * Fragt den Helden nach dem Passwort.
 *
 * Das korrekte Passwort lautet:
 *
 * Triforce
 *
 * Bei einem korrekten Passwort erscheint:
 *
 * "Die magische Tür öffnet sich."
 *
 * Andernfalls:
 *
 * "ERROR 403: Du besitzt nicht die nötige Weisheit."
 *
 * Bei einem falschen Passwort bleibt der Dungeon gesperrt.
 * Alle bisherigen Voraussetzungen gelten weiterhin.
 *
 * Denkt an die nextLine()-Falle!
 *
 * =============================================================
 * BONUS 3 - DIE TOPFZERSTÖRUNGS-SIMULATION
 * =============================================================
 *
 * Link benötigt zusätzliche Rubine.
 *
 * Fragt den Benutzer, wie viele Töpfe er zerstört hat.
 *
 * Jeder Topf enthält in unserer Simulation 3 Rubine.
 *
 * Berechnet die zusätzlich verdienten Rubine und
 * addiert diese vor dem Einkauf zum Guthaben.
 *
 * Negative Anzahlen sind ungültig.
 *
 * Wenn mehr als 20 Töpfe zerstört wurden, erscheint:
 *
 * "WARNUNG: Sachbeschädigung in Hyrule festgestellt!"
 * "Die königliche Versicherung wurde informiert."
 *
 * =============================================================
 * BONUS 4 - NAVI.EXE
 * =============================================================
 *
 * Fragt den Benutzer:
 *
 * "Möchtest du Navi deaktivieren? true/false"
 *
 * Wenn der Benutzer true eingibt:
 *
 * "Navi wird deaktiviert ..."
 * "ERROR: Prozess kann nicht beendet werden."
 * "HEY! LISTEN!"
 *
 * Andernfalls:
 *
 * "HEY! LISTEN!"
 * "HEY! LISTEN!"
 * "HEY! LISTEN!"
 *
 * Navi lässt sich grundsätzlich nicht deaktivieren.
 *
 * Das ist kein Bug.
 * Das ist ein Feature.
 *
 * =============================================================
 * BONUS 5 - DAS TRIFORCE
 * =============================================================
 *
 * Fragt den Helden, welches Fragment des Triforce
 * er besitzen möchte.
 *
 * 1. Mut
 * 2. Weisheit
 * 3. Kraft
 *
 * Bei Mut:
 *
 * "Link hat dich als Freund hinzugefügt."
 *
 * Bei Weisheit:
 *
 * "Zelda hat deinen Pull Request genehmigt."
 *
 * Bei Kraft:
 *
 * "Ganondorf möchte deinen Standort wissen."
 *
 * Bei einer ungültigen Auswahl:
 *
 * "ERROR 404: Triforce not found."
 *
 * =============================================================
 * BONUS 6 - DER KROG
 * =============================================================
 *
 * Fragt den Benutzer:
 *
 * "Hast du einen verdächtigen Stein gefunden? true/false"
 *
 * Wenn die Antwort true lautet:
 *
 * "Yahaha! Du hast mich gefunden!"
 * "Du erhältst einen Krog-Samen."
 *
 * Andernfalls:
 *
 * "Der Stein ist tatsächlich nur ein Stein."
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
 *
 * Ihr dürft davon ausgehen, dass der Benutzer bei
 * Zahleneingaben tatsächlich Zahlen eingibt.
 *
 * Eine Exception-Behandlung ist noch nicht erforderlich.
 *
 * Vergesst nicht, den Scanner am Ende zu schließen.
 *
 * Die Bonusaufgaben sind freiwillig.
 *
 * Alle Preise, Charakterwerte und Voraussetzungen sind
 * frei erfundene Spielregeln für diese Programmierübung.
 *
 * =============================================================
 * VIEL ERFOLG, HELDEN VON HYRULE!
 * =============================================================
 *
 * Möge euer Code kompilieren.
 * Mögen eure Herzen niemals leer werden.
 * Möge euer Scanner niemals eine Eingabe überspringen.
 *
 * Es ist gefährlich, allein zu programmieren!
 * Nimm diesen Scanner mit.
 *
 * Mit freundlichen Grüßen
 *
 * Prinzessin Zelda
 * Chief Technology Officer von Hyrule
 *
 * Link
 * Silent Software Developer
 *
 * Ganondorf
 * Head of Quality Destruction
 *
 * Navi
 * Unbeendbarer Hintergrundprozess
 *
 * =============================================================
 */
}
